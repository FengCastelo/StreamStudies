package Entities;

public class Employee {
    private String name;
    private String email;
    private Double salary;

    public Employee(String email, String name, Double salary) {
        this.email = email;
        this.name = name;
        this.salary = salary;
    }

    public String getEmail() {
        return email;
    }

    public String getName() {
        return name;
    }

    public Double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return  email
                + ", "
                + name
                + ", "
                + salary;
    }
}
