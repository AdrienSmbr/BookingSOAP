package org.tp.soap.bookingserver.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tp.soap.bookingserver.model.Agency;

import java.util.UUID;

public interface AgencyRepository extends JpaRepository<Agency, UUID> {

    Agency findByLoginAndPassword(String login, String password);
}
