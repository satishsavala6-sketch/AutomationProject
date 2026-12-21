package Selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.ArrayList;
import java.util.Set;

public class windowHandling {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://www.facebook.com/");
        String window = driver.getWindowHandle();
        System.out.println(window);
        driver.findElement(By.linkText("Meta Quest")).click();
        System.out.println(driver.getTitle());
        Set<String> windows = driver.getWindowHandles();
        ArrayList<String> al = new ArrayList<>(windows);
        driver.switchTo().window(al.get(1));
        System.out.println(driver.getTitle());
        driver.switchTo().window(al.get(0));
        System.out.println(driver.getTitle());
//        driver.close();
        driver.quit();
    }
}
