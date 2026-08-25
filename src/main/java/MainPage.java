import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MainPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    @FindBy(xpath = "//button[contains(text(),'Войти в аккаунт')]")
    private WebElement loginButton;

    @FindBy(xpath = "//a[@href='/account']")
    private WebElement personalAccountButton;

    @FindBy(xpath = "//span[text()='Булки']")
    private WebElement bunsTab;

    @FindBy(xpath = "//span[text()='Соусы']")
    private WebElement saucesTab;

    @FindBy(xpath = "//span[text()='Начинки']")
    private WebElement fillingsTab;

    private static final String ACTIVE_TAB =
            "//div[contains(@class,'tab_tab_type_current')]//span[text()='%s']";

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait   = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    @Step("Клик по кнопке «Войти в аккаунт»")
    public LoginPage clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
        sleep(1000);
        return new LoginPage(driver);
    }

    @Step("Клик по кнопке «Личный кабинет»")
    public LoginPage clickPersonalAccountButton() {
        wait.until(ExpectedConditions.elementToBeClickable(personalAccountButton)).click();
        sleep(1000);
        return new LoginPage(driver);
    }

    @Step("Клик по вкладке «Булки»")
    public void clickBunsTab() {
        wait.until(ExpectedConditions.elementToBeClickable(bunsTab)).click();
        sleep(1000);
    }

    @Step("Клик по вкладке «Соусы»")
    public void clickSaucesTab() {
        wait.until(ExpectedConditions.elementToBeClickable(saucesTab)).click();
        sleep(1000);
    }

    @Step("Клик по вкладке «Начинки»")
    public void clickFillingsTab() {
        wait.until(ExpectedConditions.elementToBeClickable(fillingsTab)).click();
        sleep(1000);
    }

    @Step("Проверка активности вкладки «{tabName}»")
    public boolean isTabActive(String tabName) {
        try {
            WebElement tab = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath(String.format(ACTIVE_TAB, tabName))));
            sleep(800);
            return tab.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    private void sleep(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}