package satish;

public class nameContainsVowels {
    public static void main(String[] args) {

        String name = "Satish";
        int count = 0;

        System.out.println("Name is: " + name);
        System.out.println("Vowels in name are:");

        for (int i = 0; i < name.length(); i++) {
            char ch = name.charAt(i);

            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u' ||
                    ch == 'A' || ch == 'E' || ch == 'I' || ch == 'O' || ch == 'U') {
                System.out.println(ch);
                count++;
            }
        }

        if (count > 0) {
            System.out.println("Yes, name contains vowels");
            System.out.println("Total vowels = " + count);
        } else {
            System.out.println("No, name does not contain vowels");
        }
    }
}