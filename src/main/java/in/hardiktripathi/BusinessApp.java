package in.hardiktripathi;

public class BusinessApp {
    public static void main(String[] args) {
        Employee[] employees = {
                new FullTimeEmployee(101, "Aarav Sharma", 45000),
                new PartTimeEmployee(102, "Riya Verma", 80, 250)
        };

        System.out.println("=== Business Employee Payroll ===");

        // Polymorphism: the same Employee reference calls subclass implementations.
        for (Employee employee : employees) {
            employee.displayDetails();
            System.out.println("------------------------------");
        }

        // Interface usage: both employee types can be treated as Payable.
        Payable payment = employees[1];
        System.out.printf("Payment through Payable interface: Rs. %.2f%n",
                payment.calculatePay());
    }
}
