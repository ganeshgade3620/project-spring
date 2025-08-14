package com.innox.springbootpractice.model.mongo;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;

@Document(collection = "employee") // MongoDB collection name
public class EmployeeDocument {

    @Id
    private String id; // MongoDB auto-generated unique ID

    private int employeeId;
    private String name;
    private int age;
    private String department;
    private String role;
    private double salary;
    private LocalDate dateOfJoining;
    private boolean isActive;

    public EmployeeDocument() {
    }


    public EmployeeDocument(String id, int employeeId, String name, int age, String department,
                            String role, double salary, LocalDate dateOfJoining, boolean isActive) {
        this.id = id;
        this.employeeId = employeeId;
        this.name = name;
        this.age = age;
        this.department = department;
        this.role = role;
        this.salary = salary;
        this.dateOfJoining = dateOfJoining;
        this.isActive = isActive;
    }

    //  Getters and Setters

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public int getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(int employeeId) {
        this.employeeId = employeeId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public LocalDate getDateOfJoining() {
        return dateOfJoining;
    }

    public void setDateOfJoining(LocalDate dateOfJoining) {
        this.dateOfJoining = dateOfJoining;
    }

    public boolean isActive() {
        return isActive;
    }

    public void setActive(boolean active) {
        isActive = active;
    }
}
