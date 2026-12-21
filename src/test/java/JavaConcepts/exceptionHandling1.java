package JavaConcepts;

public class exceptionHandling1 {
    public static void main(String[] args) {
        int x = 4;
        System.out.println(x/2);
        System.out.println(0/x);
        int[] a = {2,4,6,8,10};
        try {
//            System.out.println(x / 0);
            System.out.println(a[4]);
            System.out.println(a[5]);
        }
        catch(Exception e){
            System.out.println(e);
        }
        finally{
            System.out.println("Finally block");
        }
        System.out.println("hello world!!");
    }
}

/*
Exception stops the execution of the program.

Unchecked Exceptions - Logical issues in the program.
Ex: ArithmeticException, ArrayIndexOutOfBoundsException etc.,

Checked Exceptions - Ex: FileNotFoundException, IOException etc.,
 */