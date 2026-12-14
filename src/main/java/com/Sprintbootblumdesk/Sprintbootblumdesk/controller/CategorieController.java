package com.Sprintbootblumdesk.Sprintbootblumdesk_.controller;
import com.Sprintbootblumdesk.Sprintbootblumdesk_.entity.Categorie;
import com.Sprintbootblumdesk.Sprintbootblumdesk_.service.CategorieService;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController @RequestMapping("/api/categories") @CrossOrigin("*")
public class CategorieController {
    private final CategorieService service;
    public CategorieController(CategorieService service){ this.service = service; }
    @GetMapping public List<Categorie> getAll(){ return service.findAll(); }
    @GetMapping("/{id}") public Categorie getOne(@PathVariable Long id){ return service.findById(id); }
    @PostMapping public ResponseEntity<Categorie> create(@RequestBody Categorie c){ return new ResponseEntity<>(service.save(c), HttpStatus.CREATED); }
    @PutMapping("/{id}") public Categorie update(@PathVariable Long id, @RequestBody Categorie c){ return service.update(id, c); }
    @DeleteMapping("/{id}") public ResponseEntity<Void> delete(@PathVariable Long id){ service.delete(id); return ResponseEntity.noContent().build(); }
}