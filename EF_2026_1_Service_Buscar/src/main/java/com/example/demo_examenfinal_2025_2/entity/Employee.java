package com.example.demo_examenfinal_2025_2.entity;

// DTO (no es entidad JPA). Gson llena los CAMPOS por nombre, por eso el campo se llama jobID igual que el JSON.
// OJO: el getter se llama getJob() pero el campo es jobID; Gson usa el campo, no el getter.
public class Employee {

    private String id;
    private String firstName;
    private String lastName;
    private Job jobID;
    private String email;
    private String phoneNumber;

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public Job getJob() {
        return jobID;
    }

    public void setJob(Job jobID) {
        this.jobID = jobID;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

}
