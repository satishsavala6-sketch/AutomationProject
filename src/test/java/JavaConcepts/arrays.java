package JavaConcepts;

public class arrays {
    public static void main(String[] args) {
        /*
        Array is used to store values of the
        same data types.
         */
        int[] a = new int[5];
        a[0] = 8;
        a[1] = 6;
        a[2] = 4;
        a[3] = 2;
        a[4] = 9;

        float[] b = {1.2f,2.3f,0.9f,5f,2.1f,9.2f,0.6f};

        System.out.println(a[3]);
        System.out.println(a[4]);
        System.out.println(a);
        System.out.println(a[2]);
        int len = a.length;
        for(int i=0;i<len;i++){
            System.out.println(a[i]);
        }

        System.out.println("=========");
        for(int i=0;i<b.length;i++){
            System.out.println(b[i]);
        }
        System.out.println("=========");
        for(int i=b.length-1;i>=0;i--){
            System.out.println(b[i]);
        }
        methods m = new methods();
        m.evenOrOdd(5);
    }
}
