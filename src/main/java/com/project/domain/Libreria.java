package com.project.domain;

public class Libreria{
    Catalogo<Artista> artisti;
    Catalogo<Album> album;
    Catalogo<Brano> brani;

    public Catalogo<Artista> getArtista(){
        return this.artisti;
    }
    public Catalogo<Album> getAlbum(){
        return this.album;
    }
    public Catalogo<Brano> getBrani(){
        return this.brani;
    }
}