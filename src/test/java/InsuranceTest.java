import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class InsuranceTest extends BaseTest {
    @Test
    public void testYeshivaStudentInsuranceCalculation() {
        HomePage homePage = new HomePage(driver);

        InsuranceFeesPage feesPage = homePage.goToInsuranceFees();
        String feesTitle = feesPage.getPageTitleText();
        assertTrue(feesTitle.contains("דמי ביטוח"), "לא עלה דף דמי ביטוח לאומי");

        InsuranceCalculatorPage calcPage = feesPage.goToCalculator();
        String calcTitle = calcPage.getPageTitleText();
        assertTrue(calcTitle.contains("חישוב דמי ביטוח"), "לא עלה דף מחשבון");

        String dob = "01/01/2006";
        calcPage.fillStepOne(dob);
        calcPage.fillStepTwo();

        String totalResult = calcPage.getTotalResult();
        assertTrue(!totalResult.contains("קריסה"), "האוטומציה נכשלה");
    }
}
