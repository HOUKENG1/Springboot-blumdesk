package com.Sprintbootblumdesk.Sprintbootblumdesk_.service;
import com.Sprintbootblumdesk.Sprintbootblumdesk_.entity.*;
import com.Sprintbootblumdesk.Sprintbootblumdesk_.exception.ResourceNotFoundException;
import com.Sprintbootblumdesk.Sprintbootblumdesk_.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class TicketService {
    private final TicketRepository repo;
    private final CategorieRepository catRepo;
    private final UtilisateurRepository userRepo;
    public TicketService(TicketRepository repo, CategorieRepository catRepo, UtilisateurRepository userRepo){
        this.repo = repo; this.catRepo = catRepo; this.userRepo = userRepo;
    }
    public List<Ticket> findAll(){ return repo.findAll(); }
    public Ticket findById(Long id){ return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Ticket introuvable id: " + id)); }
    public List<Ticket> findByStatut(String statut){ return repo.findByStatut(statut); }
    public Ticket save(Ticket t){
        // On vérifie que la categorie et le créateur existent vraiment
        Categorie cat = catRepo.findById(t.getCategorie().getId()).orElseThrow(() -> new ResourceNotFoundException("Categorie introuvable"));
        Utilisateur user = userRepo.findById(t.getCreateur().getId()).orElseThrow(() -> new ResourceNotFoundException("Utilisateur introuvable"));
        t.setCategorie(cat); t.setCreateur(user);
        if(t.getStatut()==null) t.setStatut("OUVERT");
        return repo.save(t);
    }
    public Ticket update(Long id, Ticket t){
        Ticket ex = findById(id);
        ex.setTitre(t.getTitre()); ex.setDescription(t.getDescription());
        ex.setStatut(t.getStatut()); ex.setPriorite(t.getPriorite());
        return repo.save(ex);
    }
    public void delete(Long id){ findById(id); repo.deleteById(id); }
}