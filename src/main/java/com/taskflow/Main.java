package com.taskflow;


import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

    ChefDeProjet chef = new ChefDeProjet("mike","mikeàgmail.com");
    Developpeur dev = new Developpeur("Eric","eric@gmail.com");
    Tache test = new Tache("Dev",Priorite.URGENTE, LocalDate.of(2026,12,1));

    System.out.println(test.toString());
    test.demarrer();
    System.out.println(test.toString());
    System.out.println(test.estEnRetard(LocalDate.of(2026,12,16)));




    }
}