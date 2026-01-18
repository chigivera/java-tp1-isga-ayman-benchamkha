package com.ayman.tp1.model;

public class Author {
    private int matricule;
    private String firstname;
    private String lastname;
    private String gender;

    public Author() {
    }

    public Author(int matricule, String firstname, String lastname, String gender) {
        this.matricule = matricule;
        this.firstname = firstname;
        this.lastname = lastname;
        this.gender = gender;
    }

    public int getMatricule() {
        return matricule;
    }

    public void setMatricule(int matricule) {
        this.matricule = matricule;
    }

    public String getFirstname() {
        return firstname;
    }

    public void setFirstname(String firstname) {
        this.firstname = firstname;
    }

    public String getLastname() {
        return lastname;
    }

    public void setLastname(String lastname) {
        this.lastname = lastname;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    // Alias for compatibility if needed, but best to use explicit naming
    public int getId() {
        return matricule;
    }

    public void setId(int id) {
        this.matricule = id;
    }
}
