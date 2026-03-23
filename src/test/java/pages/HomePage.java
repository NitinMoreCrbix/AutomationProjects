package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class HomePage {

    WebDriver driver;

    // 🔹 Locators
    By searchBox = By.xpath("//input[@placeholder='Enter skills / designations / companies']");
    By profileIcon = By.xpath("//div[contains(@class,'nI-gNb-drawer__bars')]");
    By logoutBtn = By.xpath("//a[text()='Logout']");

    // 🔹 Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
        System.out.println("Checking Home Page...");
    }

    // 🔹 Verify Home Page Loaded
    public boolean isHomePageDisplayed() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

            wait.until(ExpectedConditions.visibilityOfElementLocated(searchBox));

            return true;

        } catch (Exception e) {
            System.out.println("Home page not detected");
            return false;
        }
    }

    // 🔹 Navigate to Job Search
    public void goToJobSearch() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(searchBox)).click();
    }

    // 🔹 Logout
    public void logout() {
        driver.findElement(profileIcon).click();
        driver.findElement(logoutBtn).click();
    }
}