import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.junit.jupiter.api.extension.TestWatcher;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.util.Optional;

/**
 * JUnit 5 Extension לצילום מסך בכישלון והוספה לדוח
 */
public class ExtentTestWatcher implements TestWatcher {
    
    private WebDriver driver;
    
    public ExtentTestWatcher() {}
    
    public void setDriver(WebDriver driver) {
        this.driver = driver;
    }
    
    @Override
    public void testSuccessful(ExtensionContext context) {
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            test.log(Status.PASS, "הטסט עבר בהצלחה: " + context.getDisplayName());
        }
    }
    
    @Override
    public void testFailed(ExtensionContext context, Throwable cause) {
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            test.log(Status.FAIL, "הטסט נכשל: " + cause.getMessage());
            
            // צילום מסך בכישלון
            if (driver != null) {
                try {
                    String base64Screenshot = ((TakesScreenshot) driver)
                            .getScreenshotAs(OutputType.BASE64);
                    test.fail("צילום מסך בכישלון:",
                            MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());
                } catch (Exception e) {
                    test.log(Status.WARNING, "לא הצליח לצלם מסך: " + e.getMessage());
                }
            }
        }
    }
    
    @Override
    public void testAborted(ExtensionContext context, Throwable cause) {
        ExtentTest test = ExtentReportManager.getTest();
        if (test != null) {
            test.log(Status.SKIP, "הטסט בוטל: " + cause.getMessage());
        }
    }
    
    @Override
    public void testDisabled(ExtensionContext context, Optional<String> reason) {
        ExtentTest test = ExtentReportManager.createTest(context.getDisplayName());
        test.log(Status.SKIP, "הטסט מושבת: " + reason.orElse("ללא סיבה"));
    }
}
