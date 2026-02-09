import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BtlBasePage {
    @FindBy(linkText = "דמי ביטוח")
    private WebElement insuranceFeesMenu;

    @FindBy(linkText = "דמי ביטוח לאומי")
    private WebElement btlFeesSubMenu;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public InsuranceFeesPage goToInsuranceFees() {
        insuranceFeesMenu.click();
        btlFeesSubMenu.click();
        return new InsuranceFeesPage(driver);
    }
}