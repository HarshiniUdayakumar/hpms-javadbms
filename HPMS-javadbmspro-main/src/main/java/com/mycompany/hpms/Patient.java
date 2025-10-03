package com.mycompany.hpms;

public class Patient {
    private int id;
    private String name;
    private int age;
    private String gender;
    private String diagnosis;
    private String admissionDate;

    // Constructor
    public Patient(int id, String name, int age, String gender, String diagnosis, String admissionDate) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.diagnosis = diagnosis;
        this.admissionDate = admissionDate;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getDiagnosis() {
        return diagnosis;
    }

    public String getAdmissionDate() {
        return admissionDate;
    }
}