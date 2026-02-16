package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.ActionsUtil;
import utils.WaitsUtil;
import utils.WebElementsUtil;

import javax.xml.xpath.XPath;
import java.util.List;

public class HomePage {

    public WebDriver driver;
    @FindBy(id="onetrust-accept-btn-handler")
    WebElement acceptAllCookies;

    @FindBy(xpath = "(//li[@class='icon-menu'])[2]")
    WebElement userLogo;

    @FindBy(xpath = "//div[text()='Shop']")
    WebElement shopElement;

    @FindBy(xpath = "//ul[@class='submenu']//child::li")
    List<WebElement> allShopElements;


    public HomePage(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }
    public void setAcceptAllCookies(){
        WaitsUtil.waitUntilElementToBeClickable(acceptAllCookies,driver);
    }
    public void clickOnUserLogo() {
        WaitsUtil.waitUntilElementToBeClickable(userLogo, driver);
    }
    public void navigateShopOption(String option){
        ActionsUtil.mouseHover(shopElement,driver);
        WebElementsUtil.iterateElements(allShopElements,option,driver);

    }

}
