package com.Sprintbootblumdesk.Sprintbootblumdesk_.controller;
import com.Sprintbootblumdesk.Sprintbootblumdesk_.entity.Utilisateur;
import com.Sprintbootblumdesk.Sprintbootblumdesk_.service.UtilisateurService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/utilisateurs") @CrossOrigin("*")
public class UtilisateurController {
    private final UtilisateurService service;
    public UtilisateurController(UtilisateurService service){ this.service = service; }
    @GetMapping public List<Utilisateur> getAll(){ return service.findAll(); }
    @GetMapping("/{id}") public Utilisateur getOne(@PathVariable Long id){ return service.findById(id); }
    @PostMapping public ResponseEntity<Utilisateur> create(@RequestBody Utilisateur u){ return new ResponseEntity<>(service.save(u), HttpStatus.CREATED); }
    @PutMapping("/{id}") public Utilisateur update(@PathVariable Long id, @RequestBody Utilisateur u){ return service.update(id, u); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){ service.delete(id); return ResponseEntity.noContent().build(); }
}