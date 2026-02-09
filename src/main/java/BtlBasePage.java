import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public abstract class BtlBasePage extends BasePage {
    @FindBy(id = "TopQuestions")
    private WebElement searchField;

    @FindBy(id = "ctl00_SiteHeader_reserve_btnSearch")
    private WebElement searchBtn;

    @FindBy(xpath = "//a[contains(@class, 'snifim')] | //a[contains(@href, 'Branches')]")
    private WebElement branchesBtn;

    @FindBy(tagName = "h1")
    private WebElement pageTitle;

    @FindBy(linkText = "דמי ביטוח")
    private WebElement insuranceFeesMenu;

    @FindBy(linkText = "דמי ביטוח לאומי")
    private WebElement btlFeesSubMenu;

    public BtlBasePage(WebDriver driver) {
        super(driver);
    }

    public void clickMenu(Menu menu) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        String menuName = menu.getMenuName();
        WebElement menuElement = wait.until(ExpectedConditions.presenceOfElementLocated(
            By.xpath(String.format("//li[contains(@class,'menu-item')]//a[contains(text(),'%s')] | //a[contains(text(),'%s')]", menuName, menuName))));
        Actions actions = new Actions(driver);
        actions.moveToElement(menuElement).perform();
    }

    public void clickSubMenu(String subMenu) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement subMenuElement = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath(String.format("//a[contains(text(),'%s')]", subMenu))));
        subMenuElement.click();
    }

    public void navigate(Menu m, String s) {
        clickMenu(m);
        try {
            clickSubMenu(s);
        } catch (Exception e) {
            // אם הסאב-מניו לא נמצא אחרי hover, ננסה לחפש את הלינק ישירות בדף
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath(String.format("//a[contains(text(),'%s')]", s))));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", link);
        }
    }

    public void search(String input) {
        searchField.clear();
        searchField.sendKeys(input);
        searchBtn.click();
    }

    public BranchesPage clickBranches() {
        branchesBtn.click();
        return new BranchesPage(driver);
    }

    public String getPageTitleText() {
        return pageTitle.getText();
    }

    public InsuranceFeesPage goToBtlFees() {
        insuranceFeesMenu.click();
        btlFeesSubMenu.click();
        return new InsuranceFeesPage(driver);
    }
}
