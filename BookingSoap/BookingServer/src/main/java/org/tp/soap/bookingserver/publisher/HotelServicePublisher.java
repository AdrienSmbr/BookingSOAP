package org.tp.soap.bookingserver.publisher;

import jakarta.xml.ws.Endpoint;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Configuration;
import org.tp.soap.bookingserver.service.HotelServiceImpl;


@Configuration
public class HotelServicePublisher implements CommandLineRunner {
    private static final String SERVICE_URI =
            "http://localhost:8082/hotelservice";

    @Autowired
    private HotelServiceImpl hotelServiceImpl;

    @Override
    public void run(String... args) throws Exception {
        Endpoint.publish(SERVICE_URI, hotelServiceImpl);
        System.err.println("Web Service successfully published at: " + SERVICE_URI);
        System.err.println("Server ready!");
    }
}