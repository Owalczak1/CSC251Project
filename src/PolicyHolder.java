public class PolicyHolder {

    private String firstName;
    private String lastName;
    private int age;
    private String smokingStatus;
    private double height;
    private double weight;
    // These were moved here from policy.java for class collaboration

    // default constructor, moved here from policy
    public PolicyHolder() {
        this.firstName = "";
        this.lastName = ""; // changed these to blanks instead of john doe
        this.age = 0;
        this.smokingStatus = "non-smoker";
        this.height = 0;
        this.weight = 0;
    }

    // constructors
    public PolicyHolder(String firstName, String lastName, int age, String smokingStatus, double height, double weight) {

        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.smokingStatus = smokingStatus;
        this.height = height;
        this.weight = weight;
    }

    // copier for security holes
    public PolicyHolder(PolicyHolder other) {
        this.firstName = other.firstName;
        this.lastName = other.lastName;
        this.age = other.age;
        this.smokingStatus = other.smokingStatus;
        this.height = other.height;
        this.weight = other.weight;
    }

    // getters
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public int getAge() { return age; }
    public String getSmokingStatus() { return smokingStatus; }
    public double getHeight() { return height; }
    public double getWeight() { return weight; }

    // BMI calculator from policy.java
    public double getBMI() {
        return (weight * 703) / (height * height);
    }

    @Override // override is used to make this a priority
    public String toString() { // the second tostring required here
        return "Policyholder's First Name: " + firstName +
                "\nPolicyholder's Last Name: " + lastName +
                "\nPolicyholder's Age: " + age +
                "\nPolicyholder's Smoking Status (Y/N): " + smokingStatus +
                "\nPolicyholder's Height: " + height + " inches" +
                "\nPolicyholder's Weight: " + weight + " pounds" +
                String.format("\nPolicyholder's BMI: %.2f", getBMI());
    }
}
