package decorator;

import model.Employee;


public class EducationalAllowanceDecorator extends EmployeeDecorator {

    private static final int ALLOWANCE = 200;

    public EducationalAllowanceDecorator(Employee employee) {
        super(employee);
    }

    @Override
    public int getSalary() {
        return employee.getSalary() + ALLOWANCE;
    }

    @Override
    public String toString() {
        return employee.toString() + " [Educational allowance]";
    }
}