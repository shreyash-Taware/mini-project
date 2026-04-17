package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import Utlis.TestUtils;
import java.time.Duration;

public class LocationPage {
    WebDriver driver;
    WebDriverWait wait;

    public LocationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void addLocation(String name, String country) {
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[normalize-space()='Add']"))).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//label[text()='Name']/ancestor::div[contains(@class,'oxd-input-group')]//input")
        )).sendKeys(name);

        driver.findElement(By.className("oxd-select-text-input")).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='" + country + "']"))).click();

        driver.findElement(By.xpath("//button[@type='submit']")).click();
        TestUtils.waitForToastToDisappear(driver);

        wait.until(ExpectedConditions.visibilityOfElementLocated(
            By.xpath("//div[@role='row']//div[text()='" + name + "']")
        ));
    }

    public void deleteLocation(String name) {
        TestUtils.deleteItem(driver, name);
    }
}
