import io.qameta.allure.Description;
import io.qameta.allure.junit4.DisplayName;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

public class ConstructorTest extends BaseTest {

    private MainPage mainPage;

    @Before
    public void initPage() {
        mainPage = new MainPage(driver);
    }

    @Test
    @DisplayName("Переход к разделу «Булки»")
    @Description("Сначала переходим в «Начинки», затем возвращаемся к «Булкам»: раздел «Булки» "
            + "открыт по умолчанию, без переключения проверка была бы бессмысленной")
    public void testBunsTabBecomesActive() {
        mainPage.clickFillingsTab()
                .clickBunsTab();

        Assert.assertTrue("Вкладка «Булки» должна быть активной",
                mainPage.isTabActive("Булки"));
    }

    @Test
    @DisplayName("Переход к разделу «Соусы»")
    @Description("После клика по вкладке «Соусы» она должна стать активной")
    public void testSaucesTabBecomesActive() {
        mainPage.clickSaucesTab();

        Assert.assertTrue("Вкладка «Соусы» должна быть активной",
                mainPage.isTabActive("Соусы"));
    }

    @Test
    @DisplayName("Переход к разделу «Начинки»")
    @Description("После клика по вкладке «Начинки» она должна стать активной")
    public void testFillingsTabBecomesActive() {
        mainPage.clickFillingsTab();

        Assert.assertTrue("Вкладка «Начинки» должна быть активной",
                mainPage.isTabActive("Начинки"));
    }
}