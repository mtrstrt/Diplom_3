import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class RegistrationTest extends BaseTest {

    private MainPage mainPage;
    private UserApi userApi;
    private UserData user;

    @Before
    public void initPage() {
        mainPage = new MainPage(driver);
        userApi = new UserApi();
        user = null;
    }

    @After
    public void deleteUser() {
        // Пользователя, созданного в тесте, удаляем через API
        if (user != null) {
            userApi.deleteUser(userApi.getAccessToken(user));
        }
    }

    @Test
    @DisplayName("Успешная регистрация нового пользователя")
    @Description("После заполнения корректных данных происходит редирект на страницу входа")
    public void testSuccessfulRegistration() {
        user = UserGenerator.random();

        LoginPage loginPage = mainPage
                .clickPersonalAccountButton()
                .clickRegisterLink()
                .register(user);

        Assert.assertTrue("После регистрации должна открыться страница входа",
                loginPage.isOpened());
    }

    @Test
    @DisplayName("Ошибка при пароле короче шести символов")
    @Description("Система должна показать сообщение «Некорректный пароль»")
    public void testInvalidPasswordShowsError() {
        UserData invalidUser = UserGenerator.withShortPassword();

        RegisterPage registerPage = mainPage
                .clickPersonalAccountButton()
                .clickRegisterLink()
                .enterName(invalidUser.getName())
                .enterEmail(invalidUser.getEmail())
                .enterPassword(invalidUser.getPassword())
                .submitExpectingError();

        Assert.assertEquals("Некорректный пароль", registerPage.getErrorMessage());
    }
}