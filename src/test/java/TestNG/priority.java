package TestNG;

import org.testng.annotations.Test;

public class priority {

    @Test(priority=0)
    public void x(){
        System.out.println("Void x");
    }

    @Test(priority=6)
    public void c(){
        System.out.println("Void c");
    }

    @Test(priority=2)
    public void a(){
        System.out.println("Void a");
    }

    @Test(priority=1)
    public void z(){
        System.out.println("Void z");
    }

    @Test
    public void b(){
        System.out.println("Void b");
    }

    @Test(priority=3)
    public void s(){
        System.out.println("Void s");
    }

    @Test(priority=5)
    public void h(){
        System.out.println("Void h");
    }

    @Test(priority=4)
    public void e(){
        System.out.println("Void e");
    }
}
