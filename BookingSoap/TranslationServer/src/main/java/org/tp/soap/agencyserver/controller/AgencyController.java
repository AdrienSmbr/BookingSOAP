package org.tp.soap.agencyserver.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.tp.soap.agencyserver.client.*;
import org.tp.soap.agencyserver.service.HotelClientService;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // Permet à React (sur un autre port) de l'appeler
public class AgencyController {


    private final HotelClientService hotelClientService;

    @Autowired
    public AgencyController(HotelClientService hotelClientService) {
        this.hotelClientService = hotelClientService;
    }

    /**
     * Point d'entrée REST pour la RECHERCHE D'OFFRES.
     * React appellera : GET /api/offers?login=booking&pass=...&nbBeds=2&...
     */
    @GetMapping("/offers")
    public ResponseEntity<List<Offer>> searchOffers(
            @RequestParam UUID agencyId,
            @RequestParam String city,
            @RequestParam double priceMin,
            @RequestParam double priceMax,
            @RequestParam int nbBeds,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date startDate,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) Date endDate,
            @RequestParam int stars
    ) {
        List<Offer> offers = hotelClientService.getAvailableOffers(
                agencyId, city, priceMin, priceMax, nbBeds, startDate, endDate, stars
        );
        return ResponseEntity.ok(offers);
    }

    /**
     * Point d'entrée REST pour avoir les réservation d'un compte client.
     * React appellera : GET /api/getMyBookings?customerId=..
     */
    @GetMapping("/myBookings")
    public ResponseEntity<List<BookingModelDTO>> getMyBookings(
            @RequestParam UUID customerId
    ) {
        List<BookingModel> bookingModels = hotelClientService.getMyBookings(
                customerId
        );

        if (bookingModels == null) {
            return ResponseEntity.ok(null);
        }
        List<BookingModelDTO> bookingModelDTOS = new ArrayList<>();
        for (BookingModel bookingModel : bookingModels) {
            bookingModelDTOS.add(new BookingModelDTO(bookingModel));
        }
        return ResponseEntity.ok(bookingModelDTOS);
    }

    /**
     * Point d'entrée REST pour la RECHERCHE d'un compte client et de l'authentification.
     * React appellera : GET /api/customer?customerMail=adrien@test.com&customerPassword=...
     */
    @GetMapping("/customer")
    public ResponseEntity<CustomerProfileDTO> getCustomer(
            @RequestParam String customerMail,
            @RequestParam String customerPassword
    ) {
        CustomerModel soapCustomer = hotelClientService.getCustomer(
                customerMail, customerPassword
        );

        if (soapCustomer == null) {
            return ResponseEntity.status(401).body(null);
        }
        CustomerProfileDTO cleanProfile = new CustomerProfileDTO(soapCustomer);

        return ResponseEntity.ok(cleanProfile);
    }

    /**
     * Point d'entrée REST pour la RECHERCHE d'un compte client et de l'authentification.
     * React appellera : GET /api/agency?customerMail=adrien@test.com&customerPassword=...
     */
    @GetMapping("/agency")
    public ResponseEntity<String> getAgency(
            @RequestParam String agencyLogin,
            @RequestParam String agencyPassword

    ) {
        String reponse = hotelClientService.getAgency(
                agencyLogin, agencyPassword
        );

        if (reponse != null) {
            return ResponseEntity.ok(reponse);
        } else {
            return ResponseEntity.status(401).body(null);
        }
    }

    /**
     * Point d'entrée REST pour CRÉER un nouveau compte client.
     * React appellera : POST /api/customer/create
     * en envoyant un objet JSON dans le corps de la requête.
     */
    @PostMapping("/customer/create")
    public ResponseEntity<String> createCustomer(
            @RequestBody CreateCustomerRequest request
    ) {
        try {
            String newCustomerId = hotelClientService.createCustomer(
                    request.getName(),
                    request.getFirstName(),
                    request.getAddress(),
                    request.getNumber(),
                    request.getEmail(),
                    request.getPassword()
            );

            if (newCustomerId != null) {
                return ResponseEntity.ok(newCustomerId);
            } else {
                return ResponseEntity.status(500).body("Erreur lors de la création du client");
            }

        } catch (Exception e) {
            return ResponseEntity.status(400).body(e.getMessage());
        }
    }

    /**
     * Point d'entrée REST pour la RÉSERVATION.
     * React appellera : POST /api/reservations
     * en envoyant un objet JSON dans le corps de la requête.
     */
    @PostMapping("/reservations")
    public ResponseEntity<String> makeReservation(@RequestBody ReservationRequest request
    ) {

        boolean success = hotelClientService.makeReservation(
                request.getOfferId(),
                request.getStartDate(),
                request.getEndDate(),
                request.getCustomerId(),
                request.getNbUser(),
                request.getPaymentDetails()
        );

        if (success) {
            return ResponseEntity.ok("Réservation confirmée !");
        } else {
            return ResponseEntity.status(400).body("Échec de la réservation (chambre plus dispo ou erreur)");
        }
    }


    /**
     * Point d'entrée REST supprimer une  RÉSERVATION.
     * React appellera : POST /api/delete
     * en envoyant un objet JSON dans le corps de la requête.
     */
    @DeleteMapping("/delete")
    public ResponseEntity<String> deleteBooking(@RequestParam UUID bookingId,
                                                @RequestParam UUID customerId) {

        boolean success = hotelClientService.deleteBooking(
                bookingId, customerId
        );

        if (success) {
            return ResponseEntity.ok("Réservation supprimé !");
        } else {
            return ResponseEntity.status(400).body("Échec de la suppression ");
        }
    }
}

class CustomerProfileDTO {
    private String id;
    private String name;
    private String firstName;
    private String email;
    private String address;
    private String number;

    public CustomerProfileDTO() {
    }

    public CustomerProfileDTO(CustomerModel soapCustomer) {
        this.id = soapCustomer.getId();
        this.name = soapCustomer.getName();
        this.firstName = soapCustomer.getFirstName();
        this.email = soapCustomer.getEmail();
        this.address = soapCustomer.getAddress();
        this.number = soapCustomer.getNumber();
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }
}

class BookingModelDTO {
    private String id;
    private String dateMin;
    private String dateMax;
    private String hotelName;
    private String hotelAddress;
    private int roomNumber;

    public BookingModelDTO() {
    }

    public BookingModelDTO(BookingModel soapBooking) {
        this.id = soapBooking.getId();

        // On convertit les 'XMLGregorianCalendar' en String simples
        this.dateMin = soapBooking.getDateMin().toString();
        this.dateMax = soapBooking.getDateMax().toString();
        this.hotelName = soapBooking.getHotelName();
        this.roomNumber = soapBooking.getRoomNumber();
        this.hotelAddress = soapBooking.getHotelAddress();
    }

    public String getHotelAddress() {
        return hotelAddress;
    }

    public void setHotelAddress(String hotelAddress) {
        this.hotelAddress = hotelAddress;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getDateMin() {
        return dateMin;
    }

    public void setDateMin(String dateMin) {
        this.dateMin = dateMin;
    }

    public String getDateMax() {
        return dateMax;
    }

    public void setDateMax(String dateMax) {
        this.dateMax = dateMax;
    }

    public String getHotelName() {
        return hotelName;
    }

    public void setHotelName(String hotelName) {
        this.hotelName = hotelName;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public void setRoomNumber(int roomNumber) {
        this.roomNumber = roomNumber;
    }
}





