import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SearchTest extends BaseTest {
    @Test
    public void testSearchFunctionality() {
        HomePage homePage = new HomePage(driver);
        String searchTerm = "חישוב סכום דמי לידה ליום";

        homePage.search(searchTerm);

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(By.tagName("h1"), "דמי לידה"));

        String actualTitle = homePage.getPageTitleText();
        assertTrue(actualTitle.contains("דמי לידה"), "כותרת הדף לא תואמת");
    }
}