package org.tp.soap.bookingserver.model;


import jakarta.persistence.*;

import java.util.Date;
import java.util.UUID;

@Entity
public class Booking {
    /* ATTRIBUTES */
    @Id
    @GeneratedValue()
    private UUID id;

    @Temporal(TemporalType.DATE)
    private Date dateMin;
    @Temporal(TemporalType.DATE)
    private Date dateMax;

    @ManyToOne
    @JoinColumn(name = "customerId")
    private Customer customer;

    @ManyToOne
    @JoinColumn(name = "roomId")
    private Room room;

    private int nbUser;

    private String paymentInfo;


    /* CONSTRUCTORS */

    public Booking() {

    }

    public Booking(Date dateMin, Date dateMax, Customer customer, Room room, int nbUser) {
        this.dateMin = dateMin;
        this.dateMax = dateMax;
        this.customer = customer;
        this.room = room;
        this.nbUser = nbUser;
    }

    /* METHODS */

    public void setId(UUID id) {
        this.id = id;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public String getPaymentInfo() {
        return paymentInfo;
    }

    public void setPaymentInfo(String paymentInfo) {
        this.paymentInfo = paymentInfo;
    }

    public void setDateMin(Date dateMin) {
        this.dateMin = dateMin;
    }

    public void setDateMax(Date dateMax) {
        this.dateMax = dateMax;
    }

    public void setClient(Customer customer) {
        this.customer = customer;
    }

    public void setRoom(Room room) {
        this.room = room;
    }

    public void setNbUser(int nbUser) {
        this.nbUser = nbUser;
    }

    public UUID getId() {
        return id;
    }

    public Date getDateMin() {
        return dateMin;
    }

    public Date getDateMax() {
        return dateMax;
    }

    public Customer getCustomer() {
        return customer;
    }

    public Room getRoom() {
        return room;
    }

    public int getNbUser() {
        return nbUser;
    }
}