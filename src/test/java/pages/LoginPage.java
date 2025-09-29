package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;
import utils.DriverManager;

import java.time.Duration;
import java.util.List;

public class LoginPage extends BasePage {

    String mrEmail = ConfigReader.getMrEmail();
    String mrPassword = ConfigReader.getMrPassword();
    String companyCode = ConfigReader.getCompanyCode();
    String asmEmail = ConfigReader.getAsmEmail();
    String asmPassword = ConfigReader.getAsmPassword();
    String mrName = ConfigReader.getMrName();
    String asmName = ConfigReader.getAsmName();
    String rsmName = ConfigReader.getRsmName();

    //Location setup xpath
    public String WHILEUSINGTHEAPP = "//android.widget.Button[@resource-id=\"com.android.permissioncontroller:id/permission_allow_foreground_only_button\"]";
    public String ALLOWBTN = "//android.widget.Button[@resource-id=\"com.android.permissioncontroller:id/permission_allow_button\"]";
    public String ALLOWALLBTN = "//android.widget.Button[@resource-id=\"com.android.permissioncontroller:id/permission_allow_all_button\"]";
    public String WHILEUSINGAPP = "//android.widget.Button[@resource-id=\"com.android.permissioncontroller:id/permission_allow_foreground_only_button\"]";
    public String ALLOWBUTTON = "//android.widget.Button[@resource-id=\"com.android.permissioncontroller:id/permission_allow_button\"]";
    public String ALLOWALLTHETIMERADIO = "//android.widget.RadioButton[@resource-id=\"com.android.permissioncontroller:id/allow_always_radio_button\"]";
    public String BACKBTNLOCATION = "//android.widget.ImageButton[@content-desc=\"Navigate up\"]";
    public String BACKBTNLOCATION2 = "//android.widget.ImageButton[@content-desc=\"Back\"]";

    //Daily tour plan locators
    public String DAILYTOURPLANBTN = "//android.view.ViewGroup[@content-desc=\"Daily Tour Plan\"]";
    public String PLUSHICON = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup[4]/android.widget.ImageView";
    public String ROUTDRP = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[2]/android.widget.TextView";
    public String FIRSTROUT = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[1]";
    public String CLOSEBTN = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.widget.ImageView";
    public String SUBROUTEDRP = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[3]/android.widget.TextView";
    public String FIRSTSUBROUT = "//android.view.ViewGroup[@content-desc=\"A, Ahmedabad(Gujarat)>Ahmedabad(Gujarat)\"]";
    public String CLOSEBTNSUBROUT = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.widget.ImageView";
    public String NEXTBTNDTP = "//android.view.ViewGroup[@content-desc=\"Next\"]";

    //Login Page
    public String COMPANYCODEINP = "//android.widget.EditText[@text=\"Company Code\"]";
    public String SUBMITBTN = "//android.widget.TextView[@text=\"Submit\"]";
    public String NEXTBTN = "//android.widget.TextView[@text=\"Next\"]";
    public String NEXTBTNVAL = "//android.view.ViewGroup[@content-desc=\"Next\"]";
    public String GETSTARTEDBTN = "//android.widget.TextView[@text=\"Get Started\"]";
    public String EMAILINP = "//android.widget.EditText[@text=\"E-mail\"]";
    public String PASSWORDINP = "//android.widget.EditText[@text=\"Password\"]";
    public String SIGNUPBTN = "//android.widget.TextView[@text=\"Sign In\"]";
    public String MASTERSYNC = "//android.widget.TextView[@text=\"Master Sync\"]";

    //Logout xpaths
    public String PROFILEBTN = "//android.view.ViewGroup[@content-desc=\"Profile\"]";
    public String BACKBTN = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup[1]/android.widget.ImageView";
    public String LOGOUTBTN = "//android.view.ViewGroup[@content-desc=\"Logout\"]";
    public String SFCMANUALCRON = "//android.widget.TextView[@text=\"One moment,\"]";
    public String SFCMANUALCRONBUTTON = "//android.view.ViewGroup[@content-desc=\"SFC Manual Cron\"]/android.widget.ImageView";

    public void locationSetup() {

        commonActions.logPrint("step:: Click on the next button");

    }

    public boolean isElementPresent(By locator, int waitTimeInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(waitTimeInSeconds));
            wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void waitForLoadingWithMultipleFallbacks(int maxWaitTimeInSeconds) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(maxWaitTimeInSeconds));

        try {
            commonActions.logPrint("Starting comprehensive loading wait...");

            // Strategy 1: Wait for Process Tracker to appear first (confirms loading started)
            try {
                wait.until(ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//android.widget.TextView[@text='Process Tracker']")
                ));
                commonActions.logPrint("Process Tracker detected, waiting for completion...");
            } catch (TimeoutException e) {
                commonActions.logPrint("Process Tracker not found, checking for Get Started directly...");
            }

            // Strategy 2: Wait for completion using multiple conditions
            wait.until(ExpectedConditions.or(
                    // Option A: Process Tracker disappears
                    ExpectedConditions.invisibilityOfElementLocated(
                            By.xpath("//android.widget.TextView[@text='Process Tracker']")
                    ),
                    // Option B: Get Started button appears
                    ExpectedConditions.elementToBeClickable(
                            By.xpath("//android.widget.TextView[@text='Get Started']")
                    ),
                    // Option C: Percentage reaches 100% (if visible)
                    ExpectedConditions.textToBe(
                            By.xpath("//android.widget.TextView[contains(@text, '%')]"), "100%"
                    )
            ));

            commonActions.logPrint("Loading completed successfully");

            // Small buffer wait to ensure UI is fully loaded
            Thread.sleep(1000);

        } catch (TimeoutException e) {
            commonActions.logPrint("Comprehensive loading wait timed out after " + maxWaitTimeInSeconds + " seconds");
            throw e;
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException("Loading wait was interrupted", e);
        }
    }

    public void clickIfPresent(By locator, int waitTimeInSeconds, String stepDescription) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(waitTimeInSeconds));
            WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            if (element.isDisplayed()) {
                element.click();
                commonActions.logPrint("step:: " + stepDescription + " - clicked successfully");
            }
        } catch (TimeoutException e) {
            commonActions.logPrint("step:: " + stepDescription + " - not displayed, skipping this step");
        } catch (Exception e) {
            commonActions.logPrint("step:: " + stepDescription + " - error: " + e.getMessage());
        }
    }

    public void loginToApp(String email, String password) {

        try {
            WebElement mastersync = driver.findElement(By.xpath(MASTERSYNC));
            //WebElement SFCMANUALCRONBUTTONVAL = driver.findElement(By.xpath(SFCMANUALCRONBUTTON));
            if (mastersync.isDisplayed() ) {
                commonActions.logPrint("Already Logged in");
                return;
            }
        } catch (NoSuchElementException e) {
            commonActions.logPrint("Master Sync button not found");
        }
        try {
            WebElement signIn = driver.findElement(By.xpath(SIGNUPBTN));
            if (signIn.isDisplayed()) {
                commonActions.logPrint("Sign In button is displayed");

                commonActions.logPrint("step:: Enter the email");
                commonActions.waitForElement(By.xpath(EMAILINP));
                commonActions.type(By.xpath(EMAILINP), email);

                commonActions.logPrint("step:: Enter the password");
                commonActions.waitForElement(By.xpath(PASSWORDINP));
                commonActions.type(By.xpath(PASSWORDINP), password);

                commonActions.logPrint("step:: Click on the Sign In button");
                commonActions.waitForElement(By.xpath(SIGNUPBTN));
                commonActions.click(By.xpath(SIGNUPBTN));

                try{
                   // WebElement SFCMANUALCRONs = driver.findElement(By.xpath(SFCMANUALCRON));
                    WebElement SFCMANUALCRONBUTTONVAL = driver.findElement(By.xpath(SFCMANUALCRONBUTTON));
                    commonActions.pause(3);
                    if(SFCMANUALCRONBUTTONVAL.isDisplayed()){
                        commonActions.logPrint("Directors Account");
                        return;
                    }
                }catch(NoSuchElementException e){
                    commonActions.logPrint(e.toString());
                    commonActions.logPrint("Not Directors Account");
                }

                commonActions.logPrint("step:: Click on the Get Started button");
                commonActions.clickWhenVisible(By.xpath("//android.widget.TextView[@text=\"Get Started\"]"), 60);
                return;

            }
        } catch (NoSuchElementException e) {
            commonActions.logPrint("Sign in Button not Found");
        }
        try {
            WebElement nextbutton = driver.findElement(By.xpath(NEXTBTNVAL));

            if (nextbutton.isDisplayed()) {
                commonActions.logPrint("Next button is displayed");
                commonActions.logPrint("step:: Click on the next button");
                commonActions.waitForElement(By.xpath(NEXTBTN));
                commonActions.click(By.xpath(NEXTBTN));

                commonActions.logPrint("step:: Click on the next button");
                commonActions.waitForElement(By.xpath(NEXTBTN));
                commonActions.click(By.xpath(NEXTBTN));

                commonActions.logPrint("step:: Click on the next button");
                commonActions.waitForElement(By.xpath(NEXTBTN));
                commonActions.click(By.xpath(NEXTBTN));

                commonActions.logPrint("step:: Click on the Get Started button");
                commonActions.waitForElement(By.xpath(GETSTARTEDBTN));
                commonActions.click(By.xpath(GETSTARTEDBTN));

                try {

                    WebElement companycodebutton = driver.findElement(By.xpath(COMPANYCODEINP));

                    if (companycodebutton.isDisplayed()) {
                        commonActions.logPrint("Company Code is displayed");
                        commonActions.logPrint("step:: Enter the company code");
                        commonActions.waitForElement(By.xpath(COMPANYCODEINP));
                        commonActions.type(By.xpath(COMPANYCODEINP), companyCode);

                        clickIfPresent(By.xpath(COMPANYCODEINP), 4, "step:: Enter the company code");

                        commonActions.logPrint("step:: Click on the Submit button");
                        commonActions.waitForElement(By.xpath(SUBMITBTN));
                        commonActions.click(By.xpath(SUBMITBTN));

                    }

                } catch (NoSuchElementException e) {
                    commonActions.logPrint("No Company code required");
                }

                commonActions.logPrint("step:: Enter the email");
                commonActions.waitForElement(By.xpath(EMAILINP));
                commonActions.type(By.xpath(EMAILINP), email);

                commonActions.logPrint("step:: Enter the password");
                commonActions.waitForElement(By.xpath(PASSWORDINP));
                commonActions.type(By.xpath(PASSWORDINP), password);

                commonActions.logPrint("step:: Click on the Sign In button");
                commonActions.waitForElement(By.xpath(SIGNUPBTN));
                commonActions.click(By.xpath(SIGNUPBTN));

                try{
                    WebElement SFCMANUALCRONs = driver.findElement(By.xpath(SFCMANUALCRON));
                    WebElement SFCMANUALCRONBUTTONVAL = driver.findElement(By.xpath(SFCMANUALCRONBUTTON));
                    if(!SFCMANUALCRONs.isDisplayed()|| SFCMANUALCRONBUTTONVAL.isDisplayed()){
                        commonActions.logPrint("Directors Account");
                        return;
                    }
                }catch(NoSuchElementException e){
                    commonActions.logPrint("Not Directors Account");
                }

                commonActions.logPrint("step:: Click on the Get Started button");
                commonActions.clickWhenVisible(By.xpath("//android.widget.TextView[@text=\"Get Started\"]"), 60);
                return;

            }
        } catch (NoSuchElementException e) {
            commonActions.logPrint("Next button not found");

        }
        try {
            WebElement whileusingtheapp = driver.findElement(By.xpath(WHILEUSINGTHEAPP));

            if (whileusingtheapp.isDisplayed()) {
                clickIfPresent(By.xpath(WHILEUSINGTHEAPP), 4, "Click on 'While using the app' button");
                clickIfPresent(By.xpath(ALLOWBTN), 2, "Click on 'Allow' button");
                clickIfPresent(By.xpath(ALLOWALLBTN), 2, "Click on 'Allow All' button");
                clickIfPresent(By.xpath(ALLOWBUTTON), 2, "Click on 'Allow ' button");
                clickIfPresent(By.xpath(WHILEUSINGAPP), 2, "Click on 'While using app' button");
                clickIfPresent(By.xpath(ALLOWALLTHETIMERADIO), 2, "Select 'Allow all the time' radio option");
                clickIfPresent(By.xpath(BACKBTNLOCATION), 2, "Click on back button from Location settings");
                clickIfPresent(By.xpath(BACKBTNLOCATION2), 2, "Click on back button from Location settings");

                commonActions.logPrint("step:: Click on the next button");
                commonActions.waitForElement(By.xpath(NEXTBTN));
                commonActions.click(By.xpath(NEXTBTN));

                commonActions.logPrint("step:: Click on the next button");
                commonActions.waitForElement(By.xpath(NEXTBTN));
                commonActions.click(By.xpath(NEXTBTN));

                commonActions.logPrint("step:: Click on the next button");
                commonActions.waitForElement(By.xpath(NEXTBTN));
                commonActions.click(By.xpath(NEXTBTN));

                commonActions.logPrint("step:: Click on the Get Started button");
                commonActions.waitForElement(By.xpath(GETSTARTEDBTN));
                commonActions.click(By.xpath(GETSTARTEDBTN));

                commonActions.logPrint("step:: Enter the company code");
                commonActions.waitForElement(By.xpath(COMPANYCODEINP));
                commonActions.type(By.xpath(COMPANYCODEINP), companyCode);

                clickIfPresent(By.xpath(COMPANYCODEINP), 4, "step:: Enter the company code");
                clickIfPresent(By.xpath(SUBMITBTN), 4, "step:: Enter the company code");

                commonActions.logPrint("step:: Click on the Submit button");
                commonActions.waitForElement(By.xpath(SUBMITBTN));
                commonActions.click(By.xpath(SUBMITBTN));

                commonActions.logPrint("step:: Enter the email");
                commonActions.waitForElement(By.xpath(EMAILINP));
                commonActions.type(By.xpath(EMAILINP), email);

                commonActions.logPrint("step:: Enter the password");
                commonActions.waitForElement(By.xpath(PASSWORDINP));
                commonActions.type(By.xpath(PASSWORDINP), password);

                commonActions.logPrint("step:: Click on the Sign In button");
                commonActions.waitForElement(By.xpath(SIGNUPBTN));
                commonActions.click(By.xpath(SIGNUPBTN));

                try{
                    WebElement SFCMANUALCRONs = driver.findElement(By.xpath(SFCMANUALCRON));

                    WebElement SFCMANUALCRONBUTTONVAL = driver.findElement(By.xpath(SFCMANUALCRONBUTTON));
                    if(!SFCMANUALCRONs.isDisplayed()|| SFCMANUALCRONBUTTONVAL.isDisplayed()){
                        commonActions.logPrint("Directors Account");
                        return;
                    }
                }catch(NoSuchElementException e){
                    commonActions.logPrint("Not Directors Account");
                }

                commonActions.logPrint("step:: Click on the Get Started button");
                commonActions.clickWhenVisible(By.xpath("//android.widget.TextView[@text=\"Get Started\"]"), 60);

            }
        } catch (NoSuchElementException e) {
            commonActions.logPrint("Click on while using button not Found");
        }
//        try{
//            WebElement SFCMANUALCRONs = driver.findElement(By.xpath(SFCMANUALCRON));
//            if(SFCMANUALCRONs.isDisplayed()){
//                commonActions.logPrint("Directors Account");
//                return;
//            }
//        }  catch (NoSuchElementException e) {
//            commonActions.logPrint("Not Directors Account");
//        }
    }

    private void runLoginFlow(String email, String password) {
        clickIfPresent(By.xpath(WHILEUSINGTHEAPP), 4, "Click on 'While using the app' button");
        clickIfPresent(By.xpath(ALLOWBTN), 2, "Click on 'Allow' button");
        clickIfPresent(By.xpath(ALLOWALLBTN), 2, "Click on 'Allow All' button");
        clickIfPresent(By.xpath(ALLOWBUTTON), 2, "Click on 'Allow ' button");
        clickIfPresent(By.xpath(WHILEUSINGAPP), 2, "Click on 'While using app' button");
        clickIfPresent(By.xpath(ALLOWALLTHETIMERADIO), 2, "Select 'Allow all the time' radio option");
        clickIfPresent(By.xpath(BACKBTNLOCATION), 2, "Click on back button from Location settings");
        clickIfPresent(By.xpath(BACKBTNLOCATION2), 2, "Click on back button from Location settings");

        commonActions.logPrint("step:: Click on the next button");
        commonActions.waitForElement(By.xpath(NEXTBTN));
        commonActions.click(By.xpath(NEXTBTN));

        commonActions.logPrint("step:: Click on the next button");
        commonActions.waitForElement(By.xpath(NEXTBTN));
        commonActions.click(By.xpath(NEXTBTN));

        commonActions.logPrint("step:: Click on the next button");
        commonActions.waitForElement(By.xpath(NEXTBTN));
        commonActions.click(By.xpath(NEXTBTN));

        commonActions.logPrint("step:: Click on the Get Started button");
        commonActions.waitForElement(By.xpath(GETSTARTEDBTN));
        commonActions.click(By.xpath(GETSTARTEDBTN));

//        commonActions.logPrint("step:: Enter the company code");
//        commonActions.waitForElement(By.xpath(COMPANYCODEINP));
//        commonActions.type(By.xpath(COMPANYCODEINP), companyCode);

        clickIfPresent(By.xpath(COMPANYCODEINP), 4, "step:: Enter the company code");

        commonActions.logPrint("step:: Click on the Submit button");
        commonActions.waitForElement(By.xpath(SUBMITBTN));
        commonActions.click(By.xpath(SUBMITBTN));

        commonActions.logPrint("step:: Enter the email");
        commonActions.waitForElement(By.xpath(EMAILINP));
        commonActions.type(By.xpath(EMAILINP), email);

        commonActions.logPrint("step:: Enter the password");
        commonActions.waitForElement(By.xpath(PASSWORDINP));
        commonActions.type(By.xpath(PASSWORDINP), password);

        commonActions.logPrint("step:: Click on the Sign In button");
        commonActions.waitForElement(By.xpath(SIGNUPBTN));
        commonActions.click(By.xpath(SIGNUPBTN));

        commonActions.logPrint("step:: Click on the Get Started button");
        commonActions.clickWhenVisible(By.xpath("//android.widget.TextView[@text=\"Get Started\"]"), 60);
    }

    public void logoutFromTheApp() {
        commonActions.logPrint("Step:: Navigating back until Profile button is visible");

        By APPBACKBTN = By.xpath("//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup[1]/android.widget.ImageView");

        int maxTries = 5; // safety limit
        for (int i = 0; i < maxTries; i++) {
            if (!driver.findElements(APPBACKBTN).isEmpty()) {
                commonActions.logPrint("App back button is visible → tapping it");
                driver.findElement(APPBACKBTN).click();
            } else if (!driver.findElements(By.xpath(PROFILEBTN)).isEmpty()) {
                commonActions.logPrint("✅ Profile button is visible");
                break;
            } else {
                commonActions.logPrint("⚠️ Neither back button nor profile found. Trying native back.");
                driver.navigate().back();
            }
        }

        commonActions.waitForElementToBeVisible(By.xpath(PROFILEBTN));
        commonActions.click(By.xpath(PROFILEBTN));

        commonActions.logPrint("Step:: Click on the Logout button");
        commonActions.waitForElementToBeVisible(By.xpath(LOGOUTBTN));
        commonActions.click(By.xpath(LOGOUTBTN));

        commonActions.logPrint("✅ Logout completed");
    }

    public void createOneDailyTourPlan() {

        commonActions.pause(10);

        commonActions.logPrint("step:: Click on the Daily tour plan button");

        commonActions.waitForElementToBeVisible(By.xpath(DAILYTOURPLANBTN));
        //commonActions.waitForElement(By.xpath(DAILYTOURPLANBTN));
        commonActions.click(By.xpath(DAILYTOURPLANBTN));

        commonActions.logPrint("step:: Click on the plush button");
        commonActions.waitForElement(By.xpath(PLUSHICON));
        commonActions.click(By.xpath(PLUSHICON));

        commonActions.logPrint("step:: Click on the Rout dropdown");
        commonActions.waitForElement(By.xpath(ROUTDRP));
        commonActions.click(By.xpath(ROUTDRP));

        commonActions.logPrint("step:: Click on the first rout dropdown");
        commonActions.waitForElement(By.xpath(FIRSTROUT));
        commonActions.click(By.xpath(FIRSTROUT));

        commonActions.logPrint("step:: Click on the close button");
        commonActions.waitForElement(By.xpath(CLOSEBTN));
        commonActions.click(By.xpath(CLOSEBTN));

        commonActions.logPrint("step:: Click on the Sub-rout button");
        commonActions.waitForElement(By.xpath(SUBROUTEDRP));
        commonActions.click(By.xpath(SUBROUTEDRP));

        commonActions.logPrint("step:: Select the first sub-rout");
        commonActions.waitForElement(By.xpath(FIRSTSUBROUT));
        commonActions.click(By.xpath(FIRSTSUBROUT));

        commonActions.logPrint("step:: Click on the close button");
        commonActions.waitForElement(By.xpath(CLOSEBTNSUBROUT));
        commonActions.click(By.xpath(CLOSEBTNSUBROUT));

        commonActions.logPrint("step:: Click on the Next button");
        commonActions.waitForElement(By.xpath(NEXTBTNDTP));
        commonActions.click(By.xpath(NEXTBTNDTP));
    }

}