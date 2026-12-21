package satish;

public class GenderVotingEligibility {

    public static void main(String[] args) {
        int age = 20;
        char gender = 'F';

        // Check age based on gender
        if (gender == 'M' && age >= 18) {
            System.out.println("Eligible to vote");
        }
        else if (gender == 'F' && age >= 21) {
            System.out.println("Eligible to vote");
        }
        else {
            System.out.println("Not eligible to vote");
        }
    }

}

