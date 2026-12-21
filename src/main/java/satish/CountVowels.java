package satish;

public class CountVowels {

    public  void countVowels(String str) {

        int count = 0;

        str = str.toLowerCase();

        for (int i = 0; i < str.length(); i++) {     // traverse all the chars

            char ch = str.charAt(i);                   // store chars in variable

            if (ch == 'a' || ch == 'e' || ch == 'i' ||          // check char is vowel
                    ch == 'o' || ch == 'u') {

                count++;        // increase count of vowels
            }
        }

        System.out.println("Total number of vowels: " + count);
    }

    public static void main(String[] args) {

        String str = "India eye a breakthrough before tea on Day 1 of the 1st Test against New Zealand, with Henry Nicholls and Glenn Phillips leading the hosts' recovery in Wellington. Nicholls has held the fort from one end, reaching his fifty off 110 balls, while Phillips has changed gears after surviving a close call.";
        CountVowels obj = new CountVowels();
        obj.countVowels(str);
    }
}
