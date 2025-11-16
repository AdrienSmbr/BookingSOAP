package org.tp.soap.bookingserver.model;


import java.util.UUID;

public class Offer {
    /* ATTRIBUTES */

    private UUID id;
    private String hotelName;
    private int roomNumber;
    private int nbBeds;
    private double price;
    private String availableDate;
    private int stars;
    private String imageUrl;
    private String hotelAddress;
    private String hotelCountry;


    /* CONSTRUCTORS */
    public Offer() {

    }

    public Offer(UUID id, String hotelName, int nbBeds, double price, String availableDate, String imageUrl, int roomNumber, int stars, String hotelAddress,String hotelCountry) {
        this.id = id;
        this.hotelName = hotelName;
        this.nbBeds = nbBeds;
        this.price = price;
        this.availableDate = availableDate;
        this.imageUrl = imageUrl;
        this.roomNumber = roomNumber;
        this.stars = stars;
        this.hotelAddress = hotelAddress;
        this.hotelCountry = hotelCountry;
    }

    /* METHODS */

    public String getHotelCountry() {
        return hotelCountry;
    }

    public void setHotelCountry(String hotelCountry) {
        this.hotelCountry = hotelCountry;
    }

    public String getHotelAddress() {
        return hotelAddress;
    }

    public void setHotelAddress(String hotelAddress) {
        this.hotelAddress = hotelAddress;
    }

    public int getStars() {
        return stars;
    }

    public void setStars(int stars) {
        this.stars = stars;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }

    public String getHotelName() {
        return hotelName;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public void setHotelName(String hotelName) {
        this.hotelName = hotelName;
    }

    public UUID getId() {
        return id;
    }

    public int getNbBeds() {
        return nbBeds;
    }

    public void setNbBeds(int nbBeds) {
        this.nbBeds = nbBeds;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public String getAvailableDate() {
        return availableDate;
    }

    public void setAvailableDate(String availableDate) {
        this.availableDate = availableDate;
    }
}