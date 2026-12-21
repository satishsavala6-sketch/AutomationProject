package Selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class uploadFile {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://practice.expandtesting.com/upload");
        driver.findElement(By.xpath("//input[@type='file']"))
                .sendKeys(System.getProperty("user.dir")+"\\Documents\\assignments.txt");

    }
}
