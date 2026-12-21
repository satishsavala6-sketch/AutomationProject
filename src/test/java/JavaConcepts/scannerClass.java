package JavaConcepts;

import java.util.Scanner;

public class scannerClass {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); //accepts input from console
//        String s = sc.next();
        String s = sc.nextLine();
        System.out.println(s);
        int i = Integer.parseInt(s);
        System.out.println(i+1);
    }
}
