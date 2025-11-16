package org.tp.soap.bookingserver.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.tp.soap.bookingserver.model.Agency;
import org.tp.soap.bookingserver.model.Partnership;

import java.util.List;
import java.util.UUID;

public interface PartnershipRepository extends JpaRepository<Partnership, UUID> {

    List<Partnership> findByAgency(Agency agency);
}
