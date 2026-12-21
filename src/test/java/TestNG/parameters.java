package TestNG;

import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class parameters {

    @Parameters({"username","password"})
    @Test
    public void a(String s, String s1){
        System.out.println(s+" "+s1);
    }
}
