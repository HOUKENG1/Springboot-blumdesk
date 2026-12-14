

package com.Sprintbootblumdesk.Sprintbootblumdesk_.entity;
import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.util.List;
@Entity
public class Utilisateur {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String email;
    private String motDePasse;
    private String role;
    @OneToMany(mappedBy = "createur") @JsonIgnore
    private List<Ticket> tickets;
    public Utilisateur() {}
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getNom() { return nom; } public void setNom(String nom) { this.nom = nom; }
    public String getEmail() { return email; } public void setEmail(String email) { this.email = email; }
    public String getMotDePasse() { return motDePasse; } public void setMotDePasse(String motDePasse) { this.motDePasse = motDePasse; }
    public String getRole() { return role; } public void setRole(String role) { this.role = role; }
    public List<Ticket> getTickets() { return tickets; } public void setTickets(List<Ticket> tickets) { this.tickets = tickets; }
}