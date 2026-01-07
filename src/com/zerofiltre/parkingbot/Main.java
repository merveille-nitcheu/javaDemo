package com.zerofiltre.parkingbot;

public class Main {

/**
 * ceci est la fonction principale du programme Java
 * @param args permet de passer des paramètres en ligne de commande
 */
    public static void main(String[] args) {
        getWelcomeMessage(args);
    
    }

    private static void getWelcomeMessage(String[] args) {
        String welcomeMessage = "Hello " + args[0] + " Bienvenue au ParkingBot !\n" ;
        System.out.println(welcomeMessage) ;

    }
}
