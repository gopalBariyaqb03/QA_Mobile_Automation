package pages;

import org.openqa.selenium.WebElement;
import utils.ConfigReader;
import org.openqa.selenium.By;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import java.util.Random;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class VendorPage extends BasePage {

    private static final Logger log = LoggerFactory.getLogger(ExpensePage.class);
    String mrEmail = ConfigReader.getMrEmail();
    String mrPassword = ConfigReader.getMrPassword();
    String companyCode = ConfigReader.getCompanyCode();
    String mrName = ConfigReader.getMrName();
    String asmName = ConfigReader.getAsmName();
    String rsmName = ConfigReader.getRsmName();
    SimpleDateFormat sdf = new SimpleDateFormat("dd MMMM yyyy", Locale.ENGLISH);
    String today = sdf.format(new Date());

    public String OTHERMENU = "//android.view.ViewGroup[@content-desc=\"Other\"]/android.widget.ImageView";
    public String VENDORMENU = "//android.view.ViewGroup[@content-desc=\"Vendor\"]/android.widget.ImageView";
    public String ADDOPTION = "//android.widget.FrameLayout[@resource-id=\"android:id/content\"]/android.widget.FrameLayout/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup/android.view.ViewGroup[1]/android.view.ViewGroup[4]/android.widget.ImageView";
    public String VENDORNAME = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[1]/android.widget.EditText";
    public String VENDORSERVICETYPE = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[2]";
    public String VENDORSERVICETYPEVAL = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[%d]";
    public String PHONENUMBER = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[3]/android.widget.EditText";
    public String PHONENUMBER2 = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[4]/android.widget.EditText";
    public String RATINGS = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[5]/android.widget.EditText";
    public String REMARKS = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[6]/android.widget.EditText";
    public String AL1 = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[7]/android.widget.EditText";
    public String AREA = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[8]/android.widget.EditText";
    public String CITY = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[9]/android.widget.TextView";
    public String CITYVAL = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[%d]";
    public String PINCODE = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[10]/android.widget.TextView";
    public String PINCODEVAL = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[%d]";
    public String PINCODEVAL1 = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[1]";
    public String SUBMITBUTTON = "//android.view.ViewGroup[@content-desc=\"Submit\"]";
    public String VENDORSUCCESSASSERT = "//android.widget.TextView[@text=\"Vendor added successfully...\"]";
    public String VENDORFAILASSERT = "//android.widget.TextView[@text=\"Company Vendor Service Name is already exists\"]";
    public String TOUCHSIDE = "//android.widget.TextView[@text=\"Rating *\"]";
    public String SCROLLTO = "//android.widget.TextView[@text=\"QA 0807 VENDOR \"]";
    public String SCROLLTO2 = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[1]";
    public String SCROLLTO3 = "//android.widget.ScrollView/android.view.ViewGroup/android.view.ViewGroup[1]";

    LeavePage leavePage = new LeavePage();

    LoginPage loginPage = new LoginPage();

    private static int stepCounter = 1;

    private void click(String xpath, String message) {
        commonActions.waitForElementToBeVisible(By.xpath(xpath));
        commonActions.waitForElementToBeClickable(By.xpath(xpath));
        commonActions.click(By.xpath(xpath));
        commonActions.logPrint("[Step " + stepCounter++ + " -->] " + message);
//        WebElement pinval = driver.findElement(By.xpath(xpath));
//        commonActions.logPrint("Selected "+ pinval.getText());
    }

    private void type(String xpath, String text) {
        commonActions.clearField(xpath, " Field Cleared");
        commonActions.waitForElementToBeVisible(By.xpath(xpath));
        commonActions.type(By.xpath(xpath), text);
        commonActions.logPrint("[Step " + stepCounter++ + " -->] ");

    }

    public void selectRandomFromDropdown(String xpathPattern) {
        Random random = new Random();
        int i = random.nextInt(5) + 1; // random index between 1–5

        // Replace %d placeholder with i
        String randomXpath = String.format(xpathPattern, i);

        commonActions.waitForElementToBeVisible(By.xpath(randomXpath));
        commonActions.click(By.xpath(randomXpath));

        System.out.println("✅ Selected the option at index: " + i);
        System.out.println("✅ Selected option xpath: " + randomXpath);
    }

    public String randomRatings(){
        Random random  = new Random();
        String i = String.valueOf(random.nextInt(5) + 1);
        return i;

    }

    public static String generatePhoneNumber() {
        Random random = new Random();

        StringBuilder phone = new StringBuilder();
        phone.append(random.nextInt(9) + 1);
        for (int i = 0; i < 9; i++) {
            phone.append(random.nextInt(10));
        }
        return phone.toString();
    }

    public void redirectToVendorPage(){
        commonActions.scrollToElement(By.xpath(OTHERMENU));
        click(VENDORMENU, "Clicking the Vendor Menu");


    }

    public void addVendor(){
        redirectToVendorPage();
        click(ADDOPTION, "Clicking the Add Option");
        click(VENDORNAME, "Clicking the Vendor Name Option");
        type(VENDORNAME, "Agrawal Vendor");
        click(VENDORSERVICETYPE, "Clicking the Vendor Service Type");
        selectRandomFromDropdown(VENDORSERVICETYPEVAL);
        click(PHONENUMBER, "Randomly generated phone number : " + generatePhoneNumber());
        type(PHONENUMBER,generatePhoneNumber());
        click(PHONENUMBER2, "Randomly generated phone number 2 : " + generatePhoneNumber());
        type(PHONENUMBER2 ,generatePhoneNumber());
        type(RATINGS, randomRatings());
        type(REMARKS, "Remarks");
        type(AL1, " Address Line 1");
        type(AREA, " Ahmedabad");
        click(TOUCHSIDE, "Tapping on the side");
        click(CITY, "Clicking on City");
        selectRandomFromDropdown(CITYVAL);
        try {
            click(PINCODE, "Clicking on Pincode");
        }
        catch (Exception e){
            click(PINCODEVAL1, "Clicking first pincode");

        }
        selectRandomFromDropdown(PINCODEVAL);
        click(SUBMITBUTTON, "Clicking on the Submit button");
        try{

        commonActions.assertToaster(VENDORSUCCESSASSERT);}

        catch (Exception e){
            commonActions.assertToaster(VENDORFAILASSERT);
        }

    }

}
