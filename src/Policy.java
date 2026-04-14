public class Policy {

    // all variables declared here
    private String policyNumber;
    private String providerName;
    private PolicyHolder holder;

    private static int policyCount = 0; // the static policy counter

    public Policy() {
        this.policyNumber = "0000";
        this.providerName = "Unknown";
        this.holder = new PolicyHolder();
        policyCount++;
    }
    // some parts were moved to policyholder to demonstrate class collaboration

    public Policy(String policyNumber, String providerName, String firstName, String lastName, int age, String smokingStatus, double height, double weight) {

        this.policyNumber = policyNumber;
        this.providerName = providerName;

        // creates the policy holder object
        this.holder = new PolicyHolder(firstName, lastName, age,
                smokingStatus, height, weight);
        // increments to the policy count
        policyCount++;
    }

    // getters
    public String getPolicyNumber() { return policyNumber; }
    public String getProviderName() { return providerName; }

    // returns a copy of policyholder for security
    public PolicyHolder getPolicyHolder() {
        return new PolicyHolder(holder);
    }

    public static int getPolicyCount() {
        // calls for the policy count from policy holder
        return policyCount;
    }

    // Price calculation stays here since it is part of the policy
    public double getPolicyPrice() {
        double price = 600;

        if (holder.getAge() > 50)
            price += 75;

        if (holder.getSmokingStatus().equalsIgnoreCase("smoker")) // this part was modified to get smoking status since it was moved to policyholder
            price += 100;
            // if you're a smoker, you get a fee
        double bmi = holder.getBMI();
        if (bmi > 35)
            price += (bmi - 35) * 20;
            // the additional fee calculation
        return price;
    }

    public String toString() { // the first tostring method since both policy and holder needed them
        return "Policy Number: " + policyNumber +
                "\nProvider Name: " + providerName +
                "\n" + holder.toString() +
                String.format("\nPolicy Price: $%.2f\n", getPolicyPrice()); // used .2f since money is being used
    }
}
