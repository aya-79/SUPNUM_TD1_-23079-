package com.example.td1soa.controllers;

import java.util.List;
import java.util.Map;

import org.apache.velocity.exception.ResourceNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.td1soa.model.Serveur;
import com.example.td1soa.services.ServeurService;

import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("/api/serveurs")
@Tag(name = "Serveurs")
public class ServeurController {

    @Autowired
    private ServeurService servservice;

    // liste des serveurs
    @GetMapping
    public List<Serveur> GetAllServeur(){
        return servservice.getAllServeur();
    }

    // renommer un serveur
    @PatchMapping("/{id}/renommer")
    public ResponseEntity<Serveur> renommer(@PathVariable Long id, 
        @RequestBody 
        @io.swagger.v3.oas.annotations.parameters.RequestBody(
        description = "Nouveau nom du serveur",
        content = @io.swagger.v3.oas.annotations.media.Content(
            examples = @io.swagger.v3.oas.annotations.media.ExampleObject(
                value = "{\"nom\": \"NouveauNom\"}"
            )
        )
        )
        Map<String, String>  requestbody)
    {
        try {
            String nomljedid = requestbody.get("nom");
            Serveur serv = servservice.renommerserveur(id, nomljedid);
            return ResponseEntity.ok(serv);
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // recupere le statut
    @GetMapping("/{id}/statut")
    public ResponseEntity<Map<String, Boolean>> recupererStatut(@PathVariable Long id) {
        try {
            Boolean statut = servservice.recuperestat(id);
            return ResponseEntity.ok(Map.of("statut", statut));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // DEMARER
    @PostMapping("/{id}/demarrer")
    public ResponseEntity<Serveur> demarrerServeur(@PathVariable Long id) {
        try {
            Serveur serveur = servservice.demarer(id);
            return ResponseEntity.ok(serveur);
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.notFound().build();
        }
    }

    // arreter
    @PostMapping("/{id}/arreter")
    public ResponseEntity<Serveur> arreterServeur(@PathVariable Long id) {
        try {
            Serveur serveur = servservice.arreter(id);
            return ResponseEntity.ok(serveur);
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.notFound().build();
        } catch (IllegalStateException e) {
            return ResponseEntity.badRequest().build();
        }
    }

    // supprimer 
     @DeleteMapping("/{id}")
    public ResponseEntity<Map<String, String>> supprimerServeur(@PathVariable Long id) {
        try {
            servservice.supprimer(id);
            return ResponseEntity.ok(Map.of("message", "Serveur supprimé avec succès"));
        } catch (ResourceNotFoundException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(Map.of("erreur", "Serveur introuvable"));
        } catch (IllegalStateException e) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                .body(Map.of("erreur", "Le serveur doit être éteint avant suppression"));
        }
    }
    


}
