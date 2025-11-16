package org.tp.soap.bookingserver.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
public class Customer {
    /* ATTRIBUTES */
    @Id
    @GeneratedValue()
    private UUID id;

    private String name;
    private String firstName;
    private String address;
    private String password;
    private String number;
    private String email;


    @OneToMany(mappedBy = "customer")
    private List<Booking> bookings = new ArrayList<>();

    /* CONSTRUCTORS */

    public Customer() {
    }

    public Customer(String name, String firstName, String address, String number, String email, String password) {
        this.name = name;
        this.firstName = firstName;
        this.address = address;
        this.number = number;
        this.email = email;
        this.password = password;
    }

    /* METHODS */

    public List<Booking> getBookings() {
        return bookings;
    }

    public void setBookings(List<Booking> bookings) {
        this.bookings = bookings;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public UUID getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getAddress() {
        return address;
    }

    public String getNumber() {
        return number;
    }

    public String getEmail() {
        return email;
    }

    @Override
    public String toString() {
        return "Client{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", firstName='" + firstName + '\'' +
                '}';
    }

    public void addBooking(Booking booking) {
        this.bookings.add(booking);
    }
}