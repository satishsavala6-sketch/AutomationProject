package Selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;

import java.io.File;

public class takeAScreenshot {
    public static void main(String[] args) throws Exception{
        WebDriverManager.chromedriver().setup();
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://theqaguy007s-api.onrender.com/");
        driver.manage().window().maximize();
        TakesScreenshot ts = driver;
        File src = ts.getScreenshotAs(OutputType.FILE);
        System.out.println(src);
        File destination = new File("./sreenshot.jpg"); //project root folder
        FileUtils.copyFile(src,destination);
        File src1 = driver.findElement(By.id("token")).getScreenshotAs(OutputType.FILE);
        FileUtils.copyFile(src1,destination);


    }
}
