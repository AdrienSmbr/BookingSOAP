package org.tp.soap.bookingserver.model;


import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Entity
public class Room {
    /* ATTRIBUTES */
    @Id
    @GeneratedValue()
    private UUID id;
    private int number;
    private double price;
    private int nbMaxUser;

    private String urlImage;

    @OneToMany(mappedBy = "room")
    private List<Booking> bookings = new ArrayList<>();
    private boolean inactive;

    @ManyToOne
    @JoinColumn(name = "hotelId") // Crée la colonne "hotel_id" dans la table Room
    private Hotel hotel;

    /* CONSTRUCTORS */
    public Room() {

    }

    public Room(int number, double price, int nbMaxUser, boolean inactive) {
        this.number = number;
        this.price = price;
        this.nbMaxUser = nbMaxUser;
        this.inactive = inactive;
    }
    /* METHODS */

    public String getUrlImage() {
        return urlImage;
    }

    public void setUrlImage(String urlImage) {
        this.urlImage = urlImage;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Hotel getHotel() {
        return hotel;
    }

    public void setHotel(Hotel hotel) {
        this.hotel = hotel;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setNbMaxUser(int nbMaxUser) {
        this.nbMaxUser = nbMaxUser;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    public void setInactive(boolean inactive) {
        this.inactive = inactive;
    }

    public UUID getId() {
        return id;
    }

    public int getNumber() {
        return number;
    }

    public double getPrice() {
        return price;
    }

    public int getNbMaxUser() {
        return nbMaxUser;
    }

    public List<Booking> getBookings() {
        return bookings;
    }


    public boolean isInactive() {
        return inactive;
    }

    public boolean isAvailable(Date requestedStartDate, Date requestedEndDate) {
        if (this.inactive) {
            return false;
        }
        if (requestedEndDate.before(requestedStartDate)) {
            return false;
        }

        for (Booking existingBooking : this.bookings) {

            long reqStart = requestedStartDate.getTime();
            long reqEnd = requestedEndDate.getTime();
            long existStart = existingBooking.getDateMin().getTime();
            long existEnd = existingBooking.getDateMax().getTime();

            boolean overlap = (reqStart <= existEnd) && (reqEnd >= existStart);

            if (overlap) {
                return false;
            }
        }

        return true;
    }

    public void addBookingToHistory(Booking booking) {
        this.bookings.add(booking);
    }
}