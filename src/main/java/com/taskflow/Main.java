package com.taskflow;


public class Main {
    public static void main(String[] args) {

    ChefDeProjet chef = new ChefDeProjet("mike","mikeàgmail.com");
    Developpeur dev = new Developpeur("Eric","eric@gmail.com");

    System.out.println(chef.toString() + chef.peutAssignerDesTaches());
    System.out.println(dev.toString() + dev.peutAssignerDesTaches());

    }
}