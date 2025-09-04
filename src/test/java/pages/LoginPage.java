package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import utils.ConfigReader;
import utils.DriverManager;

import java.time.Duration;

public class LoginPage extends BasePage {

    String mrEmail = ConfigReader.getMrEmail();
    String mrPassword = ConfigReader.getMrPassword();
    String ASMEmail = ConfigReader.getAsmEmail();
    String ASMPassword = ConfigReader.getAsmPassword();
    String companyCode = ConfigReader.getCompanyCode();

    //Location setup xpath
    public String WHILEUSINGTHEAPP = "//android.widget.Button[@resource-id=\"com.android.permissioncontroller:id/permission_allow_foreground_only_button\"]";
    public String ALLOWBTN = "//android.widget.Button[@resource-id=\"com.android.permissioncontroller:id/permission_allow_button\"]";
    public String ALLOWALLBTN = "//android.widget.Button[@resource-id=\"com.android.permissioncontroller:id/permission_allow_all_button\"]";
    public String WHILEUSINGAPP = "//android.widget.Button[@resource-id=\"com.android.permissioncontroller:id/permission_allow_foreground_only_button\"]";
    public String ALLOWALLTHETIMERADIO = "//android.widget.RadioButton[@resource-id=\"com.android.permissioncontroller:id/allow_always_radio_button\"]";
    public String BACKBTNLOCATION = "//android.widget.ImageButton[@content-desc=\"Navigate up\"]";
    public String SUBMITBTNDTP = "//android.widget.TextView[@text=\"Submit\"]";
    public String REVIEWBTN = "//android.view.ViewGroup[@content-desc=\"Review\"]";
    public String MASTERSYNCBTN = "//android.view.ViewGroup[@content-desc=\"Master Sync\"]";

    //Login Page
    public String COMPANYCODEINP = "//android.widget.EditText[@text=\"Company Code\"]";
    public String SUBMITBTN = "//android.widget.TextView[@text=\"Submit\"]";
    public String NEXTBTN = "//android.widget.TextView[@text=\"Next\"]";
    public String GETSTARTEDBTN = "//android.widget.TextView[@text=\"Get Started\"]";
    public String EMAILINP = "//android.widget.EditText[@text=\"E-mail\"]";
    public String PASSWORDINP = "//android.widget.EditText[@text=\"Password\"]";
    public String SIGNUPBTN = "//android.widget.TextView[@text=\"Sign In\"]";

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
    public String SELECTFIRSTDCTR = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[1]";
    public String SELECTSECONDDCTR = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[2]";
    public String SELECTTHIRDDCTR = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[3]";
    public String SLECTFIRSTCHEMIST = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[1]";
    public String SELECTSECONDCHEMIST = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[2]";
    public String SLECTFIRSTSTOCKIEST = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[1]";
    public String SLECTSECONDSTOCKIEST = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[2]";
    public String SELECTFIRSTHOS = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[1]";
    public String SELECTSECONDHOS = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[2]";

    //Master xpaths
    public String MASTERBTN = "//android.view.ViewGroup[@content-desc=\"Master\"]";
    public String PLUSHUBTNMSTR= "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup[4]";
    public String DOCTORNAMEINP = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[1]/android.widget.EditText";
    public String CATEGORYDRP = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[2]/android.widget.TextView";
    public String CATEGORYFIRSTOPTION = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[1]";
    public String SPECIALITYDRP = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[3]/android.widget.TextView";
    public String SPECIALITYFIRSTOPT = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[1]";
    public String QUALIFICATIONDRP = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[4]/android.widget.TextView";
    public String QAULIFICATIONFIRSTOPT = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[1]";
    public String CLOSEBTNMST = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.widget.ImageView";
    public String MOBILENOINP = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[3]/android.widget.EditText";

    //Chemist page xpath
    public String CHEMISTPAGE = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[2]/com.horcrux.svg.SvgView/com.horcrux.svg.GroupView";
    public String CHEMISTNAMEINP = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[1]/android.widget.EditText";
    public String CHEMISTCATDRP = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[2]/android.widget.TextView";
    public String CHEMISTCATFIRSTOP = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[1]";
    public String CHEMISTTYPEDRP = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[3]/android.widget.TextView";
    public String CHEMISTTYPEFIRST = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[1]";
    public String CHEMISTMOBILEINP = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[7]/android.widget.EditText";

    //Stockiest page
    public String STOCKIESTPAGE = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[2]/android.view.ViewGroup[3]/com.horcrux.svg.SvgView";
    public String = "";
    public String = "";
    public String = "";
    public String = "";
    public String = "";
    public String = "";
    public String = "";
    public String = "";

    //Search page xpath in master
    public String SEARCHFIELD = "//android.widget.EditText[@text=\"Search\"]";



    public void locationSetup(){

        commonActions.logPrint("step:: Click on the next button");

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

    public boolean isElementPresent(By locator, int waitTimeInSeconds) {
        try {
            WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(waitTimeInSeconds));
            wait.until(ExpectedConditions.presenceOfElementLocated(locator));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    public void loginToApp() {

        commonActions.logPrint("step:: Starting login flow...");

        // 1️⃣ Check if already logged in
        if (isElementPresent(By.xpath(MASTERSYNCBTN), 3)) {
            commonActions.logPrint("step:: Already logged in, skipping login flow");
            return;
        }

        // 2️⃣ Check if app starts directly with NEXT button (logout case)
        if (isElementPresent(By.xpath(NEXTBTN), 3)) {
            commonActions.logPrint("step:: App started with Next button, skipping permissions");
        }
        // 3️⃣ Otherwise, handle permission dialogs (fresh install case)
        else if (isElementPresent(By.xpath(WHILEUSINGTHEAPP), 3)) {
            clickIfPresent(By.xpath(WHILEUSINGTHEAPP), 4, "Click on 'While using the app' button");
            clickIfPresent(By.xpath(ALLOWBTN), 2, "Click on 'Allow' button");
            clickIfPresent(By.xpath(ALLOWALLBTN), 2, "Click on 'Allow All' button");
            clickIfPresent(By.xpath(WHILEUSINGAPP), 2, "Click on 'While using app' button");
            clickIfPresent(By.xpath(ALLOWALLTHETIMERADIO), 2, "Select 'Allow all the time' radio option");
            clickIfPresent(By.xpath(BACKBTNLOCATION), 2, "Click on back button from Location settings");
        }

        // 4️⃣ Handle Next → Get Started screens
        clickIfPresent(By.xpath(NEXTBTN), 5, "Click on the next button");
        clickIfPresent(By.xpath(NEXTBTN), 5, "Click on the next button");
        clickIfPresent(By.xpath(NEXTBTN), 5, "Click on the next button");
        clickIfPresent(By.xpath(GETSTARTEDBTN), 5, "Click on the Get Started button");

        // 5️⃣ Handle Login form (only if visible)
        if (isElementPresent(By.xpath(COMPANYCODEINP), 5)) {
            commonActions.logPrint("step:: Enter the company code");
            commonActions.type(By.xpath(COMPANYCODEINP), companyCode);

            commonActions.logPrint("step:: Click on the Submit button");
            commonActions.waitForElement(By.xpath(SUBMITBTN));
            commonActions.click(By.xpath(SUBMITBTN));
        }

        if (isElementPresent(By.xpath(EMAILINP), 5)) {
            commonActions.logPrint("step:: Enter the email");
            commonActions.type(By.xpath(EMAILINP), ASMEmail);

            commonActions.logPrint("step:: Enter the password");
            commonActions.type(By.xpath(PASSWORDINP), ASMPassword);

            commonActions.logPrint("step:: Click on the Sign In button");
            commonActions.click(By.xpath(SIGNUPBTN));

            // After sign in → wait for Get Started again (sometimes appears)
            clickIfPresent(By.xpath(GETSTARTEDBTN), 60, "Click on the Get Started button after Sign In");
        }

        commonActions.logPrint("step:: Login flow completed ✅");
    }


    public void createOneDailyTourPlan(){

        commonActions.pause(10);

        commonActions.logPrint("step:: Click on the Daily tour plan button");
        commonActions.waitForElementToBeVisible(By.xpath(DAILYTOURPLANBTN));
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

//        commonActions.logPrint("step:: Click on the close button");
//        commonActions.waitForElement(By.xpath(CLOSEBTN));
//        commonActions.click(By.xpath(CLOSEBTN));

        commonActions.logPrint("step:: Click on the Sub-rout button");
        commonActions.waitForElement(By.xpath(SUBROUTEDRP));
        commonActions.click(By.xpath(SUBROUTEDRP));

        commonActions.logPrint("step:: Select the first sub-rout");
        commonActions.waitForElement(By.xpath(FIRSTSUBROUT));
        commonActions.click(By.xpath(FIRSTSUBROUT));

//        commonActions.logPrint("step:: Click on the close button");
//        commonActions.waitForElement(By.xpath(CLOSEBTNSUBROUT));
//        commonActions.click(By.xpath(CLOSEBTNSUBROUT));

        commonActions.logPrint("step:: Click on the Next button");
        commonActions.waitForElement(By.xpath(NEXTBTNDTP));
        commonActions.click(By.xpath(NEXTBTNDTP));

        commonActions.logPrint("Step:: Select the doctor from the list");
        commonActions.waitForElement(By.xpath(SELECTFIRSTDCTR));
        commonActions.click(By.xpath(SELECTFIRSTDCTR));

        commonActions.logPrint("Step:: Click on the submit button on time confirm time");
        commonActions.waitForElement(By.xpath(SUBMITBTNDTP));
        commonActions.click(By.xpath(SUBMITBTNDTP));

        commonActions.logPrint("Step:: Select the second doctor");
        commonActions.waitForElement(By.xpath(SELECTSECONDDCTR));
        commonActions.click(By.xpath(SELECTSECONDDCTR));

        commonActions.logPrint("Step:: Click on the submit button on time confirm time");
        commonActions.waitForElement(By.xpath(SUBMITBTNDTP));
        commonActions.click(By.xpath(SUBMITBTNDTP));

        commonActions.logPrint("Click on the Next button");
        commonActions.waitForElement(By.xpath(NEXTBTNDTP));
        commonActions.click(By.xpath(NEXTBTNDTP));

        commonActions.logPrint("Step:: Select the Chemist from the list");
        commonActions.waitForElement(By.xpath(SLECTFIRSTCHEMIST));
        commonActions.click(By.xpath(SLECTFIRSTCHEMIST));

        commonActions.logPrint("Step:: Click on the submit button on time confirm time");
        commonActions.waitForElement(By.xpath(SUBMITBTNDTP));
        commonActions.click(By.xpath(SUBMITBTNDTP));

        commonActions.logPrint("Step:: Select the second Chemist from the list");
        commonActions.waitForElement(By.xpath(SELECTSECONDCHEMIST));
        commonActions.click(By.xpath(SELECTSECONDCHEMIST));

        commonActions.logPrint("Step:: Click on the submit button on time confirm time");
        commonActions.waitForElement(By.xpath(SUBMITBTNDTP));
        commonActions.click(By.xpath(SUBMITBTNDTP));

        commonActions.logPrint("Click on the Next button");
        commonActions.waitForElement(By.xpath(NEXTBTNDTP));
        commonActions.click(By.xpath(NEXTBTNDTP));

        commonActions.logPrint("Step:: Select the Stockiest from the list");
        commonActions.waitForElement(By.xpath(SLECTFIRSTSTOCKIEST));
        commonActions.click(By.xpath(SLECTFIRSTSTOCKIEST));

        commonActions.logPrint("Step:: Click on the submit button on time confirm time");
        commonActions.waitForElement(By.xpath(SUBMITBTNDTP));
        commonActions.click(By.xpath(SUBMITBTNDTP));

        commonActions.logPrint("Step:: Select the second Stockiest from the list");
        commonActions.waitForElement(By.xpath(SLECTSECONDSTOCKIEST));
        commonActions.click(By.xpath(SLECTSECONDSTOCKIEST));

        commonActions.logPrint("Step:: Click on the submit button on time confirm time");
        commonActions.waitForElement(By.xpath(SUBMITBTNDTP));
        commonActions.click(By.xpath(SUBMITBTNDTP));

        commonActions.logPrint("Click on the Next button");
        commonActions.waitForElement(By.xpath(NEXTBTNDTP));
        commonActions.click(By.xpath(NEXTBTNDTP));

        commonActions.logPrint("Step:: Select the First hospital from the list");
        commonActions.waitForElement(By.xpath(SELECTFIRSTHOS));
        commonActions.click(By.xpath(SELECTFIRSTHOS));

        commonActions.logPrint("Step:: Click on the submit button on time confirm time");
        commonActions.waitForElement(By.xpath(SUBMITBTNDTP));
        commonActions.click(By.xpath(SUBMITBTNDTP));

        commonActions.logPrint("Step:: Select the second Hospital from the list");
        commonActions.waitForElement(By.xpath(SELECTSECONDHOS));
        commonActions.click(By.xpath(SELECTSECONDHOS));

        commonActions.logPrint("Step:: Click on the submit button on time confirm time");
        commonActions.waitForElement(By.xpath(SUBMITBTNDTP));
        commonActions.click(By.xpath(SUBMITBTNDTP));

        commonActions.logPrint("Click on the Review button");
        commonActions.waitForElement(By.xpath(REVIEWBTN));
        commonActions.click(By.xpath(REVIEWBTN));

        commonActions.logPrint("Step:: Click on the submit button After adding all the information");
        commonActions.waitForElement(By.xpath(SUBMITBTNDTP));
        commonActions.click(By.xpath(SUBMITBTNDTP));
    }

    public void verifyEntityIsCreatedAndShowingInTheList(String entityName, String name){

        commonActions.pause(2);

        commonActions.logPrint("Step:: Verify the "+entityName+" is created and showing the list");

        commonActions.logPrint("Step:: Enter the name in searchbar");
        commonActions.waitForElement(By.xpath(SEARCHFIELD));
        commonActions.type(By.xpath(SEARCHFIELD),name);

        String getNameXpath = "//android.widget.TextView[starts-with(@text,'"+name+"')]";
        commonActions.waitForElement(By.xpath(getNameXpath));
        WebElement element = driver.findElement(By.xpath(getNameXpath));

        commonActions.assertTextEquals(element, name);

        commonActions.logPrint("Search value is showing properly");

    }

    public void createDoctor(){

        commonActions.pause(10);

        commonActions.logPrint("Step:: Click on Master button");
        commonActions.waitForElement(By.xpath(MASTERBTN));
        commonActions.click(By.xpath(MASTERBTN));

        commonActions.logPrint("Step:: Click on Plus button in Master");
        commonActions.waitForElement(By.xpath(PLUSHUBTNMSTR));
        commonActions.click(By.xpath(PLUSHUBTNMSTR));

        String drName = commonActions.generateRandomName();
        commonActions.logPrint("Step:: Enter Doctor name");
        commonActions.waitForElement(By.xpath(DOCTORNAMEINP));
        String doctorName= "Dr. Auto "+drName;
        commonActions.type(By.xpath(DOCTORNAMEINP), doctorName);

        commonActions.logPrint("Step:: Select Category");
        commonActions.waitForElement(By.xpath(CATEGORYDRP));
        commonActions.click(By.xpath(CATEGORYDRP));
        commonActions.waitForElement(By.xpath(CATEGORYFIRSTOPTION));
        commonActions.click(By.xpath(CATEGORYFIRSTOPTION));

        commonActions.logPrint("Step:: Select Speciality");
        commonActions.waitForElement(By.xpath(SPECIALITYDRP));
        commonActions.click(By.xpath(SPECIALITYDRP));
        commonActions.waitForElement(By.xpath(SPECIALITYFIRSTOPT));
        commonActions.click(By.xpath(SPECIALITYFIRSTOPT));

        commonActions.logPrint("Step:: Close Speciality form");
        commonActions.waitForElement(By.xpath(CLOSEBTNMST));
        commonActions.click(By.xpath(CLOSEBTNMST));

        commonActions.logPrint("Step:: Select Qualification");
        commonActions.waitForElement(By.xpath(QUALIFICATIONDRP));
        commonActions.click(By.xpath(QUALIFICATIONDRP));
        commonActions.waitForElement(By.xpath(QAULIFICATIONFIRSTOPT));
        commonActions.click(By.xpath(QAULIFICATIONFIRSTOPT));

        commonActions.logPrint("Step:: Close Qualification form");
        commonActions.waitForElement(By.xpath(CLOSEBTNMST));
        commonActions.click(By.xpath(CLOSEBTNMST));

        commonActions.scrollToElementByText("Mobile No.");
        String mobileNum = commonActions.generateRandomPhoneNumber();
        commonActions.logPrint("Step:: Enter Mobile Number");
        commonActions.waitForElement(By.xpath(MOBILENOINP));
        commonActions.type(By.xpath(MOBILENOINP), mobileNum);

        commonActions.logPrint("Step:: Click on the submit button After adding all the information");
        commonActions.waitForElement(By.xpath(SUBMITBTNDTP));
        commonActions.click(By.xpath(SUBMITBTNDTP));

        verifyEntityIsCreatedAndShowingInTheList("Doctor", doctorName);

    }

    public void createChemist() {

        commonActions.pause(10);

        commonActions.logPrint("Step:: Click on Master button");
        commonActions.waitForElement(By.xpath(MASTERBTN));
        commonActions.click(By.xpath(MASTERBTN));

        commonActions.logPrint("Step:: Click on Chemist page button");
        commonActions.waitForElement(By.xpath(CHEMISTPAGE));
        commonActions.click(By.xpath(CHEMISTPAGE));

        commonActions.logPrint("Step:: Click on Plus button in Master for Chemist");
        commonActions.waitForElement(By.xpath(PLUSHUBTNMSTR));
        commonActions.click(By.xpath(PLUSHUBTNMSTR));

        String chName = commonActions.generateRandomName();
        String chemistName = "Chemist Auto " + chName;
        commonActions.logPrint("Step:: Enter Chemist name");
        commonActions.waitForElement(By.xpath(CHEMISTNAMEINP));
        commonActions.type(By.xpath(CHEMISTNAMEINP), chemistName);

        commonActions.logPrint("Step:: Select Chemist Category");
        commonActions.waitForElement(By.xpath(CHEMISTCATDRP));
        commonActions.click(By.xpath(CHEMISTCATDRP));
        commonActions.waitForElement(By.xpath(CHEMISTCATFIRSTOP));
        commonActions.click(By.xpath(CHEMISTCATFIRSTOP));

        commonActions.logPrint("Step:: Select Chemist Type");
        commonActions.waitForElement(By.xpath(CHEMISTTYPEDRP));
        commonActions.click(By.xpath(CHEMISTTYPEDRP));
        commonActions.waitForElement(By.xpath(CHEMISTTYPEFIRST));
        commonActions.click(By.xpath(CHEMISTTYPEFIRST));

        commonActions.scrollToElementByText("Mobile");
        String mobileNum = commonActions.generateRandomPhoneNumber();

        commonActions.logPrint("Step:: Enter Chemist Mobile Number");
        commonActions.waitForElement(By.xpath(CHEMISTMOBILEINP));
        commonActions.type(By.xpath(CHEMISTMOBILEINP), mobileNum);

        commonActions.logPrint("Step:: Click on the submit button After adding all the information");
        commonActions.waitForElement(By.xpath(SUBMITBTNDTP));
        commonActions.click(By.xpath(SUBMITBTNDTP));

        verifyEntityIsCreatedAndShowingInTheList("Chemist", chemistName);
    }




}