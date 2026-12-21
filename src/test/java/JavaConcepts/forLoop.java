package JavaConcepts;

public class forLoop {
    public static void main(String[] args) {
        for(int i=1;i<=5;i++){
            System.out.println("hello");
        }
        System.out.println("========");

        for(int i=1;i<=10;i++){
            System.out.println(i);
        }
        System.out.println("========");

        

        for(int i=1;i<=10;i=i+2){
            System.out.println(i);
        }
        System.out.println("========");
        for(int i=5;i>=1;i--){
            System.out.println(i);
        }

        for(int i=0;i<3;i++){ //outer

            for(int j=0;j<2;j++){ //inner
                System.out.println(i+" "+j);
            }
        }

    }
}
