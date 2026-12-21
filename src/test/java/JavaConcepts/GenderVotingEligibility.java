package JavaConcepts;

public class GenderVotingEligibility {
    public static void main(String[] args) {
        checkEligibility("Male", 19);
        checkEligibility("Female", 19);
        checkEligibility("Female", 22);
    }

    public static void checkEligibility(String gender, int age) {
        // Set minimum age based on gender to avoid repeating if-else print statements
        int minAge = gender.equalsIgnoreCase("Female") ? 21 : 18;

        if (age >= minAge) {
            System.out.println(gender + " (Age " + age + "): Eligible to vote.");
        } else {
            System.out.println(gender + " (Age " + age + "): Not eligible to vote.");
        }
    }
}