package FINANCE;

public class Employee extends Department{
    private String EmployeeName;
    public String EmployeeId;
    final double Pay = 50;

    public Employee(String Name, String Id, String departmentName, String departmentId) {
        super(departmentName, departmentId);
        this.EmployeeName = Name;
        this.EmployeeId = Id;

    }

    @Override
    public void Details() {
        System.out.println("NAME:     " + EmployeeName);
        System.out.println("ID:       " + EmployeeId);
        System.out.println("---------------------");
    }

    @Override
    public void CalculateSalary() {
        MonthlyWage = HoursWorked * Pay;
        System.out.println("WAGE:     $ " + MonthlyWage);
        System.out.println("---------------------");
    }
}
