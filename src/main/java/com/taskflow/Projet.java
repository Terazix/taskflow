package com.taskflow;

public class Projet {

    private String nom;

    public Projet(String nom){
        this.nom = nom;
    }

    @Override
    public String toString() {
        return  nom;
    }
}
