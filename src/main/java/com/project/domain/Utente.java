package com.project.domain;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Utente{
    String nome;
    String cognome;
    String email;
    LocalDate dataNascita;
    List<Playlist> playlist;
    Map<GenereMusicale , Integer> preferenze;
    CronologiaAscolti cronologia;

    public void utente(String nome, String cognome, String email, LocalDate dataNascita){
        this.nome = nome;
        this.cognome = cognome;
        this.email = email;
        this.dataNascita = dataNascita;
    }
    public Utente getUtente() {
        return this.utente();
    }
    public void aggiungiPlaylist(Playlist playlist) {
        this.playlist.add(playlist);
    }
    public void rimuoviPlaylist(Playlist playlist) {
        this.playlist.remove(playlist);
    }
    public int getEta(){
        return LocalDate.now().getYear() - dataNascita.getYear();
    }
    public GenereMusicale getPreferenze(){
        return (GenereMusicale) this.preferenze;
    }
    public void aggiungiPreferenza(GenereMusicale genere){
        this.preferenze.put(genere, this.preferenze.getOrDefault(genere, 0) + 1);
    }
    /*public GenereMusicale getPreferenzaPrincipale(){
        return preferenze.entrySet()
        .stream()
        .max(Map.Entry.comparingByValue())
        .map(Map.Entry::getKey)
        .orElse(null);
        Capire bene come e se implementare questa funzione, non sono sicuro che funzioni.
    } */
}