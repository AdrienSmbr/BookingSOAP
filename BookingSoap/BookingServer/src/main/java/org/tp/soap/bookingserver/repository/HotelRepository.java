package org.tp.soap.bookingserver.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tp.soap.bookingserver.model.Agency;
import org.tp.soap.bookingserver.model.Hotel;

import java.util.UUID;

public interface HotelRepository extends JpaRepository<Hotel, UUID> {
}
