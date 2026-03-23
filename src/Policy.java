public class Policy {

    // all of the variables declared here. used private so they can only be accessed here
    private String policyNumber;
    private String providerName;
    private String firstName;
    private String lastName;
    private int age;
    private String smokingStatus;
    private double height;
    private double weight;

    public Policy() {
        this.policyNumber = "0000";
        this.providerName = "Unknown";
        this.firstName = "John";
        this.lastName = "Doe";
        this.age = 0;
        this.smokingStatus = "non-smoker";
        this.height = 60;
        this.weight = 150;
    }

    public Policy(String policyNumber, String providerName, String firstName, String lastName, int age, String smokingStatus, double height, double weight) {

        this.policyNumber = policyNumber;
        this.providerName = providerName;
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.smokingStatus = smokingStatus;
        this.height = height;
        this.weight = weight;
    }
    // getter methods for the program

    /**
     * grabs the policy number from the code
     * @return the policy number
     */
    public String getPolicyNumber() { return policyNumber; }
    public String getProviderName() { return providerName; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public int getAge() { return age; }
    public String getSmokingStatus() { return smokingStatus; }
    public double getHeight() { return height; }
    public double getWeight() { return weight; }

    /**
     * calculates the bmi of the policyholder
     * @return the bmi value
     */
    public double getBMI() {
        return (weight * 703) / (height * height);
    }
    // total price calculator
    public double getPolicyPrice() {
        double price = 600;
        // additional fee over 50 years old
        if (age > 50)
            price += 75;
            // additional fee if the policy holder is a smoker
        if (smokingStatus.equalsIgnoreCase("smoker")) // equalsIgnoreCase ignores the case sensitivity
            price += 100;
            // the additional fee calculation
        double bmi = getBMI();
        if (bmi > 35)
            price += (bmi - 35) * 20;

        return price;
    }
}
