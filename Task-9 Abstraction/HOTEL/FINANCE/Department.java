package FINANCE;

public abstract class Department {
    String DepartmentName;
    String DepartmentId;
    double MonthlyWage;

    public Department(String departmentName, String departmentId) {
        DepartmentName = departmentName;
        DepartmentId = departmentId;
    }
    public abstract void Details();

    public void CalculateSalary(double Pay) {

    }
}
