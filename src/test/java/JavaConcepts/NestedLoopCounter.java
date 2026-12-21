package JavaConcepts;

public class NestedLoopCounter {
    public static void main(String[] args) {
        int totalIterations = 0;

        for (int i = 1; i <= 5; i++) {       // 5 outer iterations
            for (int j = 1; j <= 4; j++) {   // 4 inner iterations
                totalIterations++;
            }
        }

        System.out.println("Total number of iterations: " + totalIterations);
    }
}
