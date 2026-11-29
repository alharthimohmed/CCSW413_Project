package decorator;

import decorator.EmployeeDecorator;
import model.Employee;

// الديكوريتر الخاص: المستخدم هو اللي يدخل اسم البدل ومبلغه (هذا شرح للي تحت بالمختصر ^_^)

public class CustomAllowanceDecorator extends EmployeeDecorator {

    private final String allowanceName;
    private final int amount;

    public CustomAllowanceDecorator(Employee employee, String allowanceName, int amount) {
        super(employee);
        if (allowanceName == null || allowanceName.trim().isEmpty()) {
            throw new IllegalArgumentException("Allowance name cannot be empty");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Allowance amount must be greater than 0");
        }
        this.allowanceName = allowanceName.trim();
        this.amount = amount;
    }

    @Override
    public int getSalary() {
        return employee.getSalary() + amount;
    }

    @Override
    public String toString() {
        return employee.toString() + " [" + allowanceName + ": +" + amount + "]";
    }
}