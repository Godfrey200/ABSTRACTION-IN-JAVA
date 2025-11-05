package FINANCE;

public class Employee extends Department{
    private String EmployeeName;
    public String EmployeeId;
    String Role;
    final double Pay = 50;
    int HoursWorked;
    double MonthlyWage;

    public Employee(String Name, String Id, String departmentName, String departmentId, String Role, int hoursWorked) {
        super(departmentName, departmentId);
        this.EmployeeName = Name;
        this.EmployeeId = Id;
        this.Role = Role;
        this.HoursWorked = hoursWorked;
    }

    @Override
    public void Details() {
        System.out.println("NAME:     " + EmployeeName);
        System.out.println("ID:       " + EmployeeId);
        System.out.println("ROLE:     " + Role);
        System.out.println("---------------------");
    }

    @Override
    public void CalculateSalary() {
        MonthlyWage = HoursWorked * Pay;
        System.out.println("WAGE:     $ " + MonthlyWage);
        System.out.println("---------------------");
    }
}
