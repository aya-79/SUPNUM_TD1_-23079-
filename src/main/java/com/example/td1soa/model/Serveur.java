package com.example.td1soa.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="serveurs")
public class Serveur {
    
    @Id
    private long id ;

    private String nom;
    private Boolean statut;
    private String ipAdress;

    public Serveur(){}

    public Serveur(String nom,Boolean statut,String ipAdress){
        this.nom = nom ;
        this.statut = statut;
        this.ipAdress = ipAdress;
    }
    // getters
    public long getId() {return id;}
    public String getNom() {return nom;}
    public Boolean isStatut(){return statut;}
    public String getIpAdress() {return ipAdress;}


    // setters
    public void setId(long id) {this.id = id;}
    public void setNom(String nom) {this.nom =nom;}
    public void setStatut(Boolean statut) {this.statut = statut;}
    public void setIpAdress(String ipAdress) {this.ipAdress = ipAdress;}




}
