package com.Sprintbootblumdesk.Sprintbootblumdesk_.service;
import com.Sprintbootblumdesk.Sprintbootblumdesk_.entity.*;
import com.Sprintbootblumdesk.Sprintbootblumdesk_.exception.ResourceNotFoundException;
import com.Sprintbootblumdesk.Sprintbootblumdesk_.repository.*;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CommentaireService {
    private final CommentaireRepository repo;
    private final TicketRepository ticketRepo;
    private final UtilisateurRepository userRepo;
    public CommentaireService(CommentaireRepository repo, TicketRepository ticketRepo, UtilisateurRepository userRepo){
        this.repo = repo; this.ticketRepo = ticketRepo; this.userRepo = userRepo;
    }
    public List<Commentaire> findAll(){ return repo.findAll(); }
    public List<Commentaire> findByTicket(Long ticketId){ return repo.findByTicketId(ticketId); }
    public Commentaire findById(Long id){ return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Commentaire introuvable id: " + id)); }
    public Commentaire save(Commentaire c){
        Ticket t = ticketRepo.findById(c.getTicket().getId()).orElseThrow(() -> new ResourceNotFoundException("Ticket introuvable"));
        Utilisateur u = userRepo.findById(c.getAuteur().getId()).orElseThrow(() -> new ResourceNotFoundException("Utilisateur introuvable"));
        c.setTicket(t); c.setAuteur(u);
        return repo.save(c);
    }
    public void delete(Long id){ findById(id); repo.deleteById(id); }
}