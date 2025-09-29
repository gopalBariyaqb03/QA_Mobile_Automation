package tests;
import base.BaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ExpensePage;
import pages.LeavePage;
import pages.LoginPage;
import pages.VendorPage;
import utils.ConfigReader;

import java.io.IOException;

public class VendorTest extends BaseTest {
    private static final Logger log = LoggerFactory.getLogger(ExpenseTest.class);
    String mrEmail = ConfigReader.getMrEmail();
    String mrPassword = ConfigReader.getMrPassword();
    String companyCode = ConfigReader.getCompanyCode();
    String asmEmail = ConfigReader.getAsmEmail();
    String asmPassword = ConfigReader.getAsmPassword();

    @Test
    public void testVendorPage(){

        LoginPage loginPage = new LoginPage();
        loginPage.loginToApp(mrEmail, mrPassword);
        VendorPage vendorPage = new VendorPage();

        vendorPage.addVendor();

    }
}
