package com.taskflow;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        TaskFlow taskflow = new TaskFlow();

        ChefDeProjet mike = new ChefDeProjet("Mike", "mike@gmail.com");
        Developpeur eric = new Developpeur("Eric", "eric@gmail.com");
        Developpeur sami = new Developpeur("Sami", "sami@gmail.com");
        taskflow.ajouterMembre(mike);
        taskflow.ajouterMembre(eric);
        taskflow.ajouterMembre(sami);

        // Le chef crée un projet et y ajoute 4 tâches
        Projet site = taskflow.creerProjet(mike, "Site vitrine");
        Tache t1 = new Tache("Page d'accueil", Priorite.HAUTE, LocalDate.of(2026, 12, 20));
        Tache t2 = new Tache("Formulaire de contact", Priorite.BASSE, LocalDate.of(2026, 12, 22));
        Tache t3 = new Tache("Connexion", Priorite.URGENTE, LocalDate.of(2026, 12, 18));
        Tache t4 = new Tache("Pied de page", Priorite.BASSE, LocalDate.of(2026, 12, 30));
        taskflow.ajouterTache(site, t1);
        taskflow.ajouterTache(site, t2);
        taskflow.ajouterTache(site, t3);
        taskflow.ajouterTache(site, t4);

        // Le chef assigne 3 tâches à Eric
        taskflow.assigner(mike, t1, eric);
        taskflow.assigner(mike, t2, eric);
        taskflow.assigner(mike, t3, eric);

        System.out.println("--- Tâches en cours d'Eric ---");
        for (Tache tache : taskflow.tacheNonTermineeDe(eric)) {
            System.out.println(tache);
        }
        // Attendu : les tâches 1, 2 et 3, assignées à Eric

        System.out.println("\n--- Cas d'erreur ---");
        try {
            taskflow.ajouterMembre(new Developpeur("Faux Eric", "eric@gmail.com"));   // email déjà pris
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        try {
            taskflow.creerProjet(eric, "Projet pirate");          // un développeur ne peut pas créer de projet
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        try {
            taskflow.assigner(mike, t4, eric);                    // Eric a déjà 3 tâches en cours
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        try {
            taskflow.assigner(eric, t4, sami);                    // un développeur ne peut pas assigner
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }
        try {
            taskflow.ajouterTache(new Projet("Fantôme"), t4);     // projet jamais créé
        } catch (IllegalArgumentException e) {
            System.out.println("Erreur : " + e.getMessage());
        }

        // Une fois une tâche terminée, Eric peut en recevoir une nouvelle
        System.out.println("\n--- Après avoir terminé une tâche ---");
        t1.demarrer();
        t1.terminer();
        taskflow.assigner(mike, t4, eric);
        System.out.println("Tâches en cours d'Eric : " + taskflow.tacheNonTermineeDe(eric).size());   // 3
        System.out.println(t4);                                                                        // assignée à Eric
    }
}