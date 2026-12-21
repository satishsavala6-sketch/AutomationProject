package Selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;

public class sample {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
//        WebDriverManager.firefoxdriver().setup();
        ChromeDriver driver = new ChromeDriver();
//        FirefoxDriver driver2 = new FirefoxDriver();
        driver.get("https://practicesoftwaretesting.com/");
        driver.manage().window().maximize();
        driver.navigate().to("https://google.com/");
        driver.navigate().back();
        driver.navigate().forward();
        driver.navigate().refresh();
        String title = driver.getTitle();
        String url = driver.getCurrentUrl();
        System.out.println(title);
        System.out.println(url);
        driver.quit();
    }
}
