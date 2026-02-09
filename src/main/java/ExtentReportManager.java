import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

/**
 * מנהל דוחות ExtentReports - Singleton
 */
public class ExtentReportManager {
    
    private static ExtentReports extent;
    private static final ThreadLocal<ExtentTest> test = new ThreadLocal<>();
    
    private ExtentReportManager() {}
    
    /**
     * יצירת או החזרת אובייקט ExtentReports
     */
    public static synchronized ExtentReports getExtent() {
        if (extent == null) {
            String reportPath = System.getProperty("user.dir") + "/target/ExtentReport.html";
            ExtentSparkReporter spark = new ExtentSparkReporter(reportPath);
            
            spark.config().setTheme(Theme.STANDARD);
            spark.config().setDocumentTitle("BTL Automation Report");
            spark.config().setReportName("דוחות אוטומציה - ביטוח לאומי");
            spark.config().setEncoding("UTF-8");
            
            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("מערכת הפעלה", System.getProperty("os.name"));
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
            extent.setSystemInfo("אתר בדיקה", "https://b2b.btl.gov.il");
        }
        return extent;
    }
    
    /**
     * יצירת טסט חדש בדוח
     */
    public static ExtentTest createTest(String testName) {
        ExtentTest extentTest = getExtent().createTest(testName);
        test.set(extentTest);
        return extentTest;
    }
    
    /**
     * יצירת טסט חדש עם תיאור
     */
    public static ExtentTest createTest(String testName, String description) {
        ExtentTest extentTest = getExtent().createTest(testName, description);
        test.set(extentTest);
        return extentTest;
    }
    
    /**
     * החזרת הטסט הנוכחי
     */
    public static ExtentTest getTest() {
        return test.get();
    }
    
    /**
     * סיום ושמירת הדוח
     */
    public static void flushReport() {
        if (extent != null) {
            extent.flush();
        }
    }
}
