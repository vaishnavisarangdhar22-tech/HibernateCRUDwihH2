package com.example.CRUDH;


import javax.persistence.*;

@Entity
@Table(name = "emp1")
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String city;
    private int salary;

    public Employee() {
    }

    public Employee(String name, String city, int salary) {
        this.name = name;
        this.city = city;
        this.salary = salary;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getCity() { return city; }
    public int getSalary() { return salary; }

    public void setName(String name) { this.name = name; }
    public void setCity(String city) { this.city = city; }
    public void setSalary(int salary) { this.salary = salary; }

    @Override
    public String toString() {
        return "Employee [id=" + id + ", name=" + name + ", city=" + city + ", salary=" + salary + "]";
    }
}
