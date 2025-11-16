package org.tp.soap.bookingserver.model;


import jakarta.persistence.*;

import java.util.UUID;

@Entity
public class Partnership {
    /* ATTRIBUTES */
    @Id
    @GeneratedValue()
    private UUID id;

    private double amount;
    @ManyToOne
    @JoinColumn(name = "hotelId")
    private Hotel hotel;
    @ManyToOne
    @JoinColumn(name = "agencyId")
    private Agency agency;


    /* CONSTRUCTORS */
    public Partnership() {

    }

    public Partnership(double amount, Hotel hotel, Agency agency) {
        this.amount = amount;
        this.hotel = hotel;
        this.agency = agency;
    }
    /* METHODS */

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public Hotel getHotel() {
        return hotel;
    }

    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }

    public Agency getAgency() {
        return agency;
    }

    public void setAgency(Agency agency) {
        this.agency = agency;
    }
}