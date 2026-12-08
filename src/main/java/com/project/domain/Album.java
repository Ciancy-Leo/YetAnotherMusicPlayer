package com.project.domain;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Album extends ClasseRicercabile implements Riproducibile{

    ArrayList<Brano> listaBrani;
    String titolo;
    Integer annoPublicazione;
    /*
    String copertina;
    String PercorsoCopertina; Stessa cosa?
    */
   List<Brano> brani;

   public Album(String titolo, Integer annoPublicazione, Brano... brani){
    this.titolo = titolo;
    this.annoPublicazione = annoPublicazione;
    this.brani = new ArrayList<Brano>();
    for(Brano brano : brani){
        this.brani.add(brano);
    }
   }
   public void aggiungiBrano(Brano brano){
    this.brani.add(brano);
   }
   public void rimuoviBrano(Brano brano){
    this.brani.remove(brano);
   }
   @Override 
   public int getDurata(){
    int durataTot = 0;
    for(Brano brano :brani){
        durataTot += brano.getDurata();
    }
    return durataTot;
   }
   @Override 
   public List<Brano> getBrani(){
    return this.brani;
   }
   public String getId(){
    return UUID.randomUUID().toString();
   }
}
