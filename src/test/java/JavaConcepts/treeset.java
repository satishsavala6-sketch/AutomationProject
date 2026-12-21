package JavaConcepts;

import java.util.TreeSet;

public class treeset {
    public static void main(String[] args) {
        TreeSet<Integer> ts = new TreeSet<>();
        ts.add(9);
        ts.add(8);
        ts.add(8);
        ts.add(0);
        ts.add(10);
        ts.add(25);
        System.out.println(ts);
        System.out.println(ts.size());
        System.out.println(ts.isEmpty());
        System.out.println(ts.contains(3));
        ts.remove(9);
        System.out.println(ts);
        for(Integer i:ts){
            System.out.println(i);
        }
    }
}