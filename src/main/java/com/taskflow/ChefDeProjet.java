package com.taskflow;

public class ChefDeProjet extends Membre {


    public ChefDeProjet(String nom, String email) {
        super(nom, email);
    }

    @Override
    public boolean peutAssignerDesTaches() {
        return true;
    }

    @Override
    public String toString() {
        return super.toString() + " - Chef de projet ";
    }
}
