import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class MainPage {

    private WebDriver driver;
    private WebDriverWait wait;

    @FindBy(css = "div.pay__wrapper")
    private WebElement payBlock;

    @FindBy(xpath = "//h2[contains(normalize-space(.), 'Онлайн пополнение')]")
    private WebElement blockTitle;

    @FindBy(linkText = "Подробнее о сервисе")
    private WebElement moreLink;

    @FindBy(id = "connection-phone")
    private WebElement phoneInput;

    @FindBy(css = "input.total_rub")
    private WebElement amountField;

    @FindBy(css = "button.button.button__default")
    private WebElement continueButton;

    @FindBy(css = "button.btn.btn_gray.cookie_cancel[data-close]")
    private WebElement declineCookieButton;

    public MainPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        PageFactory.initElements(driver, this);
    }

    public void open() {
        driver.get("https://www.mts.by");
        wait.until(ExpectedConditions.visibilityOf(payBlock));
        closeCookieBannerIfPresent();
    }

    private void closeCookieBannerIfPresent() {
        try {
            WebElement cookieBanner = wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".cookie.show")));
            if (declineCookieButton.isDisplayed()) {
                declineCookieButton.click();
                wait.until(ExpectedConditions.invisibilityOf(cookieBanner));
            }
        } catch (Exception e) {
        }
    }

    public String getBlockTitleText() {
        wait.until(ExpectedConditions.visibilityOf(blockTitle));
        return blockTitle.getText().replaceAll("\\s+", " ").trim();
    }

    public List<WebElement> getPaymentLogos() {
        wait.until(driver -> !payBlock.findElements(By.tagName("img")).isEmpty());
        return payBlock.findElements(By.tagName("img"));
    }

    public String clickMoreLinkAndGetUrl() {
        closeCookieBannerIfPresent();
        String mainPageUrl = driver.getCurrentUrl();

        try {
            moreLink.click();
        } catch (Exception e) {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].click();", moreLink);
        }

        wait.until(driver -> !driver.getCurrentUrl().equals(mainPageUrl));
        String infoPageUrl = driver.getCurrentUrl();

        driver.navigate().back();
        wait.until(ExpectedConditions.visibilityOf(payBlock));
        closeCookieBannerIfPresent();

        return infoPageUrl;
    }

    public void fillPhoneNumber(String phone) {
        phoneInput.clear();
        phoneInput.sendKeys(phone);
    }

    public void fillAmount(String amount) {
        amountField.clear();
        amountField.sendKeys(amount);
    }

    public void clickContinue() {
        continueButton.click();
    }

    public boolean isPaymentFormDisplayed() {
        By[] locators = {
                By.cssSelector("div.card-page__card"),
                By.cssSelector("app-card-input"),
                By.cssSelector("app-required-fields"),
                By.cssSelector("input.total_rub")
        };

        for (By locator : locators) {
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
                System.out.println("Найден элемент: " + locator.toString());
                return true;
            } catch (Exception e) {
            }
        }

        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".spinner")));
            Thread.sleep(2000);
            if (driver.findElements(By.cssSelector("div.card-page__card")).size() > 0) {
                return true;
            }
        } catch (Exception e) {
        }

        return false;
    }
}