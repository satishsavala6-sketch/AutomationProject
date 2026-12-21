package satish;

public class nestedLoop {
    public static void main(String[] args) {

        int count = 0;

        for (int i = 1; i <= 5; i++) {

            for (int j = 1; j <= 4; j++) {

                count++;

                System.out.println("Outer: " + i +
                        " Inner: " + j);
            }
        }

        System.out.println("Iterations: " + count);
    }


}