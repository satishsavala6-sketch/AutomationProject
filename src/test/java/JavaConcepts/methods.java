package JavaConcepts;

public class methods {
    /*
    Output is any value (Primitive or Non-Primitive) which
    can be stored in a variable.
     */

    void a(){
        System.out.println("Void a");
    }

    void b(){
        System.out.println(1+2);
    }

    void c(int x){ //int parameter/argument
        System.out.println(x+2);
    }

    void d(int x, int y){
        System.out.println(x+y);
    }

    void evenOrOdd(int x){
        if(x%2==0){
            System.out.println("Even");
        }
        else{
            System.out.println("Odd");
        }
    }

    public static void main(String[] args) {
        methods obj = new methods();
        obj.a();
        obj.b();
        obj.b();
        obj.b();
        obj.c(5);
        obj.c(2);
        obj.c(7);
        obj.d(1,2);
        obj.d(2,4);
        obj.evenOrOdd(2);
        obj.evenOrOdd(5);
        obj.evenOrOdd(43);
        obj.evenOrOdd(100);

//        if(2%2==0){
//            System.out.println("Even");
//        }
//        else{
//            System.out.println("Odd");
//        }
//
//        if(5%2==0){
//            System.out.println("Even");
//        }
//        else{
//            System.out.println("Odd");
//        }
//
//        if(43%2==0){
//            System.out.println("Even");
//        }
//        else{
//            System.out.println("Odd");
//        }
//
//        if(100%2==0){
//            System.out.println("Even");
//        }
//        else{
//            System.out.println("Odd");
//        }
    }
}
