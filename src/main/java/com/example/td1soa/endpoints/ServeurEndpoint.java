package com.example.td1soa.endpoints;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;
import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import com.example.td1soa.model.Serveur;
import com.example.td1soa.services.ServeurService;
import com.example.td1soa.soap.DeleteServeurRequest;
import com.example.td1soa.soap.DeleteServeurResponse;
import com.example.td1soa.soap.ListServeursRequest;
import com.example.td1soa.soap.ListServeursResponse;
import com.example.td1soa.soap.RenameServeurRequest;
import com.example.td1soa.soap.RenameServeurResponse;
import com.example.td1soa.soap.ServeurType;
import com.example.td1soa.soap.StartServeurRequest;
import com.example.td1soa.soap.StartServeurResponse;
import com.example.td1soa.soap.StopServeurRequest;
import com.example.td1soa.soap.StopServeurResponse;

@Endpoint
@Component
public class ServeurEndpoint {

    private static final String NAMESPACE_URI = "http://supnum.com/serveur";

    private final ServeurService serveurService;

    public ServeurEndpoint(ServeurService serveurService) {
        this.serveurService = serveurService;
    }

    // Méthode utilitaire pour convertir Serveur → ServeurType
    private ServeurType convert(Serveur s) {
        ServeurType st = new ServeurType();
        st.setId(s.getId());
        st.setNom(s.getNom());
        st.setStatut(s.isStatut());
        st.setIpAdress(s.getIpAdress());
        return st;
    }

    // Lister tous les serveurs
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "ListServeursRequest")
    @ResponsePayload
    public ListServeursResponse listServeurs(@RequestPayload ListServeursRequest request) {
        ListServeursResponse response = new ListServeursResponse();
        List<Serveur> serveurs = serveurService.getAllServeur();
        response.getServeurs().addAll(serveurs.stream().map(this::convert).collect(Collectors.toList()));
        return response;
    }

    // Renommer un serveur
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "RenameServeurRequest")
    @ResponsePayload
    public RenameServeurResponse renameServeur(@RequestPayload RenameServeurRequest request) {
        Serveur s = serveurService.renommerserveur(request.getId(), request.getNouveauNom());
        RenameServeurResponse response = new RenameServeurResponse();
        response.setServeur(convert(s));
        return response;
    }

    // Démarrer un serveur
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "StartServeurRequest")
    @ResponsePayload
    public StartServeurResponse startServeur(@RequestPayload StartServeurRequest request) {
        Serveur s = serveurService.demarer(request.getId());
        StartServeurResponse response = new StartServeurResponse();
        response.setServeur(convert(s));
        return response;
    }

    // Arrêter un serveur
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "StopServeurRequest")
    @ResponsePayload
    public StopServeurResponse stopServeur(@RequestPayload StopServeurRequest request) {
        Serveur s = serveurService.arreter(request.getId());
        StopServeurResponse response = new StopServeurResponse();
        response.setServeur(convert(s));
        return response;
    }

    // Supprimer un serveur
    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "DeleteServeurRequest")
    @ResponsePayload
    public DeleteServeurResponse deleteServeur(@RequestPayload DeleteServeurRequest request) {
        DeleteServeurResponse response = new DeleteServeurResponse();
        serveurService.supprimer(request.getId());
        response.setSuccess(true);
        return response;
    }

}
