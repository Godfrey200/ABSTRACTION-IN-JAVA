package FINANCE;

public class Manager extends Department{
    private String ManagerName;
    private String ManagerId;
    int HoursWorked;
    double Pay = 600;

    public Manager(String Name, String departmentName, String departmentId, String Id, int hours) {
        super(departmentName, departmentId);
        this.ManagerName = Name;
        this.ManagerId = Id;
        this.HoursWorked = hours;
    }

    @Override
    public void Details() {
        System.out.println("NAME:     " + ManagerName);
        System.out.println("ID:       " + ManagerId);
        System.out.println("---------------------");

    }

    @Override
    public void CalculateSalary(double Pay) {
        MonthlyWage = HoursWorked * Pay;
        System.out.println("WAGE:     $ " + MonthlyWage);
        System.out.println("---------------------");
    }
}
