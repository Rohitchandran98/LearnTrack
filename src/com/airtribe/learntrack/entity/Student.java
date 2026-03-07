package com.airtribe.learntrack.entity;

public class Student extends Person {
    private String batch;
    private boolean active;

    public Student(int id, String firstName, String lastName,String email, String batch, boolean active) {
        super(id, firstName, lastName, email);
        this.batch = batch;
        this.active = active;
    }

    public Student(int id, String firstName, String lastName, String batch, boolean active) {
        super(id, firstName, lastName, "");
        this.batch = batch;
        this.active = true;
    }

    public Student(String firstName, String lastName,String email, String batch) {
        super(0,firstName, lastName, email);
        this.batch = batch;
        this.active = true;
    }

    public Student() {
        super();
        this.active = true;
    }

    public String getBatch() {
        return batch;
    }

    public void setBatch(String batch) {
        this.batch = batch;
    }

    public boolean isActive() {
        return active;
    }

    public void setActive(boolean active) {
        this.active = active;
    }

    @Override
    public String toString() {
        return "Student{" +
                "id=" + getId() +
                ", Name='" + getFullName() + '\'' +
                ", email='" + getEmail() + '\'' +
                ", batch='" + batch + '\'' +
                ", active=" + active +
                '}';
    }

    public void display() {
        System.out.println("Student ID    : " + getId());
        System.out.println("Name          : " + getFullName());
        System.out.println("Email         : " + getEmail());
        System.out.println("Batch         : " + batch);
        System.out.println("Status        : " + (active ? "Active" : "Inactive"));
    }
}