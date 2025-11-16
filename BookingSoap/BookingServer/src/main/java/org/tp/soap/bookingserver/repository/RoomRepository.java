package org.tp.soap.bookingserver.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.tp.soap.bookingserver.model.Agency;
import org.tp.soap.bookingserver.model.Hotel;
import org.tp.soap.bookingserver.model.Partnership;
import org.tp.soap.bookingserver.model.Room;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface RoomRepository extends JpaRepository<Room, UUID> {

    @Query("SELECT r FROM Room r LEFT JOIN FETCH r.bookings WHERE r.id = :roomId")
    Optional<Room> findByIdAndFetchBookings(@Param("roomId") UUID roomId);

    @Query("SELECT r FROM Room r LEFT JOIN FETCH r.bookings WHERE r.hotel = :hotel AND r.nbMaxUser >= :nbBeds")
    List<Room> findByHotelAndFetchBookingsAndNbMaxUser(
            @Param("hotel") Hotel hotel,
            @Param("nbBeds") int nbBeds
    );
}
