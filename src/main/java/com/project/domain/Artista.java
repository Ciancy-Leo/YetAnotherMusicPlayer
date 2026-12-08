package com.project.domain;

import java.util.List;

abstract class Artista extends ClasseRicercabile{
    String nomeArte;
    String biografia;
    GenereMusicale generePrincipale;
    List<Album> discografia;

    public void artista(String nomeArte, String biografia, GenereMusicale generePrincipale){
        this.nomeArte = nomeArte;
        this.biografia = biografia;
        this.generePrincipale = generePrincipale;
    }
    public String getNomeArte(){
        return this.nomeArte;
    }
    public void aggiungiAlbum(Album a){
        this.discografia.add(a);
    }
    public void rimuoviAlbum(Album a){
        this.discografia.remove(a);
    }
    public int getNumeroBrani(){
        int numeroBrani = 0;
        for(Album a : discografia){
            numeroBrani += a.getBrani().size();
        }
        return numeroBrani;
    }
    
}