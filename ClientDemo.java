public class ClientDemo {

    public static void main(String[] args) {

        System.out.println("Customer Account Project");
        System.out.println("Program Running Successfully");

        CustomerAccount c = new CustomerAccount();

        c.name = "Meghana";
        c.description = "Savings Account";
        c.status = "Active";

        System.out.println("Name: " + c.name);
        System.out.println("Description: " + c.description);
        System.out.println("Status: " + c.status);
    }
}