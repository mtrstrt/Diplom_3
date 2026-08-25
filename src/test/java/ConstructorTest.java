import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Rule;
import org.junit.Test;
import org.junit.rules.TestWatcher;

public class ConstructorTest extends BaseTest {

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
        sleep(1500);
    }

    @Test
    @DisplayName("Переход к разделу «Булки»")
    @Description("После клика по «Начинки» кликаем «Булки» — вкладка должна стать активной")
    public void testBunsTabBecomesActiveAfterFillings() {
        mainPage.clickFillingsTab();

        Assert.assertTrue("Вкладка «Начинки» должна быть активной",
                mainPage.isTabActive("Начинки"));
        sleep(1500);

        mainPage.clickBunsTab();

        Assert.assertTrue("Вкладка «Булки» должна быть активной",
                mainPage.isTabActive("Булки"));
        sleep(1500);
    }

    @Test
    @DisplayName("Переход к разделу «Соусы»")
    @Description("После клика по вкладке «Соусы» она должна стать активной")
    public void testSaucesTabBecomesActive() {
        mainPage.clickSaucesTab();

        Assert.assertTrue("Вкладка «Соусы» должна быть активной",
                mainPage.isTabActive("Соусы"));
        sleep(1500);
    }

    @Test
    @DisplayName("Переход к разделу «Начинки»")
    @Description("После клика по вкладке «Начинки» она должна стать активной")
    public void testFillingsTabBecomesActive() {
        mainPage.clickFillingsTab();

        Assert.assertTrue("Вкладка «Начинки» должна быть активной",
                mainPage.isTabActive("Начинки"));
        sleep(1500);
    }

    private void sleep(int ms) {
        try {
            Thread.sleep(ms);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}