package JavaConcepts;

public class breakContinue {
    public static void main(String[] args) {
        for(int i=1;i<10;i++){
            System.out.println(i);
            if(i==5){
                System.out.println("Breaking");
                break; //exiting the loop
            }
        }
        System.out.println("=======");
        for(int i=1;i<10;i++){
            if(i==5)
            {
                System.out.println("Continuing");
                continue; //skips the iteration
            }
            System.out.println(i);
        }
    }
}
