package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test
    public void testLoginPageDisplay() {
        LoginPage loginPage = new LoginPage();
        loginPage.loginToApp();
        //loginPage.createOneDailyTourPlan();
        //loginPage.createDoctor();
        loginPage.createChemist();
    }

    @Test
    public void testValidLogin() {
    }
}