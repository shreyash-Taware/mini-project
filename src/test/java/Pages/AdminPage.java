package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class AdminPage {
    WebDriver driver;
    WebDriverWait wait;

    public AdminPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void goToJobCategories() {
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[text()='Admin']"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='Job']"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Job Categories']"))).click();
    }

    public void goToLocations() {
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='Organization']"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Locations']"))).click();
    }

    public void goToSkills() {
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//span[normalize-space()='Qualifications']"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Skills']"))).click();
    }

    public void logout() {
        wait.until(ExpectedConditions.elementToBeClickable(By.className("oxd-userdropdown-tab"))).click();
        wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[text()='Logout']"))).click();
    }
}
