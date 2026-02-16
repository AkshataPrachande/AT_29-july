package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class DropDownUtils {

    public static Select select;

    public static void selectBy(WebElement element, int index) {
        select = new Select(element);
        select.selectByIndex(index);
    }

    public static void selectBy(WebElement element, String option) {
        select = new Select(element);
        select.selectByValue(option);
    }

    public static void selectByVisibleText(WebElement element, String text) {
        select = new Select(element);
        select.selectByVisibleText(text);
    }
}