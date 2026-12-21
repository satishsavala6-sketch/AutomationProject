package Framework.Utils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;

public class commons {
    public WebDriver driver; //null & instance variable

    public WebDriver openDriver(String browser, String env, boolean headless){

        if (browser.equalsIgnoreCase("chrome")){
            ChromeOptions options = new ChromeOptions();
            if(headless==true){
                options.addArguments("--headless=true");
            }
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver(options);
        }
        else{
            FirefoxOptions options = new FirefoxOptions();
            if(headless==true){
                options.addArguments("--headless");
            }
            WebDriverManager.firefoxdriver().setup();
            driver = new FirefoxDriver(options);
        }

        switch (env.toLowerCase()){
            case "qa":
                driver.get("https://practicesoftwaretesting.com");
                break;

            case "dev":
                driver.get("");
                break;

            case "uat":
                driver.get("");
                break;

            default:
                System.out.println("Check the environment");
        }
        driver.manage().window().maximize();
        System.out.println("Opened the App in :"+env+" environment");
        return driver;
    }

    public void implicitWait(){
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
    }

    public void implicitWait(long seconds){
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(seconds));
    }

    public void quitDriver(){
        driver.quit();
    }
}
