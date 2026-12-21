package Selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class iframes {
    public static void main(String[] args) {
        String filePath = System.getProperty("user.dir");
        WebDriverManager.chromedriver().setup();
        ChromeDriver driver = new ChromeDriver();
        driver.get(filePath+"\\src\\test\\java\\Selenium\\test.html");
        driver.manage().window().maximize();
        driver.findElement(By.name("text")).sendKeys("Hello World!!!!");
//        driver.switchTo().frame(0); //switch based on iframe index
//        driver.switchTo().frame("iFrame"); //switch based on Name attribute value of iframe tag
        driver.switchTo().frame(driver.findElement(By.id("iFrame"))); //Based on locator of iframe tag
        driver.findElement(By.name("IframeText")).sendKeys("Hello World!!!");
//        driver.switchTo().parentFrame();
        driver.switchTo().defaultContent();
        driver.findElement(By.name("checkbox")).click();
    }
}

