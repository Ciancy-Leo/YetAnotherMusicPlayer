package com.project.domain;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Playlist extends ClasseRicercabile implements Riproducibile{
    List<Brano> listaBrani;
    String nome;
    String descrizione;
    LocalDate dataCreazione;
    Utente utente;

    public void playlist (String nome, String descrizione, LocalDate dataCreazione, Utente utente){
        this.nome = nome;
        this.descrizione = descrizione;
        this.dataCreazione = dataCreazione;
        this.utente = utente;
        this.listaBrani = new ArrayList<Brano>();
    }
    public void playlist (String nome, String descrizione, LocalDate dataCreazione, Utente utente, Brano... brani){
        this.nome = nome;
        this.descrizione = descrizione;
        this.dataCreazione = dataCreazione;
        this.utente = utente;
        this.listaBrani = new ArrayList<Brano>();
        for(Brano brano : brani){
            this.listaBrani.add(brano);
        }
    }
    public String getNome(){
        return this.nome;
    }
    public void aggiungiBrano(Brano brano){
        this.listaBrani.add(brano);
    }
    public void rimuoviBrano(Brano brano){
        this.listaBrani.remove(brano);
    }
    //public void moveBrano(int index){}
    @Override 
    public int getDurata(){
        int durataTot = 0;
        for (Brano brano : listaBrani){
            durataTot += brano.getDurata();
        }
        return durataTot;
    }
    @Override 
    public List<Brano> getBrani(){
        return this.listaBrani;
    }
    public String getId(){
        return UUID.randomUUID().toString();
    }
    public boolean isVuota(){
        return this.listaBrani.isEmpty();
    }
}