import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class BranchesPage extends BtlBasePage {
    @FindBy(id = "select2-YshuvMegurim-container")
    private WebElement branchDropdown;

    public BranchesPage(WebDriver driver) {
        super(driver);
    }

    public void selectFirstCityFromList() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(branchDropdown)).click();
        By secondOption = By.xpath("(//li[contains(@class, 'select2-results__option')])[2]");
        wait.until(ExpectedConditions.elementToBeClickable(secondOption)).click();
    }

    public SingleBranchPage selectFirstBranch() {
        try {
            By branchLink = By.xpath("(//div[contains(@class,'snif-item')]//a)[1]");
            WebDriverWait quickWait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement element = quickWait.until(ExpectedConditions.presenceOfElementLocated(branchLink));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        } catch (Exception e) {
        }
        return new SingleBranchPage(driver);
    }
}