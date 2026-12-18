package com.taskflow;

import java.time.LocalDate;

public class Main {

    public static void main(String[] args) {
        TaskFlow taskflow = new TaskFlow();
        LocalDate aujourdhui = LocalDate.of(2026, 12, 18);

        section("1. Création de l'équipe");
        ChefDeProjet mike = new ChefDeProjet("Mike", "mike@gmail.com");
        Developpeur eric = new Developpeur("Eric", "eric@gmail.com");
        Developpeur sami = new Developpeur("Sami", "sami@gmail.com");
        Developpeur julie = new Developpeur("Julie", "julie@gmail.com");
        taskflow.ajouterMembre(mike);
        taskflow.ajouterMembre(eric);
        taskflow.ajouterMembre(sami);
        taskflow.ajouterMembre(julie);
        System.out.println(mike);
        System.out.println(eric);
        System.out.println(sami);
        System.out.println(julie);

        section("2. Création des projets et des tâches");
        Projet site = taskflow.creerProjet(mike, "Site vitrine");
        Tache accueil = new Tache("Page d'accueil", Priorite.HAUTE, LocalDate.of(2026, 12, 20));
        Tache contact = new Tache("Formulaire de contact", Priorite.NORMALE, LocalDate.of(2026, 12, 22));
        Tache connexion = new Tache("Connexion", Priorite.URGENTE, LocalDate.of(2026, 12, 15));
        Tache piedDePage = new Tache("Pied de page", Priorite.BASSE, LocalDate.of(2026, 12, 30));
        taskflow.ajouterTache(site, accueil);
        taskflow.ajouterTache(site, contact);
        taskflow.ajouterTache(site, connexion);
        taskflow.ajouterTache(site, piedDePage);

        Projet appli = taskflow.creerProjet(mike, "Application mobile");
        Tache maquettes = new Tache("Maquettes", Priorite.HAUTE, LocalDate.of(2026, 12, 10));
        Tache api = new Tache("API REST", Priorite.URGENTE, LocalDate.of(2026, 12, 28));
        Tache tests = new Tache("Tests", Priorite.BASSE, LocalDate.of(2027, 1, 5));
        taskflow.ajouterTache(appli, maquettes);
        taskflow.ajouterTache(appli, api);
        taskflow.ajouterTache(appli, tests);

        System.out.println("Projets créés : " + site + ", " + appli);

        section("3. Assignation des tâches");
        taskflow.assigner(mike, accueil, eric);
        taskflow.assigner(mike, connexion, eric);
        taskflow.assigner(mike, api, eric);
        taskflow.assigner(mike, contact, sami);
        taskflow.assigner(mike, maquettes, sami);
        taskflow.assigner(mike, piedDePage, julie);
        taskflow.assigner(mike, tests, julie);
        System.out.println("Toutes les tâches sont assignées.");

        section("4. Avancement du travail");
        accueil.demarrer();
        accueil.terminer();
        connexion.demarrer();
        maquettes.demarrer();
        maquettes.terminer();
        contact.demarrer();
        System.out.println("Terminées : " + accueil.getTitre() + ", " + maquettes.getTitre());
        System.out.println("En cours : " + connexion.getTitre() + ", " + contact.getTitre());

        section("5. Tableau de bord au " + aujourdhui);
        for (Membre membre : new Membre[]{eric, sami, julie}) {
            System.out.println("Tâches de " + membre.getNom() + " :");
            for (Tache tache : taskflow.tacheDe(membre)) {
                System.out.println("   " + tache);
            }
        }

        System.out.println("\n" + site + ", tâches en cours :");
        for (Tache tache : taskflow.tachesParStatut(site, Statut.EN_COURS)) {
            System.out.println("   " + tache);
        }

        System.out.println("\nAvancement " + site + " : " + String.format("%.1f", taskflow.avancement(site)) + " %");
        System.out.println("Avancement " + appli + " : " + String.format("%.1f", taskflow.avancement(appli)) + " %");

        System.out.println("\nTâches en retard :");
        for (Tache tache : taskflow.tachesEnRetard(aujourdhui)) {
            System.out.println("   " + tache);
        }

        System.out.println("\nMembre le plus chargé : " + taskflow.membreLePlusCharge().getNom());

        section("6. Règles métier");
        try {
            taskflow.ajouterMembre(new Developpeur("Faux Eric", "eric@gmail.com"));
        } catch (IllegalArgumentException e) {
            System.out.println("Email en double -> " + e.getMessage());
        }

        try {
            taskflow.creerProjet(eric, "Projet perso");
        } catch (IllegalArgumentException e) {
            System.out.println("Développeur qui crée un projet -> " + e.getMessage());
        }

        try {
            taskflow.assigner(eric, piedDePage, sami);
        } catch (IllegalArgumentException e) {
            System.out.println("Développeur qui assigne -> " + e.getMessage());
        }

        try {
            taskflow.assigner(mike, piedDePage, new Developpeur("Inconnu", "inconnu@gmail.com"));
        } catch (IllegalArgumentException e) {
            System.out.println("Membre non enregistré -> " + e.getMessage());
        }

        Tache documentation = new Tache("Documentation", Priorite.NORMALE, LocalDate.of(2027, 1, 10));
        Tache deploiement = new Tache("Déploiement", Priorite.HAUTE, LocalDate.of(2027, 1, 15));
        taskflow.ajouterTache(appli, documentation);
        taskflow.ajouterTache(appli, deploiement);
        taskflow.assigner(mike, documentation, eric);
        try {
            taskflow.assigner(mike, deploiement, eric);
        } catch (IllegalArgumentException e) {
            System.out.println("Plus de " + TaskFlow.MAX_TACHES_EN_COURS + " tâches en cours -> " + e.getMessage());
        }

        try {
            taskflow.ajouterTache(new Projet("Fantôme"), deploiement);
        } catch (IllegalArgumentException e) {
            System.out.println("Projet inexistant -> " + e.getMessage());
        }

        try {
            piedDePage.terminer();
        } catch (IllegalStateException e) {
            System.out.println("Terminer une tâche pas démarrée -> " + e.getMessage());
        }

        try {
            accueil.demarrer();
        } catch (IllegalStateException e) {
            System.out.println("Redémarrer une tâche terminée -> " + e.getMessage());
        }
    }

    private static void section(String titre) {
        System.out.println("\n===== " + titre + " =====");
    }
}