package pages;


import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import utils.CommonActions;
import utils.ConfigReader;
import utils.DriverManager;


import java.util.Arrays;
import java.util.List;
import java.util.Random;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import java.time.Duration;

public class LeavePage extends BasePage {

    String mrEmail = ConfigReader.getMrEmail();
    String mrPassword = ConfigReader.getMrPassword();
    String companyCode = ConfigReader.getCompanyCode();

    SimpleDateFormat sdf = new SimpleDateFormat("dd MMMM yyyy", Locale.ENGLISH);
    String today = sdf.format(new Date());

    // Build xpath with today's date


    public String UTILITY ="//android.view.ViewGroup[@content-desc=\"Utility\"]";
    public String LEAVE ="//android.view.ViewGroup[@content-desc=\"Leave\"]/android.widget.ImageView";
    public String ADDBUTTON ="//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup[4]/android.widget.ImageView";
    public String HALFDAY ="//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[1]";
    public String FULLDAY ="//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[2]";
    public String MULTIPLEDAY ="//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[3]";
    public String LEAVETYPE ="//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[4]";
    public String SICKLEAVE ="//android.widget.TextView[@text=\"Sick Leave\"]";
    public String CASUALLEAVE ="//android.widget.TextView[@text=\"Casual Leave\"]";
    public String PRIVILAGELEAVE ="//android.widget.TextView[@text=\"Privilege Leave\"]";
    public String EMERGENCYLEAVE ="//android.widget.TextView[@text=\"Emergency Leave\"]";
    public String MEDICALEMERGENCYLEAVE ="//android.widget.TextView[@text=\"Medical Emergency \"]";
    public String FROMDATE ="//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[5]/android.widget.TextView   ";
    public String TODATE ="//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[6]";
    public String FROMDATEVAL = "//android.view.View[@content-desc=\"" + today + "\"]";
    public String OKBUTTON = "//android.widget.Button[@resource-id=\"android:id/button1\"]";
    public String REASON = "//android.widget.EditText";
    public String SUBMIT = "//android.view.ViewGroup[@content-desc=\"Submit\"]";
    public String LEAVEALREADYADDED = "//android.widget.TextView[@text=\"Leave already added in this date\"]";
    public String LEAVEADDEDSUCCESS = "//android.widget.TextView[@text=\"Leave added successfully\"]";
    public String BACKBUTTON = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup[1]/android.widget.ImageView";


    public void leaveAddedTest() {
        WebElement leaveAlreadyAddedMessage = driver.findElement(By.xpath(LEAVEALREADYADDED));
        if(leaveAlreadyAddedMessage.isDisplayed()){

            commonActions.waitForElement(By.xpath(BACKBUTTON));
            commonActions.click(By.xpath(BACKBUTTON));

        }
        else{
            commonActions.logPrint("No Need");
        }
    }
    public void assertLeaveAddedSuccess() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

        try {
            WebElement toastMsg = (WebElement) wait.until(
                    ExpectedConditions.presenceOfElementLocated(By.xpath(LEAVEADDEDSUCCESS))
            );

            Assert.assertTrue(toastMsg.isDisplayed(), "❌ Toast not displayed!");
            System.out.println("✅ Toast displayed: " + toastMsg.getText());

        } catch (Exception e) {
            Assert.fail("❌ Leave added success toast did not appear!");
        }
    }

    public String randomLeave(){
        List<String> leaves = Arrays.asList(
                SICKLEAVE,
                CASUALLEAVE,
                PRIVILAGELEAVE,
                EMERGENCYLEAVE,
                MEDICALEMERGENCYLEAVE
        );

        Random random = new Random();
        int index = random.nextInt(leaves.size());
        String randomLeaveXpath = leaves.get(index);
        String randomLeaveXpathVal = randomLeaveXpath.toString();
        return randomLeaveXpathVal;

    }

    public void addHalfDayLeave(){

        commonActions.scrollToElement(By.xpath(UTILITY));
        commonActions.click(By.xpath(UTILITY));

        commonActions.waitForElement(By.xpath(LEAVE));
        commonActions.click(By.xpath(LEAVE));

        commonActions.waitForElement(By.xpath(ADDBUTTON));
        commonActions.click(By.xpath(ADDBUTTON));

        commonActions.waitForElement(By.xpath(HALFDAY));
        commonActions.click(By.xpath(HALFDAY));

        commonActions.waitForElement(By.xpath(LEAVETYPE));
        commonActions.click(By.xpath(LEAVETYPE));

        System.out.println("Randomly Selected Leave" + randomLeave());

        commonActions.waitForElement(By.xpath(randomLeave()));
        commonActions.click(By.xpath(randomLeave()));

        commonActions.waitForElement(By.xpath(FROMDATE));
        commonActions.click(By.xpath(FROMDATE));

        commonActions.click(By.xpath(commonActions.selectToday()));

        commonActions.waitForElement(By.xpath(OKBUTTON));
        commonActions.click(By.xpath(OKBUTTON));

        commonActions.waitForElement(By.xpath(REASON));
        commonActions.type(By.xpath(REASON), randomLeave());

        commonActions.waitForElement(By.xpath(SUBMIT));
        commonActions.click(By.xpath(SUBMIT));

        assertLeaveAddedSuccess();
        leaveAddedTest();

    }

    public void addFullDayLeave(){

//        commonActions.scrollToElement(By.xpath(UTILITY));
//        commonActions.click(By.xpath(UTILITY));
//
//        commonActions.waitForElement(By.xpath(LEAVE));
//        commonActions.click(By.xpath(LEAVE));

        commonActions.waitForElement(By.xpath(ADDBUTTON));
        commonActions.click(By.xpath(ADDBUTTON));

        commonActions.waitForElement(By.xpath(FULLDAY));
        commonActions.click(By.xpath(FULLDAY));

        commonActions.waitForElement(By.xpath(LEAVETYPE));
        commonActions.click(By.xpath(LEAVETYPE));

        System.out.println("Randomly Selected Leave" + randomLeave());

        commonActions.waitForElement(By.xpath(randomLeave()));
        commonActions.click(By.xpath(randomLeave()));

        commonActions.waitForElement(By.xpath(FROMDATE));
        commonActions.click(By.xpath(FROMDATE));

        commonActions.click(By.xpath(commonActions.selectTomorrow()));

        commonActions.waitForElement(By.xpath(OKBUTTON));
        commonActions.click(By.xpath(OKBUTTON));

        commonActions.waitForElement(By.xpath(REASON));
        commonActions.type(By.xpath(REASON), randomLeave());

        commonActions.waitForElement(By.xpath(SUBMIT));
        commonActions.click(By.xpath(SUBMIT));

        assertLeaveAddedSuccess();
        leaveAddedTest();


    }

    public void addMultipleDayLeave(){

//        commonActions.scrollToElement(By.xpath(UTILITY));
//        commonActions.click(By.xpath(UTILITY));
//
//        commonActions.waitForElement(By.xpath(LEAVE));
//        commonActions.click(By.xpath(LEAVE));

        commonActions.waitForElement(By.xpath(ADDBUTTON));
        commonActions.click(By.xpath(ADDBUTTON));

        commonActions.waitForElement(By.xpath(MULTIPLEDAY));
        commonActions.click(By.xpath(MULTIPLEDAY));

        commonActions.waitForElement(By.xpath(LEAVETYPE));
        commonActions.click(By.xpath(LEAVETYPE));

        List<String> leaves = Arrays.asList(
                SICKLEAVE,
                CASUALLEAVE,
                PRIVILAGELEAVE,
                EMERGENCYLEAVE,
                MEDICALEMERGENCYLEAVE
        );

        Random random = new Random();
        int index = random.nextInt(leaves.size());
        String randomLeaveXpath = leaves.get(index);
        String randomLeaveXpathVal = randomLeaveXpath.toString();

        System.out.println("Randomly Selected Leave" + randomLeave());

        commonActions.waitForElement(By.xpath(randomLeave()));
        commonActions.click(By.xpath(randomLeave()));

        commonActions.waitForElement(By.xpath(FROMDATE));
        commonActions.click(By.xpath(FROMDATE));

        commonActions.click(By.xpath(commonActions.selectToday()));

        commonActions.waitForElement(By.xpath(OKBUTTON));
        commonActions.click(By.xpath(OKBUTTON));

        commonActions.waitForElement(By.xpath(TODATE));
        commonActions.click(By.xpath(TODATE));

        commonActions.click(By.xpath(commonActions.selectDayAfterTomorrow()));

        commonActions.waitForElement(By.xpath(OKBUTTON));
        commonActions.click(By.xpath(OKBUTTON));

        commonActions.waitForElement(By.xpath(REASON));
        commonActions.type(By.xpath(REASON), randomLeave());

        commonActions.waitForElement(By.xpath(SUBMIT));
        commonActions.click(By.xpath(SUBMIT));

        assertLeaveAddedSuccess();
        leaveAddedTest();

    }

}
