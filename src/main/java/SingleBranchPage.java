import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class SingleBranchPage extends BtlBasePage {
    @FindBy(xpath = "//h2[contains(text(),'כתובת')] | //strong[contains(text(),'כתובת')] | //*[contains(@class,'address')]")
    private WebElement addressSection;

    @FindBy(xpath = "//h2[contains(text(),'קבלת קהל')] | //strong[contains(text(),'קבלת קהל')]")
    private WebElement publicReceptionSection;

    @FindBy(xpath = "//h2[contains(text(),'מענה טלפוני')] | //strong[contains(text(),'מענה טלפוני')]")
    private WebElement phoneResponseSection;

    public SingleBranchPage(WebDriver driver) {
        super(driver);
    }

    public boolean isAddressDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement address = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h2[contains(text(),'כתובת')] | //strong[contains(text(),'כתובת')] | //*[contains(@class,'address')] | //*[contains(text(),'רחוב')]")));
            return address.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isPublicReceptionDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement reception = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//h2[contains(text(),'קבלת קהל')] | //strong[contains(text(),'קבלת קהל')] | //*[contains(text(),'שעות קבלה')]")));
            return reception.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isPhoneResponseDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
            WebElement phone = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'מענה טלפוני')] | //*[contains(text(),'טלפון')] | //a[contains(@href,'tel:')] | //*[contains(text(),'*6050')]")));
            return phone.isDisplayed();
        } catch (Exception e) {
            try {
                WebElement anyPhone = driver.findElement(By.xpath("//*[contains(text(),'02-') or contains(text(),'03-') or contains(text(),'1-800') or contains(text(),'*')]"));
                return anyPhone.isDisplayed();
            } catch (Exception e2) {
                return false;
            }
        }
    }

    public boolean isAllRequiredInfoDisplayed() {
        return isAddressDisplayed() && isPublicReceptionDisplayed() && isPhoneResponseDisplayed();
    }
}