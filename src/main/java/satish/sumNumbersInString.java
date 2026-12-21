package satish;

public class sumNumbersInString {
    public static void main(String[] args) {

        String str = "H4DeRAb4D";
        int sum = 0;

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);

            if (ch >= '0' && ch <= '9') {
                sum = sum + (ch - '0');
            }
        }

        System.out.println("String is: " + str);
        System.out.println("Sum of numbers = " + sum);
    }
}