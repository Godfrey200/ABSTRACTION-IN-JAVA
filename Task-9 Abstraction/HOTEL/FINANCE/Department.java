package FINANCE;

public abstract class Department {
    String DepartmentName;
    String DepartmentId;
    String Name;
    int Hours;
    double Wage;

    public Department(String departmentName, String departmentId) {
        DepartmentName = departmentName;
        DepartmentId = departmentId;
    }
    public abstract void Details();

    public abstract void CalculateSalary();
}
