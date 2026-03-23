package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class JobResultPage {

    WebDriver driver;

    By firstJob = By.xpath("(//a[contains(@class,'title')])[1]");
    By saveBtn = By.xpath("//button[contains(text(),'Save')]");

    public JobResultPage(WebDriver driver) {
        this.driver = driver;
    }

    public void openFirstJob(){
        driver.findElement(firstJob).click();
    }

    public void saveJob(){
        driver.findElement(saveBtn).click();
    }
}
