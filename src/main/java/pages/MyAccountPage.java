package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MyAccountPage {

    public WebDriver driver;
    @FindBy(xpath = "//h2[text()='My Profile']")
    WebElement myProfileElement;

    public MyAccountPage(WebDriver driver){

        this.driver=driver;
        PageFactory.initElements(driver,this);
    }
    public String getTextOfMyProfile() {
    return myProfileElement.getText();
    }
}
