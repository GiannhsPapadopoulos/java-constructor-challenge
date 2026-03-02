

public class Customer {

    // Fields
    private String name;
    private double creditLimit;
    private String emailAddress;


    // Getter Methods
    public String getName() {
        return this.name;
    }

    public double getCreditLimit() {
        return this.creditLimit;
    }

    public String getEmailAddress() {
        return this.emailAddress;
    }

    // No args Constructor
    public Customer() {

       this("Nobody","nobody@nowhere.com");
    }


    public Customer(String name, String emailAddress) {

        this(name, 1000, emailAddress);
    }


    // Constructor
    public Customer(String name, double creditLimit, String emailAddress) {

        this.name = name;
        this.creditLimit = creditLimit;
        this.emailAddress = emailAddress;
    }

}