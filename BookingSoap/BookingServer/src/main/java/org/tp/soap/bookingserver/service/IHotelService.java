package org.tp.soap.bookingserver.service;


import jakarta.jws.WebMethod;
import jakarta.jws.WebService;
import org.tp.soap.bookingserver.model.*;


import java.util.Date;
import java.util.List;
import java.util.UUID;

@WebService
public interface IHotelService {
    /* METHODS */
    @WebMethod
    CustomerModel getCustomer(String customerMail, String customerPassword);

    @WebMethod
    String createCustomer(String customerName, String customerFirstName, String address, String number, String customerMail, String customerPassword);

    @WebMethod
    UUID getAgency(String agencyLogin, String agencyPassword);

    @WebMethod
    List<Offer> getOffers(UUID agencyId,String city,double priceMin, double priceMax, int nbBeds, Date startDate, Date endDate, int stars);

    @WebMethod
    boolean makeBooking(UUID offerId, Date startDate, Date endDate, UUID customerId, int nbUser, String paymentDetails);

    @WebMethod
    boolean deleteBooking(UUID bookingId, UUID customerId);

    @WebMethod
    List<BookingModel> getMyBookings(UUID customerId);
}