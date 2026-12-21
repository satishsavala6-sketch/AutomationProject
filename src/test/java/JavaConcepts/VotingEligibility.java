package JavaConcepts;

public class VotingEligibility {
    public static void main(String[] args) {
        checkEligibility(20);
        checkEligibility(16);
    }

    public static void checkEligibility(int age) {
        if (age >= 18) {
            System.out.println("Age " + age + ": Eligible to vote.");
        } else {
            System.out.println("Age " + age + ": Not eligible to vote.");
        }
    }
}
