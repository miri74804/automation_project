import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SearchResultsPage extends BtlBasePage {
    @FindBy(css = "h1.main-title, .search-results-header")
    private WebElement mainHeader;

    public SearchResultsPage(WebDriver driver) {
        super(driver);
    }

    public String getHeaderText() {
        return mainHeader.getText();
    }
}
