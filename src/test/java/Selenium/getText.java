package Selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;

public class getText {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://practicesoftwaretesting.com/");
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));
        WebElement price = driver.findElement(By.xpath("//span[@data-test='product-price']"));
        String text = price.getText();
        System.out.println(text);
        text = text.replace("$","");
        float fl = Float.parseFloat(text);
        System.out.println("$"+(fl+1));
    }
}
