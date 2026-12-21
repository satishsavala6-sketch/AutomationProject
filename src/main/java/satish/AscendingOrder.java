package satish;

import java.util.Arrays;

public class AscendingOrder {
    public  void sortCharacters(String str) {

        char[] ch = str.toCharArray();
        Arrays.sort(ch);

        System.out.println("Original String: " + str);

        System.out.println("Ascending Order: " + new String(ch));
    }

    public static void main(String[] args) {

        String str = "Hyderabad";
        AscendingOrder obj = new AscendingOrder();
        obj.sortCharacters(str);
    }
}
