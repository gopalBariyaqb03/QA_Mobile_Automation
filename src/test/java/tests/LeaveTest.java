package tests;
import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LeavePage;
import pages.LoginPage;

public class LeaveTest extends BaseTest {

    @Test
    public void testLoginPageDisplay() {
        LoginPage loginPage = new LoginPage();
        loginPage.loginToApp();
        LeavePage leavePage = new LeavePage();

        leavePage.addHalfDayLeave();
//        leavePage.addFullDayLeave();
//        leavePage.addMultipleDayLeave();
        leavePage.clickFirstDeleteButton();
    }

}
