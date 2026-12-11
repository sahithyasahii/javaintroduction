
public class ConstructorChaining {

    // Customer data
    int customerId;
    String customerName;
    int age;
    long phone;

    // Four-argument constructor
    public ConstructorChaining(int customerId, String customerName, int age, long phone) {
        System.out.println("Four arg constructor called");

        this.customerId = customerId;
        this.customerName = customerName;
        this.age = age;
        this.phone = phone;
    }

    // Three-argument constructor
    public ConstructorChaining(int customerId, String customerName, int age) {
        this(customerId, customerName, age, 9999999999L);
        System.out.println("Three arg constructor called");
    }

    // Two-argument constructor
    public ConstructorChaining(int customerId, String customerName) {
        this(customerId, customerName, 0);
        System.out.println("Two arg constructor called");
    }
    

    // One-argument constructor
    public ConstructorChaining(int customerId) {
        this(customerId, "unknown");
        System.out.println("One arg constructor called");
    }

    // No-argument constructor
    public ConstructorChaining() {
        this(101);
        System.out.println("No arg constructor called");
    }

    public static void main(String[] args) {

        System.out.println("Main method started");

        ConstructorChaining c1 = new ConstructorChaining();
        c1.customerInfo();

        ConstructorChaining c2 = new ConstructorChaining(102);
        c2.customerInfo();

        ConstructorChaining c3 = new ConstructorChaining(103, "Sahi", 22);
        c3.customerInfo();
    }

    void customerInfo() {
        System.out.println("Customer ID: " + customerId);
        System.out.println("Customer Name: " + customerName);
        System.out.println("Customer Age: " + age);
        System.out.println("Customer Phone Number: " + phone);
        System.out.println("***************************");
    }
}
