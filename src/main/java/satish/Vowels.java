package satish;

public class Vowels {
    public void CheckVowels(String name){
        boolean found = false;

        for (int i = 0; i < name.length(); i++) {    // Check each character
            char ch = Character.toLowerCase(name.charAt(i));   // converting to lowercase

            // Checking for vowels
            if (ch == 'a' || ch == 'e' || ch == 'i' ||            // check chars == vowels
                    ch == 'o' || ch == 'u') {
                found = true;
                break;
            }
        }

        if (found) {
            System.out.println("My Name contains vowels");
        } else {
            System.out.println("My Name does not contain vowels");
        }
    }
    public static void main(String[] args) {
        String name = "Akshay";
        Vowels obj =new Vowels();
        obj.CheckVowels(name);
    }
}
