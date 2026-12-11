package task3;

import java.util.ArrayList;
import java.util.List;

// Абстрактный класс сотрудника
abstract class Employee {
    private String name;
    private double salary;

    public Employee(String name, double salary) {
        this.name = name;
        this.salary = salary;
    }
    public double getSalary() { return salary; }
}

class Developer extends Employee {
    public Developer(String name, double salary) { super(name, salary); }
}

class Manager extends Employee {
    public Manager(String name, double salary) { super(name, salary); }
}

class SoftwareFirm {
    private List<Employee> staff = new ArrayList<>();
    public void hireEmployee(Employee e) { staff.add(e); }

    public double calculateMonthlyPayroll() {
        double total = 0;
        for (Employee e : staff) total += e.getSalary();
        return total;
    }
}

public class Task3_2 {
    public static void main(String[] args) {
        SoftwareFirm firm = new SoftwareFirm();
        firm.hireEmployee(new Developer("Алексей", 150000));
        firm.hireEmployee(new Manager("Игорь", 120000));

        System.out.println("Общий оклад сотрудников: " + firm.calculateMonthlyPayroll() + " руб.");
    }
}