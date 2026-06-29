import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import static org.junit.jupiter.api.Assertions.*;

public class test {

    private WebDriver driver;
    private MainPage mainPage;

    @BeforeEach
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        driver = new ChromeDriver(options);
        driver.manage().window().maximize();
        mainPage = new MainPage(driver);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testOnlinePaymentBlock() {
        mainPage.open();


        String title = mainPage.getBlockTitleText();
        assertTrue(title.toLowerCase().contains("онлайн пополнение без комиссии"),
                "Заголовок должен содержать 'Онлайн пополнение без комиссии'");
        assertTrue(title.toLowerCase().contains("онлайн пополнение без комиссии".toLowerCase()));


        var logos = mainPage.getPaymentLogos();
        assertFalse(logos.isEmpty(), "Логотипы должны быть");
        for (WebElement logo : logos) {
            assertTrue(logo.isDisplayed(), "Логотип отображается");
            String src = logo.getAttribute("src");
            assertNotNull(src, "src не должен быть null");
            assertFalse(src.isEmpty(), "src не должен быть пуст");
        }


        String moreLinkUrl = mainPage.clickMoreLinkAndGetUrl();
        assertNotNull(moreLinkUrl);
        assertTrue(moreLinkUrl.contains("mts.by") || moreLinkUrl.contains("help"),
                "URL должен содержать 'mts.by' или 'help'");


        mainPage.fillPhoneNumber("297777777");
        mainPage.fillAmount("1");
        mainPage.clickContinue();

        boolean formVisible = mainPage.isPaymentFormDisplayed();
        assertTrue(formVisible, "После клика должна появиться форма оплаты");
    }
}