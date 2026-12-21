package satish;

import java.util.ArrayList;

public class ConvertToArray {
    public static void convertToArray(ArrayList<Integer> list) {

        int size = list.size();      // Find the size of ArrayList
        Integer[] arr = new Integer[size];            // Create an array with the same size

        // Copy ArrayList elements into array
        for (int i = 0; i < size; i++) {

            arr[i] = list.get(i);
        }

        System.out.print("Array: " );

        for (int i = 0; i < arr.length; i++) {

            System.out.print(arr[i] + " ");
        }
    }


    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();

        list.add(10);
        list.add(20);
        list.add(30);
        list.add(40);
        list.add(50);

        convertToArray(list);
    }

}
