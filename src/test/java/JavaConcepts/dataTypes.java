package JavaConcepts;

public class dataTypes {
    public static void main(String[] args) {
        /*
        Primitive - Integers, Decimals, Characters & Boolean.
        Non-Primitive - Strings, Arrays, Class, Interface.

        Integers:
        byte - Size is 2 power 8.
        range - -128 to -1 & 0 to 127.

        short - Size is 2 power 16.
        range - -32768 to -1 & 0 to 32767.

        int - Size is 2 power 32.
        long - Size is 2 power 64.

        Decimals:
        float - Size is 2 power 32.
        double - Size is 2 power 64.

        Boolean - has only true/false.

        Characters:
        char - Size is 2 power 16.
        Single quote & Single Letter.
         */

        //<dataType> <variableName> = <value>;
        byte b = 127;
//        byte b1 = 128;
        short s = 128;
        int i = 123456789;
        long l = 1234567890;

        float x = 1.2345f;
        double y = 0.22346256;

        boolean bool = true;

        char ch = 'a';
        char ch1 = 97;
        char ch2 = '0';

        System.out.println(b);
        System.out.println('b');
//        System.out.println(k);
        System.out.println("b");
    }
}
