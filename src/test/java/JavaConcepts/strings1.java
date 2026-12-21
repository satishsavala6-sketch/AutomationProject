package JavaConcepts;

public class strings1 {
    public static void main(String[] args) {
        String ss = new String("Hello");
        String s = "Hello World!!";
        int len = s.length();
        String uc = s.toUpperCase();
        String lc = s.toLowerCase();
        System.out.println(uc);
        System.out.println(lc);
        System.out.println(len);
        boolean b = s.isEmpty();
        boolean bb = s.startsWith("hello");
        boolean bb2 = s.endsWith("world!!!");
        char ch = s.charAt(2);
        String con = s.concat(" abcd");
        String rep = s.replace("!!","??");
        System.out.println(rep);
        int in = s.indexOf("l");
        int ln = s.lastIndexOf("l");

        System.out.println(s.equals("hello world!!"));
        System.out.println(s.equalsIgnoreCase("Hello WoRLD!!"));
        System.out.println(s.contains("??"));

        String x = "500";
        int xx = Integer.parseInt(x);
        System.out.println(xx/5);

        String y = "1.234";
        float yy = Float.parseFloat(y);
        System.out.println(yy);

        char[] c = s.toCharArray();

        String[] a = s.split(","); //splits at a comma
//        s.split(" "); //splits at a whitespace
//        s.split("TG"); //splits at the String TG
    }
}
