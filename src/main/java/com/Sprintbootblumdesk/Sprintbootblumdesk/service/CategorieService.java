package com.Sprintbootblumdesk.Sprintbootblumdesk_.service;
import com.Sprintbootblumdesk.Sprintbootblumdesk_.entity.Categorie;
import com.Sprintbootblumdesk.Sprintbootblumdesk_.exception.ResourceNotFoundException;
import com.Sprintbootblumdesk.Sprintbootblumdesk_.repository.CategorieRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CategorieService {
    private final CategorieRepository repo;
    public CategorieService(CategorieRepository repo){ this.repo = repo; }
    public List<Categorie> findAll(){ return repo.findAll(); }
    public Categorie findById(Long id){ return repo.findById(id).orElseThrow(() -> new ResourceNotFoundException("Categorie introuvable id: " + id)); }
    public Categorie save(Categorie c){ return repo.save(c); }
    public Categorie update(Long id, Categorie c){
        Categorie ex = findById(id);
        ex.setNom(c.getNom()); ex.setDescription(c.getDescription());
        return repo.save(ex);
    }
    public void delete(Long id){ findById(id); repo.deleteById(id); }
}