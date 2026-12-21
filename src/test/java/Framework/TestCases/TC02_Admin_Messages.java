package Framework.TestCases;

import Framework.Elements.dashboardPage;
import Framework.Elements.homePage;
import Framework.Elements.loginPage;
import Framework.Elements.messagesPage;
import Framework.Utils.commons;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class TC02_Admin_Messages {
    WebDriver driver;  //null
    commons com = new commons();

    @Parameters({"browser","env","headless"})
    @BeforeMethod
    public void preCondition(String browser, String env, String headless){
        driver = com.openDriver(browser, env, Boolean.parseBoolean(headless));
    }

    @Parameters({"username","password"})
    @Test
    public void tc02(String username, String pwd){
        homePage hp = new homePage(driver);
        hp.navigateToLogin();

        loginPage lp = new loginPage(driver);
        lp.login(username, pwd);

        dashboardPage dp = new dashboardPage(driver);
        dp.navigateMenu("Messages");

        messagesPage mp = new messagesPage(driver);
        mp.respondToMsgs("Hi how are you?");
    }

    @AfterMethod
    public void postCondition(){
//        com.quitDriver();
    }
}
