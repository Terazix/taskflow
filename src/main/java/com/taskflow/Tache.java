package com.taskflow;

import java.time.LocalDate;

public class Tache {

    private static int compteur = 0;
    private int numero;
    private String titre;
    private Priorite priorite;
    private Statut statut = Statut.A_FAIRE;
    private LocalDate echeance;
    private Membre membreassigne = null;

    public Tache(String titre,Priorite priorite,LocalDate echeance){
        this.titre = titre;
        this.priorite = priorite;
        this.echeance = echeance;
        compteur++;
        this.numero = compteur;
    }

    public String getTitre() {
        return titre;
    }

    public static int getCompteur() {
        return compteur;
    }

    public LocalDate getEcheance() {
        return echeance;
    }

    public Membre getMembreassigne() {
        return membreassigne;
    }

    public Priorite getPriorite() {
        return priorite;
    }

    public Statut getStatut() {
        return statut;
    }

    public void setMembreassigne(Membre membreassigne) {
        this.membreassigne = membreassigne;
    }

    public void demarrer(){
       if(statut != Statut.A_FAIRE){
           throw new IllegalStateException("La tache est deja en cours");
       }else{
           statut = Statut.EN_COURS;
       }
    }

    public void terminer(){
        if(statut != Statut.EN_COURS){
            throw new IllegalStateException("Tache deja terminee");
        }else {
            statut = Statut.TERMINEE;
        }
    }

    public boolean estEnRetard(LocalDate aujourdhui){
        if(echeance.isBefore(aujourdhui) && statut != Statut.TERMINEE){
            return true;
        }else {
            return false;
        }
    }

    @Override
    public String toString() {
        String assigne;
        if (membreassigne == null) {
            assigne = "non assignée";
        } else {
            assigne = membreassigne.getNom();
        }
        return "#" + numero + " " + titre + " [" + priorite + "] - " + statut + " - échéance " + echeance + " - " + assigne;

    }
}
