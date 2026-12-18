# TaskFlow

Application Java de gestion de projets et de tâches pour une petite équipe de développement : création de projets, assignation des tâches, suivi de l'avancement et détection des retards.

Projet personnel réalisé pour consolider mes bases en Java et en programmation orientée objet. Il évoluera par étapes vers une API REST avec Spring Boot.

## Fonctionnalités

- Gestion des membres de l'équipe : chefs de projet et développeurs
- Création de projets et ajout de tâches (titre, priorité, échéance)
- Assignation des tâches aux membres
- Cycle de vie d'une tâche : à faire → en cours → terminée
- Tableau de bord :
  - tâches d'un membre
  - tâches d'un projet selon leur statut
  - avancement d'un projet en pourcentage
  - tâches en retard
  - membre le plus chargé

## Règles métier

- Deux membres ne peuvent pas avoir le même email.
- Seul un chef de projet peut créer un projet et assigner des tâches.
- Un membre ne peut pas avoir plus de 3 tâches en cours en même temps.
- Une tâche doit être démarrée avant d'être terminée.
- Une tâche est en retard si son échéance est dépassée et qu'elle n'est pas terminée.

Toute opération impossible est refusée avec une exception explicite.

## Architecture

```
src/main/java/com/taskflow/
├── Main.java            Scénario de démonstration
├── TaskFlow.java        Logique métier : membres, projets, tâches, règles
├── Membre.java          Classe abstraite d'un membre de l'équipe
├── ChefDeProjet.java    Membre autorisé à créer des projets et assigner des tâches
├── Developpeur.java     Membre qui réalise les tâches
├── Projet.java          Projet regroupant des tâches
├── Tache.java           Tâche avec numéro, priorité, statut, échéance et membre assigné
├── Statut.java          Enum : A_FAIRE, EN_COURS, TERMINEE
└── Priorite.java        Enum : BASSE, NORMALE, HAUTE, URGENTE
```

## Choix techniques

- **Héritage et polymorphisme** : `Membre` est une classe abstraite. La méthode `peutAssignerDesTaches()` est redéfinie par chaque rôle, ce qui évite de tester le type des objets.
- **Collections** : les tâches sont rangées par projet dans une `HashMap<Projet, ArrayList<Tache>>`.
- **Enums** pour les statuts et les priorités, afin de limiter les valeurs possibles.
- **Exceptions** : `IllegalArgumentException` pour une demande invalide, `IllegalStateException` pour une action impossible dans l'état actuel d'une tâche.
- **Dates** avec `LocalDate`. La date du jour est passée en paramètre de `estEnRetard()`, ce qui rend la méthode facile à tester.
- **Numérotation automatique** des tâches grâce à un compteur `static`.

## Lancer le projet

Prérequis : un JDK récent (version indiquée dans le `pom.xml`) et Maven, ou IntelliJ IDEA.

Avec IntelliJ : ouvrir le projet, puis lancer la classe `Main`.

En ligne de commande :

```bash
mvn compile
java -cp target/classes com.taskflow.Main
```

Le scénario de démonstration crée une équipe et deux projets, assigne et fait avancer des tâches, affiche le tableau de bord, puis montre chaque règle métier en action.

## Évolutions prévues

- [x] V1 : application console en Java
- [ ] Tests unitaires avec JUnit
- [ ] Persistance des données dans une base SQL
- [ ] API REST avec Spring Boot

## Auteur

Eric Nunes : [terazix.github.io](https://terazix.github.io)