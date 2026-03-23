package base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.*;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.io.FileInputStream;
import java.util.Properties;

    public class BaseTest {

        public WebDriver driver;
        public Properties prop;

        @BeforeMethod
        public void setup() throws Exception {

            prop = new Properties();
            FileInputStream fis = new FileInputStream("src/test/resources/config.properties");
            prop.load(fis);

            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
            driver.manage().window().maximize();

            driver.get(prop.getProperty("url"));
        }

        @AfterMethod
        public void tearDown() {
            driver.quit();
        }
    }
