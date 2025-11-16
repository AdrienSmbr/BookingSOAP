package org.tp.soap.bookingserver.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
public class Hotel {
    /* ATTRIBUTES */
    @Id
    @GeneratedValue()
    private UUID id;
    private String name;
    private String address;
    private String postalCode;
    private String city;
    private String country;
    private String gpsPoint;
    private int stars;

    @OneToMany(mappedBy = "hotel")
    private List<Room> rooms = new ArrayList<Room>();

    /* CONSTRUCTORS */
    public Hotel() {

    }

    public Hotel(String name, String address, String postalCode, String country, String gpsPoint, int stars,String city) {
        this.name = name;
        this.address = address;
        this.postalCode = postalCode;
        this.country = country;
        this.gpsPoint = gpsPoint;
        this.stars = stars;
        this.city = city;
    }
    /* METHODS */

    public void setId(UUID id) {
        this.id = id;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getaddress() {
        return address;
    }

    public void setaddress(String address) {
        this.address = address;
    }

    public String getPostalCode() {
        return postalCode;
    }

    public void setPostalCode(String postalCode) {
        this.postalCode = postalCode;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getGpsPoint() {
        return gpsPoint;
    }

    public void setGpsPoint(String gpsPoint) {
        this.gpsPoint = gpsPoint;
    }

    public int getStars() {
        return stars;
    }

    public void setStars(int stars) {
        this.stars = stars;
    }

    public List<Room> getRooms() {
        return rooms;
    }

    public void setRooms(List<Room> rooms) {
        this.rooms = rooms;
    }

    public void addRoom(Room room) {
        this.rooms.add(room);
    }
}