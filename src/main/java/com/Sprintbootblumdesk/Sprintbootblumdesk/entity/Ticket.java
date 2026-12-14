


package com.Sprintbootblumdesk.Sprintbootblumdesk_.entity;
import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonIgnore;
import java.time.LocalDateTime;
import java.util.List;
@Entity
public class Ticket {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String titre;
    private String description;
    private String statut;
    private String priorite;
    private LocalDateTime dateCreation = LocalDateTime.now();
    @ManyToOne @JoinColumn(name = "categorie_id", nullable = false)
    private Categorie categorie;
    @ManyToOne @JoinColumn(name = "createur_id", nullable = false)
    private Utilisateur createur;
    @OneToMany(mappedBy = "ticket", cascade = CascadeType.ALL)
    @JsonIgnore
    private List<Commentaire> commentaires;
    public Ticket() {}
    public Long getId() { return id; } public void setId(Long id) { this.id = id; }
    public String getTitre() { return titre; } public void setTitre(String titre) { this.titre = titre; }
    public String getDescription() { return description; } public void setDescription(String description) { this.description = description; }
    public String getStatut() { return statut; } public void setStatut(String statut) { this.statut = statut; }
    public String getPriorite() { return priorite; } public void setPriorite(String priorite) { this.priorite = priorite; }
    public LocalDateTime getDateCreation() { return dateCreation; } public void setDateCreation(LocalDateTime dateCreation) { this.dateCreation = dateCreation; }
    public Categorie getCategorie() { return categorie; } public void setCategorie(Categorie categorie) { this.categorie = categorie; }
    public Utilisateur getCreateur() { return createur; } public void setCreateur(Utilisateur createur) { this.createur = createur; }
    public List<Commentaire> getCommentaires() { return commentaires; } public void setCommentaires(List<Commentaire> commentaires) { this.commentaires = commentaires; }
}