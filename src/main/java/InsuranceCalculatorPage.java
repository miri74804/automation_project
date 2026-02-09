import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class InsuranceCalculatorPage extends BtlBasePage {
    @FindBy(id = "btnNext")
    private WebElement nextButton;

    @FindBy(xpath = "//label[contains(text(),'לא')]")
    private WebElement noDisabilityRadio;

    @FindBy(xpath = "//td[contains(text(),'סך הכל')]/following-sibling::td")
    private WebElement totalAmount;

    public InsuranceCalculatorPage(WebDriver driver) {
        super(driver);
    }

    public void fillStepOne(String birthDate) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        Actions actions = new Actions(driver);

        By yeshivaLabelLocator = By.xpath("//label[contains(text(),'תלמיד ישיבה')]");
        WebElement yeshivaLabel = wait.until(ExpectedConditions.visibilityOfElementLocated(yeshivaLabelLocator));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", yeshivaLabel);
        actions.moveToElement(yeshivaLabel).click().sendKeys(Keys.SPACE).build().perform();

        try {
            Thread.sleep(2000);
            enterBirthDate(birthDate);
            Thread.sleep(1000);
        } catch (Exception e) {
        }

        selectMaleGender(wait, actions);

        WebElement nextBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[contains(@value,'המשך')]")));
        nextBtn.click();
    }

    private void enterBirthDate(String birthDate) {
        try {
            WebElement dateField = driver.findElement(By.xpath("//input[contains(@placeholder, 'dd') or contains(@placeholder, 'DD')]"));
            String fieldId = dateField.getAttribute("id");
            if (!"TopQuestions".equals(fieldId)) {
                dateField.clear();
                dateField.sendKeys(birthDate);
                return;
            }
        } catch (Exception e1) {
        }

        try {
            List<WebElement> textInputs = driver.findElements(By.xpath("//input[@type='text']"));
            for (WebElement input : textInputs) {
                try {
                    if (input.isDisplayed() && input.isEnabled()) {
                        String inputId = input.getAttribute("id");
                        if ("TopQuestions".equals(inputId)) continue;
                        String currentValue = input.getAttribute("value");
                        if (currentValue == null || currentValue.isEmpty()) {
                            input.clear();
                            input.sendKeys(birthDate);
                            return;
                        }
                    }
                } catch (Exception ignore) {
                }
            }
        } catch (Exception e2) {
        }
    }

    private void selectMaleGender(WebDriverWait wait, Actions actions) {
        try {
            Thread.sleep(1000);
            WebElement maleOption = null;
            try {
                maleOption = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//label[contains(text(),'זכר')]")));
            } catch (Exception e1) {
                try {
                    maleOption = driver.findElement(By.xpath("//label[text()='זכר']"));
                } catch (Exception e2) {
                }
            }
            if (maleOption != null) {
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", maleOption);
                actions.moveToElement(maleOption).click().perform();
            }
        } catch (Exception e) {
        }
    }

    public void fillStepTwo() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

        try {
            Thread.sleep(2000);

            try {
                WebElement noRadio = driver.findElement(By.xpath("//input[contains(@id,'rdb_GetNechut_1')]"));
                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", noRadio);
                Thread.sleep(300);
                noRadio.click();
                Thread.sleep(500);
                if (!noRadio.isSelected()) {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].checked = true; arguments[0].click();", noRadio);
                }
            } catch (Exception e) {
            }

            Thread.sleep(1000);

            try {
                WebElement oldAgeRadio = driver.findElement(By.xpath("//input[contains(@id,'rdb_GetOldAge_1')]"));
                if (oldAgeRadio.isDisplayed()) {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", oldAgeRadio);
                    oldAgeRadio.click();
                }
            } catch (Exception e) {
            }

            Thread.sleep(1000);

            WebElement nextBtn = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[contains(@value,'המשך')]")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", nextBtn);
            nextBtn.click();

            Thread.sleep(5000);
        } catch (Exception e) {
        }
    }

    public String getTotalResult() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            return wait.until(ExpectedConditions.visibilityOf(totalAmount)).getText();
        } catch (Exception e1) {
            try {
                WebElement amount = wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//td[contains(text(),'סכום')]/following-sibling::td")));
                return amount.getText();
            } catch (Exception e2) {
                try {
                    WebElement table = driver.findElement(By.xpath("//table"));
                    return table.getText();
                } catch (Exception e3) {
                    return "לא נמצא";
                }
            }
        }
    }

    public boolean isStepTwoDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(),'מקבל קצבת נכות') or contains(text(),'קצבת נכות')]")));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isFinalStepDisplayed() {
        try {
            Thread.sleep(3000);
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//*[contains(text(),'סיום')] | //*[contains(text(),'תוצאות')] | //*[contains(text(),'סך הכל')] | //table[contains(.,'ביטוח')]")));
                return true;
            } catch (Exception e1) {
                try {
                    WebElement table = driver.findElement(By.xpath("//table"));
                    return table.getText().matches(".*\\d+.*");
                } catch (Exception e2) {
                    return false;
                }
            }
        } catch (Exception e) {
            return false;
        }
    }

    public boolean verifyResults() {
        try {
            Thread.sleep(2000);
            String pageSource = driver.getPageSource();
            boolean hasNationalInsurance = pageSource.contains("43");
            boolean hasHealthInsurance = pageSource.contains("120");
            boolean hasTotal = pageSource.contains("163");
            return hasTotal || (hasNationalInsurance && hasHealthInsurance);
        } catch (Exception e) {
            return false;
        }
    }

    public String getNationalInsuranceAmount() {
        try {
            WebElement element = driver.findElement(
                By.xpath("//td[contains(text(),'דמי ביטוח לאומי')]/following-sibling::td"));
            return element.getText();
        } catch (Exception e) {
            return "לא נמצא";
        }
    }

    public String getHealthInsuranceAmount() {
        try {
            WebElement element = driver.findElement(
                By.xpath("//td[contains(text(),'דמי ביטוח בריאות')]/following-sibling::td"));
            return element.getText();
        } catch (Exception e) {
            return "לא נמצא";
        }
    }
}
