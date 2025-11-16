package org.tp.soap.bookingserver.service;

import jakarta.jws.WebService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.tp.soap.bookingserver.model.*;
import org.tp.soap.bookingserver.repository.*;


import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@Service
@WebService(endpointInterface =
        "org.tp.soap.bookingserver.service.IHotelService")
public class HotelServiceImpl implements IHotelService {

    /* ATTRIBUTES */
    @Autowired
    private AgencyRepository agencyRepository;

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    private HotelRepository hotelRepository;

    @Autowired
    private RoomRepository roomRepository;

    @Autowired
    private BookingRepository bookingRepository;

    @Autowired
    private PartnershipRepository partnershipRepository;


    /* METHODS */
    @Override
    public CustomerModel getCustomer(String customerMail, String customerPassword) {
        Customer customer = customerRepository.findByEmailAndPassword(customerMail, customerPassword);
        if (customer != null) {
            return new CustomerModel(customer);
        }
        return null;
    }

    @Override
    public String createCustomer(String customerName, String customerFirstName, String address, String number, String customerMail, String customerPassword) {
        return customerRepository.save(new Customer(customerName, customerFirstName, address, number, customerMail, customerPassword)).getId().toString();
    }

    @Override
    public UUID getAgency(String agencyLogin, String agencyPassword) {
        Agency agency = agencyRepository.findByLoginAndPassword(agencyLogin, agencyPassword);
        if (agency != null) {
            return agency.getId();
        }
        return null;
    }

    @Override
    public List<Offer> getOffers(UUID agencyId, String city, double priceMin, double priceMax, int nbBeds, Date startDate, Date endDate, int stars) {

        List<Offer> offers = new ArrayList<>();
        Agency authenticatedAgency = agencyRepository.findById(agencyId).orElse(null);

        if (authenticatedAgency == null) {
            return new ArrayList<>();
        }

        List<Partnership> partnerships = partnershipRepository.findByAgency(authenticatedAgency);
        for (Partnership partnership : partnerships) {
            Hotel hotelPartenaire = partnership.getHotel();
            List<Room> rooms = roomRepository.findByHotelAndFetchBookingsAndNbMaxUser(hotelPartenaire, nbBeds);
            for (Room room : rooms) {
                double discountedPrice = room.getPrice() * partnership.getAmount();
                if (room.isAvailable(startDate, endDate) && room.getNbMaxUser() >= nbBeds && hotelPartenaire.getStars() >= stars && hotelPartenaire.getCity().equals(city) && (discountedPrice >= priceMin && discountedPrice <= priceMax))
                {
                    String availableDate = "Du " + startDate.toString() + " au " + endDate.toString();
                    Offer offer = new Offer(room.getId(), hotelPartenaire.getName(), room.getNbMaxUser(), discountedPrice, availableDate, room.getUrlImage(), room.getNumber(), hotelPartenaire.getStars(), hotelPartenaire.getaddress(), hotelPartenaire.getCountry());
                    offers.add(offer);
                }
            }
        }

        return offers;
    }

    @Override
    public boolean makeBooking(UUID roomId, Date startDate, Date endDate, UUID customerId, int nbUser, String paymentDetails) {
        Room roomToBook = roomRepository.findByIdAndFetchBookings(roomId).orElse(null);
        Customer customer = customerRepository.findById(customerId).orElse(null);

        if (roomToBook == null || customer == null) {
            return false;
        }

        if (!roomToBook.isAvailable(startDate, endDate)) {
            return false;
        }

        Booking booking = new Booking(startDate, endDate, customer, roomToBook, nbUser);
        booking.setPaymentInfo(paymentDetails);
        bookingRepository.save(booking);
        return true;
    }

    @Override
    public boolean deleteBooking(UUID bookingId, UUID customerId) {
        Booking bookingToDelete = bookingRepository.findById(bookingId).orElse(null);
        if (bookingToDelete == null) {
            return false;
        }

        if (bookingToDelete.getCustomer().getId().equals(customerId)) {
            bookingRepository.delete(bookingToDelete);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public List<BookingModel> getMyBookings(UUID customerId) {

        Customer customer = customerRepository.findById(customerId).orElse(null);
        if (customer == null) {
            return new ArrayList<>();
        }

        List<Booking> realBookings = bookingRepository.findAllByCustomer(customer);

        List<BookingModel> cleanBookings = new ArrayList<>();
        for (Booking realBooking : realBookings) {
            cleanBookings.add(new BookingModel(realBooking));
        }

        return cleanBookings;
    }
}