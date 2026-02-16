package testbase;

import constants.Browser;
import constants.Waits;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import utils.PropertyReaderUtil;

import java.time.Duration;

public class WebTestBase {

    public static WebDriver driver;

    public void initialization(){
        String browser = PropertyReaderUtil.getValues("browserName");
        if(browser.equalsIgnoreCase(Browser.CHROME.toString())) {
            driver = new ChromeDriver();
        }
        else if (browser.equalsIgnoreCase(Browser.EDGE.toString())) {
            driver = new EdgeDriver();
        }
        else if (browser.equalsIgnoreCase(Browser.FIREFOX.toString())) {
            driver = new FirefoxDriver();
        }
        driver.get(PropertyReaderUtil.getValues("url"));
        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(Waits.PAGE_LOAD_TIMEOUT.getCode()));
    }
}
