package Selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class cssSelector {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://practicesoftwaretesting.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
        driver.findElement(By.cssSelector("a[data-test='nav-sign-in']")).click();
        driver.findElement(By.cssSelector("#email")).
                sendKeys("nit745AM");
        driver.findElement(By.cssSelector("input[type='password']"))
                .sendKeys("0123456789");
    }
}
