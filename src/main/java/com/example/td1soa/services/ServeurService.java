package com.example.td1soa.services;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.td1soa.model.Serveur;
import com.example.td1soa.repositories.ServeurRepository;

// import io.swagger.v3.oas.annotations.servers.Server;


@Service
public class ServeurService {
    @Autowired
    private ServeurRepository serveurRepositorie;

    // lister tous les serveurs
    public List<Serveur> getAllServeur(){
        return  serveurRepositorie.findAll();
    }

    // renommer un serveur
    public Serveur renommerserveur(Long id, String nomljedid){
        if (nomljedid == null || nomljedid.trim().isEmpty()) {
            throw new IllegalArgumentException("Le nom ne peut pas être vide");
        }
        Serveur serv = serveurRepositorie.findById(id).orElseThrow(() -> new RuntimeException("Serveur mahou 5alg"));
        serv.setNom(nomljedid);  
        return serveurRepositorie.save(serv);
    }

    // recupere le statut 
    public Boolean recuperestat(Long id ){
        Serveur serv = serveurRepositorie.findById(id).orElseThrow(() -> new RuntimeException("Serveur mahou 5alg"));
        return serv.isStatut();
    }

    // démarrer un serveur
    public Serveur demarer(Long id){
        Serveur serv = serveurRepositorie.findById(id).orElseThrow(() -> new RuntimeException("Serveur mahou 5alg"));
        if(serv.isStatut()){
            throw new IllegalStateException("Le serveur est déjà gadi");
        } 
        serv.setStatut(true);
        return serveurRepositorie.save(serv);    
    }

    // arrêter un serveur
    public Serveur arreter(Long id){
        Serveur serv = serveurRepositorie.findById(id).orElseThrow(() -> new RuntimeException("Serveur mahou 5alg"));
        if(!serv.isStatut()){
            throw new IllegalStateException("Le serveur est déjà 6avi");
        }
        serv.setStatut(false);
        return serveurRepositorie.save(serv);
    }

    // supprimer un serveur
    public void supprimer(Long id){
        Serveur serv = serveurRepositorie.findById(id).orElseThrow(() -> new RuntimeException("Serveur mahou 5alg"));
        if(serv.isStatut()){
            throw new IllegalStateException("Le serveur ne peux pas supprimer en cours dexecution");
        }
        serveurRepositorie.delete(serv);

    }
}
