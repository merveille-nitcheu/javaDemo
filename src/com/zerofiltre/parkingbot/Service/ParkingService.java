package com.zerofiltre.parkingbot.Service;

import com.zerofiltre.parkingbot.Model.Vehicule;

import java.util.Date;

import com.zerofiltre.parkingbot.Model.Ticket;

public class ParkingService {

    public Ticket processIncomingVehicule(Vehicule vehicule) {
        Ticket ticket = new Ticket();
        Date enteringTime = new Date();
        ticket.setEnteringTime(enteringTime);
        ticket.setVehicule(vehicule);
        return ticket;
    }

}
