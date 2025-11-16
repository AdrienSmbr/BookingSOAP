package org.tp.soap.bookingserver.model;

import java.util.Date;
import java.util.UUID;

public class BookingModel {

    private UUID id;
    private Date dateMin;
    private Date dateMax;
    private int nbUser;
    private UUID roomId;
    private int roomNumber;
    private String hotelName;
    private String hotelAddress;

    public BookingModel() {
    }

    public BookingModel(Booking realBooking) {
        this.id = realBooking.getId();
        this.dateMin = realBooking.getDateMin();
        this.dateMax = realBooking.getDateMax();
        this.nbUser = realBooking.getNbUser();

        if (realBooking.getRoom() != null) {
            this.roomId = realBooking.getRoom().getId();
            this.roomNumber = realBooking.getRoom().getNumber();
            if (realBooking.getRoom().getHotel() != null) {
                this.hotelName = realBooking.getRoom().getHotel().getName();
                this.hotelAddress = realBooking.getRoom().getHotel().getaddress();
            }
        }
    }

    public String getHotelAddress() {
        return hotelAddress;
    }

    public void setHotelAddress(String hotelAddress) {
        this.hotelAddress = hotelAddress;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public Date getDateMin() {
        return dateMin;
    }

    public void setDateMin(Date dateMin) {
        this.dateMin = dateMin;
    }

    public Date getDateMax() {
        return dateMax;
    }

    public void setDateMax(Date dateMax) {
        this.dateMax = dateMax;
    }

    public int getNbUser() {
        return nbUser;
    }

    public void setNbUser(int nbUser) {
        this.nbUser = nbUser;
    }

    public UUID getRoomId() {
        return roomId;
    }

    public void setRoomId(UUID roomId) {
        this.roomId = roomId;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getHotelName() {
        return hotelName;
    }

    public void setHotelName(String hotelName) {
        this.hotelName = hotelName;
    }
}