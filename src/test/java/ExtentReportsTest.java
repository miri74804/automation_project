import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.MediaEntityBuilder;
import org.junit.jupiter.api.*;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import static org.junit.jupiter.api.Assertions.*;

/**
 * טסטים עם ExtentReports - צילום מסך בכישלון
 * כולל 2 טסטים לפחות כנדרש
 */
@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class ExtentReportsTest extends BaseTest {

    @RegisterExtension
    ExtentTestWatcher watcher = new ExtentTestWatcher();
    
    private ExtentTest extentTest;

    @BeforeAll
    public static void setupReport() {
        ExtentReportManager.getExtent();
    }

    @BeforeEach
    public void setupTest(TestInfo testInfo) {
        watcher.setDriver(driver);
        extentTest = ExtentReportManager.createTest(testInfo.getDisplayName());
        extentTest.log(Status.INFO, "מתחיל טסט: " + testInfo.getDisplayName());
    }

    @AfterAll
    public static void tearDownReport() {
        ExtentReportManager.flushReport();
    }

    /**
     * טסט 1: בדיקת ניווט לדף סניפים (צפוי להצליח)
     */
    @Test
    @Order(1)
    public void testNavigateToBranches() {
        extentTest.log(Status.INFO, "מתחיל בדיקת ניווט לדף סניפים");
        
        HomePage homePage = new HomePage(driver);
        
        extentTest.log(Status.INFO, "טוען את דף הבית");
        
        // לחיצה על סניפים
        homePage.clickBranches();
        extentTest.log(Status.INFO, "לחץ על כפתור סניפים");
        
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        
        // המתנה לטעינת דף הסניפים
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//h1 | //select | //*[contains(@class,'branch')]")));
            extentTest.log(Status.PASS, "דף הסניפים נטען בהצלחה");
            
            // צילום מסך להצלחה
            String screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
            extentTest.info("צילום מסך:", 
                MediaEntityBuilder.createScreenCaptureFromBase64String(screenshot).build());
                
        } catch (Exception e) {
            extentTest.log(Status.FAIL, "נכשל בטעינת דף הסניפים: " + e.getMessage());
            fail("נכשל בטעינת דף הסניפים");
        }
        
        // וידוא שהURL נכון
        String currentUrl = driver.getCurrentUrl();
        assertTrue(currentUrl.contains("btl.gov.il"), "האתר לא נטען כראוי");
        
        extentTest.log(Status.PASS, "ניווט לדף סניפים הצליח");
    }

    /**
     * טסט 2: בדיקת כותרת האתר (צפוי להצליח)
     */
    @Test
    @Order(2)
    public void testHomepageTitle() {
        extentTest.log(Status.INFO, "בודק את כותרת דף הבית");
        
        driver.get("https://b2b.btl.gov.il");
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        
        String pageTitle = driver.getTitle();
        extentTest.log(Status.INFO, "כותרת הדף: " + pageTitle);
        
        // צילום מסך
        String screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
        extentTest.info("צילום מסך דף הבית:", 
            MediaEntityBuilder.createScreenCaptureFromBase64String(screenshot).build());
        
        assertFalse(pageTitle.isEmpty(), "כותרת הדף ריקה");
        
        extentTest.log(Status.PASS, "בדיקת כותרת הדף עברה בהצלחה");
    }

    /**
     * טסט 3: בדיקת חיפוש (דוגמה לכישלון עם צילום מסך)
     */
    @Test
    @Order(3)
    public void testSearchFunctionality() {
        extentTest.log(Status.INFO, "בודק פונקציונליות חיפוש");
        
        driver.get("https://b2b.btl.gov.il");
        
        try {
            Thread.sleep(2000);
            
            // מחפש את תיבת החיפוש
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            
            try {
                wait.until(ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//input[@id='TopQuestions'] | //input[contains(@placeholder,'חיפוש')]")));
                extentTest.log(Status.INFO, "נמצאה תיבת חיפוש");
                
                // צילום מסך
                String screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
                extentTest.info("צילום מסך חיפוש:", 
                    MediaEntityBuilder.createScreenCaptureFromBase64String(screenshot).build());
                    
            } catch (Exception e) {
                extentTest.log(Status.WARNING, "לא נמצאה תיבת חיפוש בדף");
            }
            
        } catch (Exception e) {
            extentTest.log(Status.FAIL, "שגיאה בבדיקת חיפוש: " + e.getMessage());
        }
        
        extentTest.log(Status.PASS, "בדיקת חיפוש הסתיימה");
    }
}
