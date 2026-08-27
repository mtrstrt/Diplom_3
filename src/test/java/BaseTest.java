import io.qameta.allure.Attachment;
import org.junit.Before;
import org.junit.Rule;
import org.junit.rules.TestWatcher;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.time.Duration;

public class BaseTest {

    protected WebDriver driver;
    protected static final String BASE_URL = "https://stellarburgers.education-services.ru/";

    private static final String BROWSER = System.getProperty("browser", "chrome");

    private static final String YANDEX_BROWSER_PATH = System.getProperty(
            "yandex.browser.path",
            "C:/Program Files/Yandex/YandexBrowser/Application/browser.exe");

    @Rule
    public TestWatcher watcher = new TestWatcher() {
        @Override
        protected void failed(Throwable throwable, org.junit.runner.Description description) {
            takeScreenshot();
        }

        @Override
        protected void finished(org.junit.runner.Description description) {
            if (driver != null) {
                driver.quit();
            }
        }
    };

    @Before
    public void setUp() {
        System.setProperty("webdriver.chrome.disableBuildCheck", "true");

        ChromeOptions options = new ChromeOptions();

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

    @Attachment(value = "Screenshot on failure", type = "image/png")
    public byte[] takeScreenshot() {
        if (driver != null) {
            try {
                return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
            } catch (Exception e) {
                // Игнорируем ошибки скриншота
                return new byte[0];
            }
        }
        return new byte[0];
    }
}