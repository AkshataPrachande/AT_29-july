package base;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import pages.*;
import testbase.WebTestBase;

public class BaseTest extends WebTestBase {

    public static HomePage homePage;
    public static LoginPage loginPage;
    public static MyAccountPage myaccountpage;
    public static SelfRegisterPage selfRegisterPage;
    public static ProductCategoryPage categoryPage;

    @BeforeMethod
    public void setup(){
        initialization();
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);
        myaccountpage = new MyAccountPage(driver);
        selfRegisterPage = new SelfRegisterPage(driver);
        categoryPage = new ProductCategoryPage(driver);
    }
    @AfterMethod
    public void teardown(){
        driver.close();
    }

}
