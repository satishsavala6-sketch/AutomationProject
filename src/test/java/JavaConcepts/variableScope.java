package JavaConcepts;

public class variableScope {
    int x = 5; //instance variable

    static int s = 2; //static variable
    public static void main(String[] args) {
        int i = 3; //local variable

        //<className> <objectName> = new <className>();
        variableScope vs = new variableScope();
        System.out.println(vs.x);
        vs.x++;
        System.out.println(vs.x);
        System.out.println(++vs.s);

        variableScope vs2 = new variableScope();
        System.out.println(vs2.x);
        System.out.println(vs2.s);

        if(i>0){
            int j = 2; //local variable
            System.out.println(i);
            System.out.println(j);
        }
        System.out.println(i);
//        System.out.println(j);

    }
    int y = 6; //instance variable
}


/*
Instance Variable - Declared inside the class but
not inside any method/loop/block/condition.
We need an object to access this.

Local Variable - Declared inside the class & also
inside any method/loop/block/condition.
We dont need any object to access this.

Static Variable - Declared just like an instance variable
but using "static" keyword.
Object is optional.

 */