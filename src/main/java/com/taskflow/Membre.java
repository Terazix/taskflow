package com.taskflow;

public abstract class Membre {

    private String nom;
    private String email;

    protected Membre(String nom,String email){
        this.nom = nom;
        this.email = email;
    }

    protected abstract boolean peutAssignerDesTaches();

    @Override
    public String toString() {
        return "Membre" + ' ' +
                "nom= " + nom + ' ' +
                ", email= " + email + ' ';
    }

    public String getEmail() {
        return email;
    }

    public String getNom() {
        return nom;
    }
}
