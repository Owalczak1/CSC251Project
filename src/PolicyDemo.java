import java.io.IOException;
import java.util.Scanner;
import java.util.ArrayList;
import java.io.File;
// removed  the extra ioexception that was left by mistake here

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

            Policy policy = new Policy(policyNumber, providerName,
                    firstName, lastName, age, smokingStatus, height, weight);

            policies.add(policy);

            if (inputFile.hasNextLine())
                inputFile.nextLine();
        }
        inputFile.close(); // closes the scanner for good practice

        int smokerCount = 0;
        int nonSmokerCount = 0;

        for (Policy policy : policies) {
            System.out.println(policy);

            if (policy.getPolicyHolder().getSmokingStatus().equalsIgnoreCase("smoker"))
                smokerCount++;
            else
                nonSmokerCount++;
        }

        System.out.println("There were " + Policy.getPolicyCount() + " Policy objects created.\n");
        System.out.println("The number of policies with a smoker is: " + smokerCount);
        System.out.println("The number of policies with a non-smoker is: " + nonSmokerCount);
    }
}
