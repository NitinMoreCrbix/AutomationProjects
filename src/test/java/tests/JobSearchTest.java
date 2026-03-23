package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.JobSearchPage;
import pages.LoginPage;
import pages.HomePage;
//import pages.JobSearchPage;
import pages.JobResultPage;

public class JobSearchTest extends BaseTest {

    @Test
    public void jobSearchFlow() {

        // 🔐 Step 1: Login
        LoginPage login = new LoginPage(driver);
        login.login(prop.getProperty("username"), prop.getProperty("password"));

        //  Step 2: Home Page
        HomePage home = new HomePage(driver);

        //  Verify login success
      //  Assert.assertTrue(home.isHomePageDisplayed(), "Home Page not loaded");

        //  Step 3: Job Search
        JobSearchPage search = new JobSearchPage(driver);
        search.searchJob("Software Tester", "Pune");

        //  Step 4: Job Result
        JobResultPage result = new JobResultPage(driver);
        result.openFirstJob();

        //  Step 5: Switch Window
        for (String win : driver.getWindowHandles()) {
            driver.switchTo().window(win);
        }

        result.saveJob();
    }
}