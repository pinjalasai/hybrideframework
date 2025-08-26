package testBase;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testcontainers.shaded.org.apache.commons.lang3.RandomStringUtils;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

public class BaseClass {
    public WebDriver driver;
    public Logger logger;
    public Properties p;

    @BeforeClass
    @Parameters({"os","browser"})
    public void setup(String os,String br) throws InterruptedException, IOException {

        //Loading config.properties file
        FileReader file = new FileReader("./src//test//resources//config.properties");
        p=new Properties();
        p.load(file);

        logger = LogManager.getLogger(this.getClass());
        switch(br.toLowerCase()){
            case "chrome": driver =new ChromeDriver(); break;
            case "edge": driver=new EdgeDriver(); break;
            case "firefox": driver = new FirefoxDriver(); break;
            default:
                System.out.println("Invalid Browser "); return;
        }
        driver.manage().deleteAllCookies();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(p.getProperty("appURL")); //Reading URL From Properties File
        // Thread.sleep(5000);

    }
    @AfterClass
    public void tearDown() throws InterruptedException {
        //Thread.sleep(3000);
        driver.quit();
    }

    public String randomeString(){
        String generatedString = RandomStringUtils.randomAlphabetic(5);
        return generatedString;
    }

    public String randomNumaric(){
        String generatedNumaric = RandomStringUtils.randomNumeric(10);
        return generatedNumaric;
    }
    public String randomAlphaNumaric(){
        String generatedAlphaNumaric= RandomStringUtils.randomAlphanumeric(8);
        return generatedAlphaNumaric;
    }
}


