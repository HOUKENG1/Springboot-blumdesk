package com.Sprintbootblumdesk.Sprintbootblumdesk_.service;
import com.Sprintbootblumdesk.Sprintbootblumdesk_.entity.Utilisateur;
import com.Sprintbootblumdesk.Sprintbootblumdesk_.exception.ResourceNotFoundException;
import com.Sprintbootblumdesk.Sprintbootblumdesk_.repository.UtilisateurRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UtilisateurService {
    private final UtilisateurRepository repo;
    public UtilisateurService(UtilisateurRepository repo){ this.repo = repo; }
    public List<Utilisateur> findAll(){ return repo.findAll(); }
    public Utilisateur findById(Long id){ return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Utilisateur introuvable id: " + id)); }
    public Utilisateur save(Utilisateur u){ return repo.save(u); }
    public Utilisateur update(Long id, Utilisateur u){
        Utilisateur ex = findById(id);
        ex.setNom(u.getNom()); ex.setEmail(u.getEmail()); ex.setRole(u.getRole());
        return repo.save(ex);
    }
    public void delete(Long id){ findById(id); repo.deleteById(id); }
}