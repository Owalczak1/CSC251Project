import java.util.Scanner;

public class PolicyDemo {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Please enter the Policy Number: ");
        String policyNumber = input.nextLine();
        System.out.print("Please enter the Provider Name: ");
        String providerName = input.nextLine();
        System.out.print("Please enter the Policyholder’s First Name: ");
        String firstName = input.nextLine();
        System.out.print("Please enter the Policyholder’s Last Name: ");
        String lastName = input.nextLine();
        System.out.print("Please enter the Policyholder’s Age: ");
        int age = input.nextInt();
        input.nextLine();
        System.out.print("Please enter the Policyholder’s Smoking Status (smoker/non-smoker): ");
        String smokingStatus = input.nextLine();
        System.out.print("Please enter the Policyholder’s Height (in inches): ");
        double height = input.nextDouble();
        System.out.print("Please enter the Policyholder’s Weight (in pounds): ");
        double weight = input.nextDouble();
        // policy
        Policy policy = new Policy(policyNumber, providerName, firstName, lastName, age, smokingStatus, height, weight);
        // outputs the stats
        System.out.println("\nPolicy Number: " + policy.getPolicyNumber());
        System.out.println("Provider Name: " + policy.getProviderName());
        System.out.println("Policyholder’s First Name: " + policy.getFirstName());
        System.out.println("Policyholder’s Last Name: " + policy.getLastName());
        System.out.println("Policyholder’s Age: " + policy.getAge());
        System.out.println("Policyholder’s Smoking Status: " + policy.getSmokingStatus());
        System.out.println("Policyholder’s Height: " + policy.getHeight() + " inches");
        System.out.println("Policyholder’s Weight: " + policy.getWeight() + " pounds");
        System.out.printf("Policyholder’s BMI: %.2f%n", policy.getBMI());
        System.out.printf("Policy Price: $%.2f%n", policy.getPolicyPrice());
        // used printf to limit to two decimal points
    }
}
