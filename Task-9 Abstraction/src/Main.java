import FINANCE.Employee;
import FINANCE.Manager;

public class Main {
    public static void main(String[] args) {
        Manager m1 = new Manager("Arnel", "FB", "FB4010", "FM4021", 8);
        m1.Details();
        m1.CalculateSalary(80);

        Employee e1 = new Employee("Mogga", "Fe4021", "FB", "FB4020", 4);
        e1.Details();
        e1.CalculateSalary(25);
    }
}
