package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class WebElementsUtil {

    public static boolean elementDisplay(WebElement element){
        return element.isDisplayed();
    }
    public static boolean elementEnabled(WebElement element){
        return element.isEnabled();
    }
    public static void iterateElements(List<WebElement> elements, String option, WebDriver driver){
        for (WebElement e : elements){
            if (e.getText().equalsIgnoreCase(option)){
                WaitsUtil.waitUntilElementToBeClickable(e,driver);
                break;
            }
        }
    }
}
