package Framework.TestCases;

import Framework.Elements.homePage;
import Framework.Elements.loginPage;
import Framework.Utils.commons;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class TC01_Login_Admin {
    WebDriver driver;  //null
    commons com = new commons();

    @Parameters({"browser","env","headless"})
    @BeforeMethod
    public void preCondition(String browser, String env, String headless){
        driver = com.openDriver(browser, env, Boolean.parseBoolean(headless));
    }

    @Parameters({"username","password"})
    @Test
    public void tc01(String username, String pwd){
        homePage hp = new homePage(driver);
        hp.navigateToLogin();

        loginPage lp = new loginPage(driver);
        lp.login(username, pwd);
    }

    @AfterMethod
    public void postCondition(){
//        com.quitDriver();
    }
}
