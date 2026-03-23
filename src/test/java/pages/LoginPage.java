package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class LoginPage {

    WebDriver driver;

    By loginBtn = By.id("login_Layer");
    By username = By.xpath("//input[@placeholder=\"Enter your active Email ID / Username\"]");
    By password = By.xpath("//input[@placeholder=\"Enter your password\"]");
    By submit = By.xpath("//button[@type=\"submit\"]");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void login(String user, String pass) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Click login button
        wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();

        // ⏳ TEMP WAIT (for popup to fully load)
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        // Now interact with fields
        wait.until(ExpectedConditions.visibilityOfElementLocated(username)).sendKeys(user);
        driver.findElement(password).sendKeys(pass);
        driver.findElement(submit).click();
    }
}