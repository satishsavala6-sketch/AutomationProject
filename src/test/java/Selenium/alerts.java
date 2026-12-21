package Selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

public class alerts {
    public static void main(String[] args) throws Exception {
        String filePath = System.getProperty("user.dir");
        WebDriverManager.chromedriver().setup();
        ChromeDriver driver = new ChromeDriver();
        driver.get(filePath+"\\src\\test\\java\\Selenium\\test.html");
        driver.manage().window().maximize();
        driver.findElement(By.name("alert")).click();
        Thread.sleep(3000);
        driver.switchTo().alert().accept(); //clicks OK Button
        driver.findElement(By.name("confirm")).click();
        Thread.sleep(3000);
        driver.switchTo().alert().dismiss(); //clicks Cancel Button
        driver.findElement(By.name("prompt")).click();
        driver.switchTo().alert().sendKeys("0123456789");
//        driver.switchTo().alert().accept();
        driver.switchTo().alert().dismiss();
        String text = driver.switchTo().alert().getText();
        System.out.println(text);
    }
}
