import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TestWatcher;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.UUID;

public class RegistrationTest extends BaseTest {

    private MainPage mainPage;

    @Rule
    public TestWatcher watcher = new TestWatcher() {
        @Override
        protected void failed(Throwable throwable, org.junit.runner.Description description) {
            takeScreenshot();
        }
    };

    @Before
    public void initPage() {
        mainPage = new MainPage(driver);
    }

    @Test
    @DisplayName("Успешная регистрация нового пользователя")
    @Description("После заполнения корректных данных происходит редирект на /login")
    public void testSuccessfulRegistration() {
        UserData user = new UserData(
                "TestUser",
                "test_" + UUID.randomUUID().toString().substring(0, 8) + "@yandex.ru",
                "password123"
        );

        mainPage.clickPersonalAccountButton()
                .clickRegisterLink()
                .register(user);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.urlContains("/login"));

        Assert.assertTrue("После регистрации должен быть редирект на /login",
                driver.getCurrentUrl().contains("/login"));
    }

    @Test
    @DisplayName("Ошибка при пароле короче 6 символов")
    @Description("Система должна показать сообщение «Некорректный пароль»")
    public void testInvalidPasswordShowsError() {
        UserData user = new UserData(
                "TestUser",
                "test@yandex.ru",
                "12345"
        );

        RegisterPage registerPage = mainPage
                .clickPersonalAccountButton()
                .clickRegisterLink()
                .enterName(user.getName())
                .enterEmail(user.getEmail())
                .enterPassword(user.getPassword())
                .submitExpectingError();

        Assert.assertEquals("Некорректный пароль", registerPage.getErrorMessage());
    }
}