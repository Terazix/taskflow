package com.taskflow;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;

public class TaskFlow {

    public static final int MAX_TACHES_EN_COURS = 3;

    private ArrayList<Membre> listemembre = new ArrayList<>();
    private ArrayList<Projet> listeprojet = new ArrayList<>();
    private HashMap<Projet,ArrayList<Tache>> tachedeprojet = new HashMap<>();

    public void ajouterMembre(Membre membre){

        for(Membre membres : listemembre){
            if(membres.getEmail().equals(membre.getEmail())){
                throw new IllegalArgumentException("Email deja utilisé");
            }
        }
        listemembre.add(membre);
    }

    public Projet creerProjet(Membre createur, String nom){
        if(!listemembre.contains(createur)){
            throw new IllegalArgumentException("Createur pas enregistré");
        }

        if(!createur.peutAssignerDesTaches()){
            throw new IllegalArgumentException("Vous n'avez pas le droit de creer un projet");
        }

        Projet project = new Projet(nom);
        listeprojet.add(project);
        tachedeprojet.put(project,new ArrayList<>());

       return project;
    }

    public void ajouterTache(Projet projet,Tache tache){
        if(!listeprojet.contains(projet)){
            throw new IllegalArgumentException("Projet inexistant");
        }else{
            tachedeprojet.get(projet).add(tache);
        }
    }

    public void assigner(Membre chef,Tache tache,Membre membre){
       if(!listemembre.contains(chef)){
           throw new IllegalArgumentException("Le chef n'est pas enregistré");
       }

        if(!chef.peutAssignerDesTaches()){
            throw new IllegalArgumentException("Vous ne pouvez pas");
        }

        if(!listemembre.contains(membre)){
            throw new IllegalArgumentException("Le membre n'est pas enregistre");
        }

        if(tacheNonTermineeDe(membre).size() >= MAX_TACHES_EN_COURS){
            throw new IllegalArgumentException("Nombre de tache max deja atteint");
        }

        tache.setMembreassigne(membre);

    }

    public ArrayList<Tache> tacheNonTermineeDe(Membre membre){
        ArrayList<Tache> resultat = new ArrayList<>();

        for(ArrayList<Tache> taches : tachedeprojet.values()){

            for(Tache tache : taches){

                if(tache.getMembreassigne() == membre && tache.getStatut() != Statut.TERMINEE){
                    resultat.add(tache);
                }
            }
        }

        return resultat;

    }

    public ArrayList<Tache> tacheDe(Membre membre){
        ArrayList<Tache> resultat = new ArrayList<>();

        for(ArrayList<Tache> taches : tachedeprojet.values()){
            for(Tache tache : taches){
                if(tache.getMembreassigne() == membre){
                    resultat.add(tache);
                }
            }
        }

        return resultat;
    }

    public ArrayList<Tache> tachesParStatut(Projet projet,Statut statut){
        if(!listeprojet.contains(projet)){
            throw new IllegalArgumentException("Le projet n'existe pas");
        }

        ArrayList<Tache> resultat = new ArrayList<>();

        for(Tache tache : tachedeprojet.get(projet)){
            if(tache.getStatut() == statut){
                resultat.add(tache);
            }
        }

        return resultat;
    }

    public double avancement(Projet projet) {
        if (!listeprojet.contains(projet)) {
            throw new IllegalArgumentException("Le projet n'existe pas");
        }

        ArrayList<Tache> taches = tachedeprojet.get(projet);
        if (taches.isEmpty()) {
            return 0;
        }

        int terminees = 0;
        for (Tache tache : taches) {
            if (tache.getStatut() == Statut.TERMINEE) {
                terminees++;
            }
        }

        return (double) terminees / taches.size() * 100;
    }

    public ArrayList<Tache> tachesEnRetard(LocalDate aujourdhui){
        ArrayList<Tache> resultat = new ArrayList<>();

        for(Projet projet : listeprojet){
            for (Tache tache : tachedeprojet.get(projet)){
                if(tache.estEnRetard(aujourdhui)){
                    resultat.add(tache);
                }
            }
        }

        return resultat;
    }

    public Membre membreLePlusCharge() {
        Membre plusCharge = null;
        int maxTaches = 0;

        for (Membre membre : listemembre) {
            int nbTaches = tacheNonTermineeDe(membre).size();
            if (nbTaches > maxTaches) {
                maxTaches = nbTaches;
                plusCharge = membre;
            }
        }

        return plusCharge;
    }


}
