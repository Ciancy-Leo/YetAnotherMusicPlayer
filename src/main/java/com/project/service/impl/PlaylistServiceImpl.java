package com.project.service.impl;

import com.project.service.PlaylistService;

public class PlaylistServiceImpl implements PlaylistService{

    //forse string per stampare il risultato riuscito/fallito per quasi tutti i metodi presenti in questa classe, oppure gestirlo come eccezione?

    public Playlist createPlaylist(String nome) { // da vedere come gestire la creazione, permettiamo creazione con già canzoni/descrizioni già messe? e le modifichiamo a parte dopo?
        Playlist playlist = new Playlist(nome);
    }
    public void modifyPlaylistName(String nome, Playlist playlist) {
        this.playlist.modificaNome(nome);
    }
    public void deletePlaylist(Playlist playlist) {
        playlist=null; //dovrebbe (una volta assegnato null) essere raccolto dal garbage collector e eliminato
    }
    public void addBranoPlaylist(Brano brano, Playlist playlist) {
        this.playlist.aggiungiBrano(brano);
    }
    public void deleteBranoPlaylist(Brano brano, Playlist playlist) {
        this.playlist.rimuoviBrano(brano);
    }
    public void branoUp(Brano brano) {

    }
    public void branoDown(Brano brano) {

    }
}