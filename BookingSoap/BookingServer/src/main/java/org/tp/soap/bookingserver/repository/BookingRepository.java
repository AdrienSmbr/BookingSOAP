package org.tp.soap.bookingserver.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tp.soap.bookingserver.model.Agency;
import org.tp.soap.bookingserver.model.Booking;
import org.tp.soap.bookingserver.model.Customer;

import java.util.List;
import java.util.UUID;

public interface BookingRepository extends JpaRepository<Booking, UUID> {
    List<Booking> findAllByCustomer(Customer customer);
}
