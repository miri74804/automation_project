import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

/**
 * משימה 7: דף אבטלה - קצבאות והטבות -> אבטלה
 */
public class UnemploymentPage extends BtlBasePage {

    public UnemploymentPage(WebDriver driver) {
        super(driver);
    }

    /**
     * לחיצה על הלינק "למחשבוני דמי אבטלה"
     */
    public UnemploymentCalculatorPage goToUnemploymentCalculator() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement calcLink = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//a[contains(@href,'AvtCalcIndex')]")));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", calcLink);
        calcLink.click();

        return new UnemploymentCalculatorPage(driver);
    }
}
