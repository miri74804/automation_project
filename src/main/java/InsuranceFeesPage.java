import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class InsuranceFeesPage extends BtlBasePage {
    @FindBy(tagName = "h1")
    private WebElement pageTitle;

    @FindBy(xpath = "//a[.//strong[contains(text(),'מחשבון')]]")
    private WebElement calculatorLink;

    public InsuranceFeesPage(WebDriver driver) {
        super(driver);
    }

    public String getPageTitleText() {
        return pageTitle.getText();
    }

    public InsuranceCalculatorPage goToCalculator() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", calculatorLink);
        wait.until(ExpectedConditions.elementToBeClickable(calculatorLink)).click();
        return new InsuranceCalculatorPage(driver);
    }
}