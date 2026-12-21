package TestNG;

import org.testng.annotations.Test;

public class parallel {
    @Test(groups="Regression")
    public void x() throws Exception{
        Thread.sleep(5000);
        System.out.println("Void x");
    }

    @Test (groups="Smoke")
    public void c() throws Exception{
        Thread.sleep(5000);
        System.out.println("Void c");
    }

    @Test
    public void a() throws Exception{
        Thread.sleep(5000);
        System.out.println("Void a");
    }

    @Test
    public void z() throws Exception{
        Thread.sleep(5000);
        System.out.println("Void z");
    }

    @Test
    public void b() throws Exception{
        Thread.sleep(5000);
        System.out.println("Void b");
    }

    @Test
    public void s() throws Exception{
        Thread.sleep(5000);
        System.out.println("Void s");
    }

    @Test
    public void h() throws Exception{
        Thread.sleep(5000);
        System.out.println("Void h");
    }

    @Test
    public void e() throws Exception{
        Thread.sleep(5000);
        System.out.println("Void e");
    }
}
