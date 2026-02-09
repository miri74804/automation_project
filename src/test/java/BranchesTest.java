import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class BranchesTest extends BaseTest {
    @Test
    public void testBranchSearchFlow() {
        HomePage homePage = new HomePage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        homePage.clickBranches();
        BranchesPage branchesPage = new BranchesPage(driver);
        branchesPage.selectFirstCityFromList();
        SingleBranchPage singlePage = branchesPage.selectFirstBranch();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h1")));

        String title = singlePage.getPageTitleText();
        assertTrue(!title.isEmpty(), "כותרת דף הסניף לא נטענה");
    }

    @Test
    public void testBranchInfoDisplayed() {
        HomePage homePage = new HomePage(driver);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        homePage.clickBranches();
        BranchesPage branchesPage = new BranchesPage(driver);
        branchesPage.selectFirstCityFromList();
        SingleBranchPage singlePage = branchesPage.selectFirstBranch();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h1")));

        assertTrue(singlePage.isAddressDisplayed(), "לא מופיע מידע על כתובת");
        assertTrue(singlePage.isPublicReceptionDisplayed(), "לא מופיע מידע על קבלת קהל");
        assertTrue(singlePage.isPhoneResponseDisplayed(), "לא מופיע מידע על מענה טלפוני");
    }
}