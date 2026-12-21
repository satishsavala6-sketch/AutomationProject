package JavaConcepts;

public class operators {
    public static void main(String[] args) {
        int a=1,b=2,c=3,d=4;
        float e = 3f;
        System.out.println("Addition: "+(a+b));
        System.out.println("Subtraction"+(d-c));
        System.out.println("Multiplication: "+(b*c));
        System.out.println("Divide: "+(d/c)); //truncation
        System.out.println(d/e);
        System.out.println("Modulus: "+(6%2));

        /*
        Increment: a=a+1, a+=1, a++, ++a
        a=a+2 or a+=2

        Decrement: a=a-1 or a-=1 or a-- or --a
        a=a-2 or a-=2

        a=a*2 or a*=2

        a=a/2 or a/=2

        a=a%2 or a%=2
         */

        /*
        Relational Operators: >,<,>=,<=,==,!=
        "=" -> Assignment Operator
        "==" -> Equality Operator
         */
        System.out.println(b<c);

        /*
        Logical Operators:
        && - and operator
        || - or operator
         */

        System.out.println((a>b) && (b<c));
        System.out.println((a>b) || (b<c));
    }
}
