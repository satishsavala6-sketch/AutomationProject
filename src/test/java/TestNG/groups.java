package TestNG;

import org.testng.annotations.Test;

public class groups {

    @Test(groups="Smoke")
    public void a(){
        System.out.println("Smoke Test");
    }

    @Test(groups={"Smoke","Regression"})
    public void b(){
        System.out.println("Smoke + Regression");
    }
}
