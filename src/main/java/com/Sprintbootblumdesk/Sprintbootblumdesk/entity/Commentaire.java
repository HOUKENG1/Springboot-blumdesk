

package com.Sprintbootblumdesk.Sprintbootblumdesk_.entity;
import jakarta.persistence.*;
import java.time.LocalDateTime;
@Entity
public class Commentaire {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String contenu;
    private LocalDateTime dateCreation = LocalDateTime.now();
    @ManyToOne @JoinColumn(name = "ticket_id", nullable = false)
    private Ticket ticket;
    @ManyToOne @JoinColumn(name = "auteur_id", nullable = false)
    private Utilisateur auteur;
    public Commentaire() {}
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getContenu() { return contenu; } public void setContenu(String contenu) { this.contenu = contenu; }
    public LocalDateTime getDateCreation() { return dateCreation; } public void setDateCreation(LocalDateTime dateCreation) { this.dateCreation = dateCreation; }
    public Ticket getTicket() { return ticket; } public void setTicket(Ticket ticket) { this.ticket = ticket; }
    public Utilisateur getAuteur() { return auteur; } public void setAuteur(Utilisateur auteur) { this.auteur = auteur; }
}