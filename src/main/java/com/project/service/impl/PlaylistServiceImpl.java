package com.project.service.impl;

import java.time.LocalDate;

import com.project.service.PlaylistService;

public class PlaylistServiceImpl implements PlaylistService{

    //forse string per stampare il risultato riuscito/fallito per quasi tutti i metodi presenti in questa classe, oppure gestirlo come eccezione?

    public Playlist createPlaylist(String nome, Utente utente, LocalDate data, String...descrizione) { // da vedere come gestire la creazione, permettiamo creazione con già canzoni/descrizioni già messe? e le modifichiamo a parte dopo?
        Playlist playlist = new Playlist(nome, data, utente, descrizione);
        utente.aggiungiPlaylist(playlist);
    }
    public void modifyPlaylistName(String nome, Playlist playlist) {
        this.playlist.modificaNome(nome);
    }
    public void deletePlaylist(Playlist playlist, Utente utente) {
        playlist=null;
        utente.rimuoviPlaylist(playlist);
    }
    public void addBranoPlaylist(Brano brano, Playlist playlist) {
        this.playlist.aggiungiBrano(brano);
    }
    public void deleteBranoPlaylist(Brano brano, Playlist playlist) {
        this.playlist.rimuoviBrano(brano);
    }
    public void branoUp(Brano brano) {
        // drag and drop
    }
    public void branoDown(Brano brano) {
        // drag and drop
    }
}