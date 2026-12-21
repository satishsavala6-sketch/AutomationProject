package JavaConcepts;

public class retunTypes {

    int a(){
        System.out.println("hi");
        return 5;
    }

    int b(int x){
        return x+5;
    }

    int c(int x, int y){
        return x+y;
    }

    float d(int x, float y){
        return x+y;
    }

    public static void main(String[] args) {
        retunTypes rt = new retunTypes();
        int x = rt.a();
        System.out.println(x);

        int y = rt.b(2);
        System.out.println(y);

        int z = rt.c(1,2);
        System.out.println(z);

        float i = rt.d(1,1.2f);
        System.out.println(i);
    }
}
