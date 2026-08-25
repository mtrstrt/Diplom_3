import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Assert;
import org.junit.BeforeClass;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TestWatcher;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Random;

public class LoginTest extends BaseTest {

    private static final String EMAIL = "test_user_" + new Random().nextInt(1000000) + "@yandex.ru";
    private static final String PASSWORD = "password123";
    private static final String NAME = "TestUser";

    @Rule
    public TestWatcher watcher = new TestWatcher() {
        @Override
        protected void failed(Throwable throwable, org.junit.runner.Description description) {
            takeScreenshot();
        }
    };

    @BeforeClass
    public static void registerUser() {
        BaseTest baseTest = new BaseTest();
        baseTest.setUp();

        try {
            MainPage mainPage = new MainPage(baseTest.driver);
            WebDriverWait wait = new WebDriverWait(baseTest.driver, Duration.ofSeconds(10));

            LoginPage loginPage = mainPage.clickPersonalAccountButton();
            RegisterPage registerPage = loginPage.clickRegisterLink();

            registerPage.enterName(NAME);
            registerPage.enterEmail(EMAIL);
            registerPage.enterPassword(PASSWORD);
            registerPage.clickRegisterButton();

            wait.until(ExpectedConditions.urlContains("/login"));
            System.out.println("Пользователь успешно зарегистрирован: " + EMAIL);

        } finally {
            baseTest.tearDown();
        }
    }

    @Test
    @DisplayName("Вход по кнопке «Войти в аккаунт» на главной")
    @Description("Проверка входа через кнопку «Войти в аккаунт» на главной странице")
    public void testLoginViaMainButton() {
        MainPage mainPage = new MainPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        LoginPage loginPage = mainPage.clickLoginButton();
        loginPage.enterEmail(EMAIL);
        loginPage.enterPassword(PASSWORD);
        loginPage.clickLoginButton();

        WebElement orderButton = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//button[contains(text(),'Оформить заказ')]")));

        Assert.assertTrue("Кнопка «Оформить заказ» должна отображаться",
                orderButton.isDisplayed());
    }

    @Test
    @DisplayName("Вход через кнопку «Личный кабинет»")
    @Description("Проверка входа через кнопку «Личный кабинет»")
    public void testLoginViaPersonalAccount() {
        MainPage mainPage = new MainPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        LoginPage loginPage = mainPage.clickPersonalAccountButton();
        loginPage.enterEmail(EMAIL);
        loginPage.enterPassword(PASSWORD);
        loginPage.clickLoginButton();

        WebElement orderButton = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//button[contains(text(),'Оформить заказ')]")));

        Assert.assertTrue("Кнопка «Оформить заказ» должна отображаться",
                orderButton.isDisplayed());
    }

    @Test
    @DisplayName("Вход через кнопку в форме регистрации")
    @Description("Проверка входа через кнопку «Войти» в форме регистрации")
    public void testLoginViaRegisterForm() {
        MainPage mainPage = new MainPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        LoginPage loginPage = mainPage.clickPersonalAccountButton();
        RegisterPage registerPage = loginPage.clickRegisterLink();
        LoginPage loginFromRegister = registerPage.clickLoginLink();

        loginFromRegister.enterEmail(EMAIL);
        loginFromRegister.enterPassword(PASSWORD);
        loginFromRegister.clickLoginButton();

        WebElement orderButton = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//button[contains(text(),'Оформить заказ')]")));

        Assert.assertTrue("Кнопка «Оформить заказ» должна отображаться",
                orderButton.isDisplayed());
    }

    @Test
    @DisplayName("Вход через кнопку в форме восстановления пароля")
    @Description("Проверка входа через кнопку «Войти» в форме восстановления пароля")
    public void testLoginViaForgotPasswordForm() {
        MainPage mainPage = new MainPage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        LoginPage loginPage = mainPage.clickPersonalAccountButton();
        ForgotPasswordPage forgotPasswordPage = loginPage.clickForgotPasswordLink();
        LoginPage loginFromForgot = forgotPasswordPage.clickLoginLink();

        loginFromForgot.enterEmail(EMAIL);
        loginFromForgot.enterPassword(PASSWORD);
        loginFromForgot.clickLoginButton();

        WebElement orderButton = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//button[contains(text(),'Оформить заказ')]")));

        Assert.assertTrue("Кнопка «Оформить заказ» должна отображаться",
                orderButton.isDisplayed());
    }
}