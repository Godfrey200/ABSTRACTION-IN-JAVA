package FINANCE;

public class Employee extends Department{
    private String EmployeeName;
    public String EmployeeId;
    int HoursWorked;

    public Employee(String Name, String Id, String departmentName, String departmentId, int Hours) {
        super(departmentName, departmentId);
        this.EmployeeName = Name;
        this.EmployeeId = Id;
        this.HoursWorked = Hours;
    }

    @Override
    public void Details() {
        System.out.println("NAME:     " + EmployeeName);
        System.out.println("ID:       " + EmployeeId);
        System.out.println("---------------------");
    }

    @Override
    public void CalculateSalary(double Pay) {
        MonthlyWage = HoursWorked * Pay;
        System.out.println("WAGE:     $ " + MonthlyWage);
        System.out.println("---------------------");
    }
}
