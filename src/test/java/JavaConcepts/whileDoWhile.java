package JavaConcepts;

public class whileDoWhile {
    public static void main(String[] args) {
        int x = 0, y=0;

        while(x<5){
            System.out.println(x);
            x++;
        }
        System.out.println("=========");
        do{
            System.out.println(y);
            y++;
        }while(y>5);
    }
}
