package Selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class chromeOptions {
    public static void main(String[] args) {

        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");
//        options.addArguments("--start-maximized");
//        options.addArguments("--headless=new");
//        options.addArguments("--window-size=1920,1080");
        options.addArguments("--disable-popup-blocking");
//        options.addExtensions("path to crx file"); //crx file should be downloaded first
        WebDriverManager.chromedriver().setup();
        ChromeDriver driver = new ChromeDriver(options);
        driver.get("https://practicesoftwaretesting.com/");
        System.out.println(driver.getTitle());
    }
}
