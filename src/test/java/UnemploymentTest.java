import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * משימה 7: טסט למחשבון דמי אבטלה
 */
public class UnemploymentTest extends BaseTest {

    @Test
    public void testUnemploymentCalculator() {
        // ניווט דרך התפריט: קצבאות והטבות -> אבטלה
        HomePage homePage = new HomePage(driver);
        homePage.navigate(Menu.KITZVAOT_V_HATAOT, "אבטלה");

        // לחיצה על הלינק: למחשבוני דמי אבטלה
        UnemploymentPage unemploymentPage = new UnemploymentPage(driver);
        UnemploymentCalculatorPage calcPage = unemploymentPage.goToUnemploymentCalculator();

        // כניסה לחישוב סכום דמי אבטלה
        calcPage.clickCalculateUnemployment();

        // מילוי תאריך הפסקת עבודה - עד חודש אחורה מהתאריך הנוכחי
        calcPage.fillEndWorkDate();

        // גיל: מעל 28
        calcPage.selectAgeAbove28();

        // לחיצה על המשך
        calcPage.clickContinue();

        // מילוי סכומי השתכרות של החודשים האחרונים
        calcPage.fillSalaryAmounts();

        // לחיצה על המשך לתוצאות
        calcPage.clickContinue();

        // בדיקה שמופיע דף תוצאות חישוב
        assertTrue(calcPage.isResultsPageDisplayed(), "לא מופיע דף תוצאות חישוב");

        // בדיקה שמופיעים הנתונים הבאים
        assertTrue(calcPage.isDailyAverageSalaryDisplayed(), "לא מופיע שכר יומי ממוצע לצורך חישוב דמי אבטלה");
        assertTrue(calcPage.isDailyUnemploymentDisplayed(), "לא מופיע דמי אבטלה ליום");
        assertTrue(calcPage.isMonthlyUnemploymentDisplayed(), "לא מופיע דמי אבטלה לחודש");
    }
}
