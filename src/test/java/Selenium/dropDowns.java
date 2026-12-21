package Selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class dropDowns {
    public static void main(String[] args) {
        WebDriverManager.chromedriver().setup();
        ChromeDriver driver = new ChromeDriver();
        driver.get("https://practicesoftwaretesting.com/");
        driver.manage().window().maximize();
        WebElement dropdown = driver.findElement(By.xpath("//select[@data-test='sort']"));
        Select options = new Select(dropdown);
        options.selectByIndex(1);
        options.selectByValue("name,desc");
        options.selectByVisibleText("Price (Low - High)");
        List<WebElement> optionsList = options.getOptions();
        System.out.println(optionsList.size());
        System.out.println(options.isMultiple());
    }
}
