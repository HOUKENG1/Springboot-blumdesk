package com.Sprintbootblumdesk.Sprintbootblumdesk_.controller;
import com.Sprintbootblumdesk.Sprintbootblumdesk_.entity.Commentaire;
import com.Sprintbootblumdesk.Sprintbootblumdesk_.service.CommentaireService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/commentaires") @CrossOrigin("*")
public class CommentaireController {
    private final CommentaireService service;
    public CommentaireController(CommentaireService service){ this.service = service; }
    @GetMapping public List<Commentaire> getAll(){ return service.findAll(); }
    @GetMapping("/ticket/{ticketId}") public List<Commentaire> getByTicket(@PathVariable Long ticketId){ return service.findByTicket(ticketId); }
    @PostMapping public ResponseEntity<Commentaire> create(@RequestBody Commentaire c){ return new ResponseEntity<>(service.save(c), HttpStatus.CREATED); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){ service.delete(id); return ResponseEntity.noContent().build(); }
}