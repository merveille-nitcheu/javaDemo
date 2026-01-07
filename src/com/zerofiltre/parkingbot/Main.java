package com.zerofiltre.parkingbot;
import com.zerofiltre.parkingbot.Model.Ticket;
import com.zerofiltre.parkingbot.Model.Vehicule;
import com.zerofiltre.parkingbot.Service.ParkingService;
import com.zerofiltre.parkingbot.Service.Service ;


public class Main {

/**
 * ceci est la fonction principale du programme Java
 * @param args permet de passer des paramètres en ligne de commande
 */

    static Service parkingService = new Service() ;
    static String completion = "Monsieur" ;

    public static void main(String[] args) {
        processVehicule();
    
    }

    private static void processVehicule() {
        Vehicule vehicule = new Vehicule() ;
        vehicule.setRegistrationNumber("AB-123-CD") ;
        vehicule.setCategory("Camion") ;
        ParkingService parkingService = new ParkingService() ;
        Ticket ticket = parkingService.processIncomingVehicule(vehicule) ;
        System.out.println(ticket) ;
    }

    // private static void getWelcomeMessage() {
    //     String welcomeMessage = "Hello " + completion + " Bienvenue au ParkingBot !\n" ;
    //     String service = parkingService.service ;
    //     String service2 = parkingService.service2 ;
    //     String service3 = parkingService.service3 ;
    //     System.out.println(welcomeMessage + service + "\n" + service2 + "\n" + service3) ;

    // }
}
