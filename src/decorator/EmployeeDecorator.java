package decorator;

import model.Employee;

// الأب لكل Decorators
public abstract class EmployeeDecorator implements Employee {

    protected final Employee employee;
    protected EmployeeDecorator(Employee employee) {
        this.employee = employee;
    }

    @Override
    public int getId() {
        return employee.getId();
    }

    @Override
    public String getName() {
        return employee.getName();
    }

    @Override
    public int getSalary() {
        return employee.getSalary();
    }

    @Override
    public int getExperienceYears() {
        return employee.getExperienceYears();
    }

    @Override
    public String getRole() {
        return employee.getRole();
    }

    @Override
    public int getTotalSalary() {
        return getSalary();
    }

    @Override
    public void receiveSalary(int amount) {
        employee.receiveSalary(amount);
    }


    @Override
    public void paySalary() {
        employee.receiveSalary(getSalary());
    }

    @Override
    public String toString() {
        return employee.toString();
    }
}