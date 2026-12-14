package com.Sprintbootblumdesk.Sprintbootblumdesk_.repository;
import com.Sprintbootblumdesk.Sprintbootblumdesk_.entity.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface TicketRepository extends JpaRepository<Ticket, Long> {
    List<Ticket> findByStatut(String statut);
    List<Ticket> findByCategorieId(Long categorieId);
}