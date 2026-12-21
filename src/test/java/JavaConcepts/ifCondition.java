package JavaConcepts;

public class ifCondition {
    public static void main(String[] args) {
        int x=1,y=2;
        if(x<y){ //if-block
            System.out.println("x<y");
        }
        if(x>y){
            System.out.println("x>y");
        }

        if(x==y){
            System.out.println("x==y");
        }
        else{
            System.out.println("x!=y");
        }

        if(x>=y){
            System.out.println("x>=y");
        }
        else if(false){
            System.out.println("false");
        }
        else if(x<=y){
            System.out.println("else if");
        }
        else{
            System.out.println("else block");
        }
        System.out.println("Hi");
    }
}
