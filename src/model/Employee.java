package model;

public interface Employee extends Person {
    int getSalary();
    int getExperienceYears();
    int getTotalSalary();
    void receiveSalary(int amount);
    void paySalary();


    default String getRole() {
        return "Employee";
    }
}