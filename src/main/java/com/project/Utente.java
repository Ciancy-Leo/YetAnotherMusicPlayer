package com.project;

import java.time.LocalDate;
import java.util.List;
import java.util.Set;

public class Utente{
    String nome;
    String cognome;
    String email;
    LocalDate dataNascita;
    List<Playlist> playlist;
    Set<GenereMusicale> preferenze;
    CronologiaAscolti cronologia;

    public void aggiungiPlaylist(Playlist playlist){
        this.playlist.add(playlist);
    }
    public void rimuoviPlaylist(Playlist playlist){
        this.playlist.remove(playlist);
    }
    public int getEtà(){
        return LocalDate.now().getYear() - dataNascita.getYear();
    }
}