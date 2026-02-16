package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class ActionsUtil {

    public static Actions actions;

    public static void mouseHover(WebElement element, WebDriver driver){
        actions = new Actions(driver);
        actions.moveToElement(element).perform();
    }
    public static void dragAndDrop(WebElement srcElement,WebElement descElement,WebDriver driver){
        actions = new Actions(driver);
        actions.dragAndDrop(srcElement,descElement).perform();
    }

}
