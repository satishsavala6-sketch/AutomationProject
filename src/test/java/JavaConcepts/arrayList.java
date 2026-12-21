package JavaConcepts;

import java.util.ArrayList;

public class arrayList {
    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList();
        int[] a = new int[5];
        al.add(9);
        al.add(8);
        al.add(7);
        al.add(7);
        al.add(6);
        System.out.println(al);
        System.out.println(al.size());
        System.out.println(al.isEmpty());
        System.out.println(al.get(0)); //similar to a[0]
        System.out.println(al.contains(3));
        System.out.println(al.indexOf(7));
        System.out.println(al.lastIndexOf(7));
    }
}
