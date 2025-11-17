package com.example.calculprime.metier;

import java.sql.Date;

public class Employee {
    private int id;
    private String nom;
    private String prenom;
    private Date date_emb;
    private double salaire;

    // Constructors
    public Employee() {}

    public Employee(int id, String nom, String prenom, Date date_emb, double salaire) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.date_emb = date_emb;
        this.salaire = salaire;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public Date getDate_emb() {
        return date_emb;
    }

    public void setDate_emb(Date date_emb) {
        this.date_emb = date_emb;
    }

    public double getSalaire() {
        return salaire;
    }

    public void setSalaire(double salaire) {
        this.salaire = salaire;
    }
}
