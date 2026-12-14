package com.Sprintbootblumdesk.Sprintbootblumdesk_.controller;
import com.Sprintbootblumdesk.Sprintbootblumdesk_.entity.Ticket;
import com.Sprintbootblumdesk.Sprintbootblumdesk_.service.TicketService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/tickets") @CrossOrigin("*")
public class TicketController {
    private final TicketService service;
    public TicketController(TicketService service){ this.service = service; }
    @GetMapping public List<Ticket> getAll(){ return service.findAll(); }
    @GetMapping("/{id}") public Ticket getOne(@PathVariable Long id){ return service.findById(id); }
    @GetMapping("/statut/{statut}") public List<Ticket> getByStatut(@PathVariable String statut){ return service.findByStatut(statut); }
    @PostMapping public ResponseEntity<Ticket> create(@RequestBody Ticket t){ return new ResponseEntity<>(service.save(t), HttpStatus.CREATED); }
    @PutMapping("/{id}") public Ticket update(@PathVariable Long id, @RequestBody Ticket t){ return service.update(id, t); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){ service.delete(id); return ResponseEntity.noContent().build(); }
}