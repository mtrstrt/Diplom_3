import io.qameta.allure.Attachment;
import io.qameta.allure.Step;
import org.junit.After;
import org.junit.Before;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;
    protected static final String BASE_URL =
            "https://stellarburgers.education-services.ru/";

    // Настройка браузера через системное свойство
    private static final String BROWSER = System.getProperty("browser", "chrome");

    // Путь к Яндекс Браузеру
    private static final String YANDEX_BROWSER_PATH =
            "C:/Program Files/Yandex/YandexBrowser/Application/browser.exe";

    // Путь к ChromeDriver (если у вас есть свой драйвер)
    private static final String CHROME_DRIVER_PATH =
            "C:/path/to/your/chromedriver.exe"; // Укажите путь к вашему chromedriver.exe

    @Before
    public void setUp() {
        // ОТКЛЮЧАЕМ ПРОВЕРКУ ВЕРСИИ CHROMEDRIVER
        System.setProperty("webdriver.chrome.disableBuildCheck", "true");

        // Если у вас есть свой драйвер, укажите путь к нему
        // System.setProperty("webdriver.chrome.driver", CHROME_DRIVER_PATH);

        ChromeOptions options = new ChromeOptions();

        // Если выбран Яндекс Браузер, указываем его путь
        if ("yandex".equalsIgnoreCase(BROWSER)) {
            options.setBinary(YANDEX_BROWSER_PATH);
        }

        options.addArguments(
                "--disable-dev-shm-usage",
                "--no-sandbox",
                "--disable-gpu",
                "--remote-allow-origins=*",
                "--disable-notifications"
        );

        driver = new ChromeDriver(options);

        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        driver.get(BASE_URL);
    }

    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Attachment(value = "Screenshot on failure", type = "image/png")
    public byte[] takeScreenshot() {
        if (driver != null) {
            return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        }
        return new byte[0];
    }

    @Step("Открытие главной страницы")
    public void openMainPage() {
        driver.get(BASE_URL);
    }

    @Step("Ожидание загрузки страницы")
    public void waitForPageLoad() {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}