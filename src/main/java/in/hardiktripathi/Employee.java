package in.hardiktripathi;

public abstract class Employee implements Payable {
    private int employeeId;
    private String name;

    public Employee(int employeeId, String name) {
        setEmployeeId(employeeId);
        setName(name);
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        if (employeeId <= 0) {
            throw new IllegalArgumentException("Employee ID must be positive.");
        }
        this.employeeId = employeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Employee name cannot be empty.");
        }
        this.name = name;
    }

    public abstract String getRole();

    public void displayDetails() {
        System.out.println("ID: " + employeeId);
        System.out.println("Name: " + name);
        System.out.println("Role: " + getRole());
        System.out.printf("Monthly Pay: Rs. %.2f%n", calculatePay());
    }
}
