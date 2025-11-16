package org.tp.soap.agencyserver.service;

import org.springframework.stereotype.Service;
import org.tp.soap.agencyserver.client.*;

import javax.xml.datatype.DatatypeFactory;
import javax.xml.datatype.XMLGregorianCalendar;
import java.util.GregorianCalendar;

import java.net.URL;
import java.util.Collections;
import java.util.List;
import java.util.Date;
import java.util.UUID;

@Service
public class HotelClientService {

    private IHotelService soapProxy;
    private final String WSDL_URL = "http://localhost:8082/hotelservice?wsdl";

    // L'outil de conversion pour les dates
    private DatatypeFactory datatypeFactory;

    public HotelClientService() {
        try {
            System.out.println("Initialisation du client SOAP : connexion à " + WSDL_URL);

            URL wsdlUrl = new URL(WSDL_URL);
            HotelServiceImplService serviceLocator = new HotelServiceImplService(wsdlUrl);
            this.soapProxy = serviceLocator.getHotelServiceImplPort();

            this.datatypeFactory = DatatypeFactory.newInstance();

            System.out.println("Client SOAP initialisé avec succès.");

        } catch (Exception e) {
            System.err.println("ERREUR : Impossible d'initialiser le client SOAP.");
            e.printStackTrace();
            throw new RuntimeException("Échec d'initialisation du client SOAP", e);
        }
    }

    public CustomerModel getCustomer(String customerMail, String customerPassword) {
        if (this.soapProxy == null) {
            System.err.println("Erreur : Le proxy SOAP n'est pas initialisé.");
            return null;
        }
        try {

            return soapProxy.getCustomer(customerMail, customerPassword);

        } catch (Exception e) {
            System.err.println("Erreur lors de l'appel SOAP à getCustomer :");
            e.printStackTrace();
            return null;
        }
    }

    public String createCustomer(String customerName, String customerFirstName, String address, String number, String customerMail, String customerPassword) {
        if (this.soapProxy == null) {
            System.err.println("Erreur : Le proxy SOAP n'est pas initialisé.");
            return null;
        }
        try {
            return soapProxy.createCustomer(customerName, customerFirstName, address, number, customerMail, customerPassword);

        } catch (Exception e) {
            System.err.println("Erreur lors de l'appel SOAP à createCustomer :");
            e.printStackTrace();
            return null;
        }
    }


    public String getAgency(String agencyLogin, String agencyPassword) {
        if (this.soapProxy == null) {
            System.err.println("Erreur : Le proxy SOAP n'est pas initialisé.");
            return null;
        }
        try {

            return soapProxy.getAgency(agencyLogin, agencyPassword).toString();

        } catch (Exception e) {
            System.err.println("Erreur lors de l'appel SOAP à getAgency :");
            e.printStackTrace();
            return null;
        }
    }


    public List<Offer> getAvailableOffers(UUID agencyId, String city, double priceMin, double priceMax, int nbBeds, Date startDate, Date endDate, int stars) {
        if (this.soapProxy == null) {
            System.err.println("Erreur : Le proxy SOAP n'est pas initialisé.");
            return Collections.emptyList();
        }

        try {
            //Convertir les dates
            XMLGregorianCalendar xmlStartDate = convertToXMLGregorianCalendar(startDate);
            XMLGregorianCalendar xmlEndDate = convertToXMLGregorianCalendar(endDate);

            return soapProxy.getOffers(agencyId.toString(), city, priceMin, priceMax, nbBeds, xmlStartDate, xmlEndDate, stars);

        } catch (Exception e) {
            System.err.println("Erreur lors de l'appel SOAP à getOffers :");
            e.printStackTrace();
            return Collections.emptyList();
        }
    }


    public boolean makeReservation(UUID roomId, Date startDate, Date endDate, UUID customerId, int nbUser, String paymentDetails) {
        if (this.soapProxy == null) {
            System.err.println("Erreur : Le proxy SOAP n'est pas initialisé.");
            return false;
        }

        try {
            //Convertir les dates
            XMLGregorianCalendar xmlStartDate = convertToXMLGregorianCalendar(startDate);
            XMLGregorianCalendar xmlEndDate = convertToXMLGregorianCalendar(endDate);

            return soapProxy.makeBooking(roomId.toString(), xmlStartDate, xmlEndDate, customerId.toString(), nbUser, paymentDetails);

        } catch (Exception e) {
            System.err.println("Erreur lors de l'appel SOAP à makeReservation :");
            e.printStackTrace();
            return false;
        }
    }

    public boolean deleteBooking(UUID bookingId, UUID customerId) {
        if (this.soapProxy == null) {
            System.err.println("Erreur : Le proxy SOAP n'est pas initialisé.");
            return false;
        }

        try {
            return soapProxy.deleteBooking(bookingId.toString(), customerId.toString());

        } catch (Exception e) {
            System.err.println("Erreur lors de l'appel SOAP à deleteBooking :");
            e.printStackTrace();
            return false;
        }
    }

    public List<BookingModel> getMyBookings(UUID customerId) {
        if (this.soapProxy == null) {
            System.err.println("Erreur : Le proxy SOAP n'est pas initialisé.");
            return Collections.emptyList();
        }

        try {
            return soapProxy.getMyBookings(customerId.toString());

        } catch (Exception e) {
            System.err.println("Erreur lors de l'appel SOAP à getMyBookings :");
            e.printStackTrace();
            return Collections.emptyList();
        }
    }


    private XMLGregorianCalendar convertToXMLGregorianCalendar(Date date) {
        if (date == null) {
            return null;
        }
        GregorianCalendar gCalendar = new GregorianCalendar();
        gCalendar.setTime(date);
        return datatypeFactory.newXMLGregorianCalendar(gCalendar);
    }
}