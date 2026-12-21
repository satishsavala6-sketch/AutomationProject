package JavaConcepts;

public class switchCondition {
    public static void main(String[] args) {
        int a = 1,b=-2;
        switch (a+b){
            case 0:  //if((a+b)==0)
                System.out.println("Sunday");
                break;

            case 1: //if((a+b)==1)
                System.out.println("Monday");
                break;

            case 2: //if((a+b)==2)
                System.out.println("Tuesday");
                break;

            default: //else
                System.out.println("Default case");
        }
        System.out.println("out of switch");
    }
}
