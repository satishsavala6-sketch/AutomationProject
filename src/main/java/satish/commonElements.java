package satish;

public class commonElements {
    public static void main(String[] args) {

        int[] arr1 = {1, 2, 3, 4, 5};
        int[] arr2 = {4, 5, 6, 7, 8};

        int count = 0;

        System.out.println("Common elements are:");

        for (int i = 0; i < arr1.length; i++) {
            for (int j = 0; j < arr2.length; j++) {
                if (arr1[i] == arr2[j]) {
                    System.out.println(arr1[i]);
                    count++;
                }
            }
        }

        System.out.println("Total no. of common elements = " + count);
    }
}