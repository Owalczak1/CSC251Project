import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.File;
import java.io.IOException;

public class PolicyDemo {
    public static void main(String[] args) throws IOException { // The IOException is required for the program to run since the file utility is being used

        File file = new File("src/PolicyInformation.txt"); // Adds the text document to the storage
        Scanner inputFile = new Scanner(file); // A scanner that scans each line of the text document

        ArrayList<Policy> policies = new ArrayList<>(); // Creates a new arraylist to store each of the policies

        // parseint and parsedouble functions converts the strings created by the scanner into doubles and integers, which the program normally uses
        while (inputFile.hasNext()) {
            String policyNumber = inputFile.nextLine();
            String providerName = inputFile.nextLine();
            String firstName = inputFile.nextLine();
            String lastName = inputFile.nextLine();
            int age = Integer.parseInt(inputFile.nextLine());
            String smokingStatus = inputFile.nextLine();
            double height = Double.parseDouble(inputFile.nextLine());
            double weight = Double.parseDouble(inputFile.nextLine());

            // Create Policy object
            Policy policy = new Policy(policyNumber, providerName, firstName, lastName,
                    age, smokingStatus, height, weight); // Combines all of the elements that the program created and stores it into the arraylist

            policies.add(policy); // Creates a new policy for the loop to occur again

            // If the line is blank, skip it!
            if (inputFile.hasNextLine()) {
                inputFile.nextLine();
            }
        }
        inputFile.close(); // closes the scanner for good practice
        // Counters
        int smokerCount = 0;
        int nonSmokerCount = 0; // declares the integers for smoker count and non smoker count here
        // displays all of the policies for the program
        for (Policy policy : policies) { // enhanced for loop
            System.out.println("Policy Number: " + policy.getPolicyNumber());
            System.out.println("Provider Name: " + policy.getProviderName());
            System.out.println("Policyholder's First Name: " + policy.getFirstName());
            System.out.println("Policyholder's Last Name: " + policy.getLastName());
            System.out.println("Policyholder's Age: " + policy.getAge());
            System.out.println("Policyholder's Smoking Status (smoker/non-smoker): " + policy.getSmokingStatus());
            System.out.println("Policyholder's Height: " + policy.getHeight() + " inches");
            System.out.println("Policyholder's Weight: " + policy.getWeight() + " pounds");
            System.out.printf("Policyholder's BMI: %.2f%n", policy.getBMI());
            System.out.printf("Policy Price: $%.2f%n%n", policy.getPolicyPrice());
            // counts the smokers
            if (policy.getSmokingStatus().equalsIgnoreCase("smoker")) { // equals ignore case means the program ignores the case sensitivity in the string it is reading
                smokerCount++; // ++ increments the amount in smokercount
            } else {
                nonSmokerCount++;
            }
        }
        // display totals
        System.out.println("The number of policies with a smoker is: " + smokerCount);
        System.out.println("The number of policies with a non-smoker is: " + nonSmokerCount);
    }
}

