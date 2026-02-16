package testcases;

import base.BaseTest;
import base.DataProviderUtils;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import pages.MyAccountPage;
import utils.PropertyReaderUtil;

public class LoginTest extends BaseTest {

@Test(dataProvider = "loginData",dataProviderClass = DataProviderUtils.class)
    public void verifyLoginWithValidCredential(String username,String password) throws InterruptedException {
    SoftAssert sf = new SoftAssert();
    homePage.setAcceptAllCookies();
    homePage.clickOnUserLogo();
    loginPage.setLogin(username,password);
    Thread.sleep(3000);
    homePage.clickOnUserLogo();
    sf.assertEquals(myaccountpage.getTextOfMyProfile(),"MY PROFILE");
    sf.assertAll();
    }
}
