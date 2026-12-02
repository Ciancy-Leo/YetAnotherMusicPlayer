package com.project;

import java.time.LocalDate;
import java.util.List;

public class Utente{
    String nome;
    String cognome;
    String email;
    LocalDate dataNascita;
    List<Playlist> playlist;
    //da mettere enumSet preferenze

    public void aggiungiPlaylist(Playlist playlist){
        this.playlist.add(playlist);
    }
    public void rimuoviPlaylist(Playlist playlist){
        this.playlist.remove(playlist);
    }
}