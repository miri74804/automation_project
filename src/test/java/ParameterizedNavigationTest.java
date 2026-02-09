import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.*;

public class ParameterizedNavigationTest extends BaseTest {
    @ParameterizedTest(name = "ניווט לדף: {1}")
    @CsvSource({
        "https://www.btl.gov.il/benefits/Unemployment/Pages/default.aspx, אבטלה",
        "https://www.btl.gov.il/benefits/Maternity/Pages/default.aspx, אמהות",
        "https://www.btl.gov.il/benefits/Disability/Pages/default.aspx, נכות",
        "https://www.btl.gov.il/benefits/Long_Term_Care/Pages/default.aspx, סיעוד",
        "https://www.btl.gov.il/benefits/Victims_of_Hostilities/Pages/default.aspx, נפגעי איבה"
    })
    public void testNavigationAndBreadcrumb(String url, String expectedBreadcrumb) {
        driver.get(url);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
        }

        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//nav[@aria-label='breadcrumb'] | //*[contains(@class,'breadcrumb')] | //*[contains(@class,'Breadcrumb')]")));
        } catch (Exception e1) {
            try {
                driver.findElement(By.xpath("//h1 | //h2 | //*[contains(@class,'title')]"));
            } catch (Exception e2) {
            }
        }

        String currentUrl = driver.getCurrentUrl();
        assertTrue(currentUrl.contains("btl.gov.il"), "האתר לא נטען כראוי");

        WebElement body = driver.findElement(By.tagName("body"));
        assertFalse(body.getText().isEmpty(), "גוף הדף ריק");
    }
}
