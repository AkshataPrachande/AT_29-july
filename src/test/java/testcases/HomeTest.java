package testcases;

import base.BaseTest;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import utils.PropertyReaderUtil;

public class HomeTest extends BaseTest {

    @Test(description="Verify new Arrival option from shop option")
    public void verifyNewArrivalOption() throws InterruptedException {
        SoftAssert sf = new SoftAssert();
        homePage.setAcceptAllCookies();
        Thread.sleep(4000);
        homePage.navigateShopOption(PropertyReaderUtil.getValues("shopOption"));
        sf.assertTrue(categoryPage.getTextOfNewArrival(PropertyReaderUtil.getValues("shopOption")).equalsIgnoreCase(PropertyReaderUtil.getValues("shopOption")));
        sf.assertAll();
    }
}
