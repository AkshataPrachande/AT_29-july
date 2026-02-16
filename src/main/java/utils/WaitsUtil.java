package utils;

import constants.Waits;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class WaitsUtil {

    public static WebDriverWait wait;

    public static void waitUntilElementToBeClickable(WebElement element, WebDriver driver) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(Waits.EXPLICIT_WAIT.getCode()));
        wait.until(ExpectedConditions.elementToBeClickable(element)).click();
    }

    public static void waitUntilElementToBeVisible(WebElement element, WebDriver driver) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(Waits.EXPLICIT_WAIT.getCode()));
        wait.until(ExpectedConditions.visibilityOf(element));
    }
    public static void waitUntilElementToBeSelected(WebElement element, WebDriver driver) {
        wait = new WebDriverWait(driver, Duration.ofSeconds(Waits.EXPLICIT_WAIT.getCode()));
        wait.until(ExpectedConditions.elementToBeSelected(element));

}
}