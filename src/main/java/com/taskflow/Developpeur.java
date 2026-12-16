package com.taskflow;

public class Developpeur extends Membre {

    public Developpeur(String nom,String email){
        super(nom,email);
    }


    @Override
    public boolean peutAssignerDesTaches() {
        return false;
    }

    @Override
    public String toString() {
        return super.toString() + " - Developpeur ";
    }
}
