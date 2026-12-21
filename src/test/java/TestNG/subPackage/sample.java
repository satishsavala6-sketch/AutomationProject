package TestNG.subPackage;

import org.testng.annotations.Test;

public class sample {

    @Test
    public void a(){
        System.out.println("Test Case 'a'");
        sample s= new sample();
        s.b();
    }

//    @Test
    public void b(){
        System.out.println("Void b");
    }
}
