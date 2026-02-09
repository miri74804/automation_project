import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UnemploymentCalculatorPage extends BtlBasePage {

    public UnemploymentCalculatorPage(WebDriver driver) {
        super(driver);
    }

    /**
     * בדף מחשבוני דמי אבטלה - לחיצה על "חישוב דמי אבטלה"
     */
    public void clickCalculateUnemployment() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        WebElement calcLink = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//a[contains(text(),'חישוב דמי אבטלה')]")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", calcLink);
        calcLink.click();
    }

    /**
     * מילוי תאריך הפסקת עבודה - עד חודש אחורה מהתאריך הנוכחי
     */
    public void fillEndWorkDate() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        String endDate = LocalDate.now().minusMonths(1).format(DateTimeFormatter.ofPattern("dd/MM/yyyy"));

        // חיפוש שדה תאריך - מתעלמים משדה החיפוש TopQuestions
        List<WebElement> textInputs = wait.until(d ->
            d.findElements(By.xpath("//input[@type='text']")));

        for (WebElement input : textInputs) {
            try {
                String id = input.getAttribute("id");
                if ("TopQuestions".equals(id)) continue;
                if (input.isDisplayed() && input.isEnabled()) {
                    ((JavascriptExecutor) driver).executeScript(
                        "arguments[0].scrollIntoView({block: 'center'});", input);
                    input.clear();
                    input.sendKeys(endDate);
                    input.sendKeys(Keys.TAB);
                    break;
                }
            } catch (Exception ignore) {
            }
        }
    }

    /**
     * בחירת גיל: מעל 28
     */
    public void selectAgeAbove28() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // ניסיון ראשון: radio button או label
        try {
            WebElement ageOption = wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//label[contains(text(),'מעל 28')] | //label[contains(text(),'28')] | //input[contains(@value,'28')]")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", ageOption);
            ageOption.click();
            return;
        } catch (Exception e) {
        }

        // ניסיון שני: select dropdown
        try {
            WebElement select = driver.findElement(By.xpath("//select"));
            new org.openqa.selenium.support.ui.Select(select).selectByIndex(1);
        } catch (Exception e) {
        }
    }

    /**
     * לחיצה על כפתור המשך
     */
    public void clickContinue() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement continueBtn = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//input[contains(@value,'המשך')] | //button[contains(text(),'המשך')] | //a[contains(text(),'המשך')]")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", continueBtn);
        continueBtn.click();
    }

    /**
     * מילוי סכומי השתכרות של 6 חודשים אחרונים
     */
    public void fillSalaryAmounts() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.presenceOfElementLocated(
            By.xpath("//input[@type='text' or @type='number']")));

        List<WebElement> salaryInputs = driver.findElements(
            By.xpath("//input[@type='text' or @type='number']"));
        int count = 0;
        for (WebElement input : salaryInputs) {
            try {
                String id = input.getAttribute("id");
                if ("TopQuestions".equals(id)) continue;
                if (input.isDisplayed() && input.isEnabled()) {
                    ((JavascriptExecutor) driver).executeScript(
                        "arguments[0].scrollIntoView({block: 'center'});", input);
                    input.clear();
                    int salary = 8000 + (int) (Math.random() * 7000);
                    input.sendKeys(String.valueOf(salary));
                    count++;
                    if (count >= 6) break;
                }
            } catch (Exception ignore) {
            }
        }
    }

    /**
     * בדיקה שמופיע דף תוצאות חישוב
     */
    public boolean isResultsPageDisplayed() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'תוצאות חישוב')] | //*[contains(text(),'שכר יומי ממוצע')]")));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * בדיקה: שכר יומי ממוצע לצורך חישוב דמי אבטלה
     */
    public boolean isDailyAverageSalaryDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            return wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'שכר יומי ממוצע')]"))).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * בדיקה: דמי אבטלה ליום
     */
    public boolean isDailyUnemploymentDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            return wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'דמי אבטלה ליום')]"))).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    /**
     * בדיקה: דמי אבטלה לחודש
     */
    public boolean isMonthlyUnemploymentDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            return wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'לחודש') or contains(text(),'חודשי')]"))).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
