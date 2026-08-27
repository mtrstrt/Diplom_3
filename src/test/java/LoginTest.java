import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class LoginTest extends BaseTest {

    private MainPage mainPage;
    private UserApi userApi;
    private UserData user;
    private String accessToken;

    @Before
    public void createUserViaApi() {
        mainPage = new MainPage(driver);
        userApi = new UserApi();

        user = UserGenerator.random();
        accessToken = userApi.createUser(user);
    }

    @After
    public void deleteUserViaApi() {
        userApi.deleteUser(accessToken);
    }

    @Test
    @DisplayName("Вход по кнопке «Войти в аккаунт» на главной")
    @Description("Проверка входа через кнопку «Войти в аккаунт» на главной странице")
    public void testLoginViaMainButton() {
        MainPage pageAfterLogin = mainPage
                .clickLoginButton()
                .login(user);

        Assert.assertTrue("Кнопка «Оформить заказ» должна отображаться",
                pageAfterLogin.isOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход через кнопку «Личный кабинет»")
    @Description("Проверка входа через кнопку «Личный кабинет» в шапке")
    public void testLoginViaPersonalAccount() {
        MainPage pageAfterLogin = mainPage
                .clickPersonalAccountButton()
                .login(user);

        Assert.assertTrue("Кнопка «Оформить заказ» должна отображаться",
                pageAfterLogin.isOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    @Description("Проверка входа через ссылку «Войти» в форме регистрации")
    public void testLoginViaRegisterForm() {
        MainPage pageAfterLogin = mainPage
                .clickPersonalAccountButton()
                .clickRegisterLink()
                .clickLoginLink()
                .login(user);

        Assert.assertTrue("Кнопка «Оформить заказ» должна отображаться",
                pageAfterLogin.isOrderButtonDisplayed());
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    @Description("Проверка входа через ссылку «Войти» в форме восстановления пароля")
    public void testLoginViaForgotPasswordForm() {
        MainPage pageAfterLogin = mainPage
                .clickPersonalAccountButton()
                .clickForgotPasswordLink()
                .clickLoginLink()
                .login(user);

        Assert.assertTrue("Кнопка «Оформить заказ» должна отображаться",
                pageAfterLogin.isOrderButtonDisplayed());
    }
}