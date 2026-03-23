package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class JobSearchPage {

    WebDriver driver;

    By searchBox = By.xpath("//input[contains(@class,'suggestor-input')]");
    By locationBox = By.xpath("//input[contains(@placeholder,'location')]");
    By searchBtn = By.xpath("//button[contains(text(),'Search')]");

    public JobSearchPage(WebDriver driver) {
        this.driver = driver;
    }

    public void searchJob(String skills, String location) {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

        // Wait for page load properly
        wait.until(ExpectedConditions.presenceOfElementLocated(By.tagName("body")));

        // SKILL INPUT (fresh locate every time)
        By skillBox = By.xpath("(//input[contains(@class,'suggestor-input')])[1]");
        WebElement skillInput = wait.until(ExpectedConditions.elementToBeClickable(skillBox));
        skillInput.click();
        skillInput.sendKeys(skills);

        // LOCATION INPUT
        By locationBox = By.xpath("(//input[contains(@class,'suggestor-input')])[2]");
        WebElement locationInput = wait.until(ExpectedConditions.elementToBeClickable(locationBox));
        locationInput.click();
        locationInput.sendKeys(location);
        locationInput.sendKeys(Keys.ENTER);

        // SEARCH BUTTON
        By searchBtn = By.xpath("//button[contains(text(),'Search')]");
        WebElement searchButton = wait.until(ExpectedConditions.elementToBeClickable(searchBtn));
        searchButton.click();
    }
}