package JavaConcepts;

import java.io.File;
import java.util.Scanner;

public class readAFile {
    public static void main(String[] args) throws Exception{
//        String filePath = "C:\\Users\\NiT\\IdeaProjects\\NIT-745AM-Sep2026\\src\\test\\java\\JavaConcepts\\sample.txt";
        System.out.println(System.getProperty("user.dir")); //gives the directory/path of this project
        String filePath = System.getProperty("user.dir").concat("\\src\\test\\java\\JavaConcepts\\sample.txt");
        File file = new File(filePath);
        System.out.println(file.exists());
        System.out.println(file.getName());
        System.out.println(file.canRead());
        System.out.println(file.isHidden());
        System.out.println(file.lastModified());
        Scanner sc = new Scanner(file);
        while(sc.hasNext()){
            System.out.println(sc.nextLine());
        }
    }
}
