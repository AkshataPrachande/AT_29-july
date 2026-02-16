package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import utils.WaitsUtil;

public class LoginPage {

    public WebDriver driver;

    @FindBy(xpath="//input[@data-id='inputUsername']")
    WebElement userNameTextBox;

    @FindBy(xpath="//input[@data-id='inputPassword']")
    WebElement passwordTextBox;

    @FindBy(xpath="//button[text()=' Login']")
    WebElement loginBtn;


    public LoginPage(WebDriver driver){
        this.driver=driver;
        PageFactory.initElements(driver,this);
    }
    public void setLogin(String userName, String password){
        WaitsUtil.waitUntilElementToBeVisible(userNameTextBox,driver);
        userNameTextBox.sendKeys(userName);
        WaitsUtil.waitUntilElementToBeVisible(passwordTextBox,driver);
        passwordTextBox.sendKeys(password);
        WaitsUtil.waitUntilElementToBeClickable(loginBtn,driver);
    }

}
