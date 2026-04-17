package Utlis;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class TestUtils {

    public static void waitForToastToDisappear(WebDriver driver) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("oxd-toaster_1")));
        } catch (Exception e) {
            // Ignore if toast already gone
        }
    }

    public static void deleteItem(WebDriver driver, String itemName) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        String rowXpath = "//div[@role='row' and .//div[text()='" + itemName + "']]//button[i[contains(@class, 'bi-trash')]]";
        WebElement deleteBtn = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(rowXpath)));

        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({block: 'center'});", deleteBtn);

        wait.until(ExpectedConditions.elementToBeClickable(deleteBtn)).click();

        wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[contains(@class, 'oxd-button--label-danger')]")
        )).click();

        waitForToastToDisappear(driver);

        // Verify record is gone
        wait.until(ExpectedConditions.invisibilityOfElementLocated(
            By.xpath("//div[@role='row']//div[text()='" + itemName + "']")
        ));
    }
}
