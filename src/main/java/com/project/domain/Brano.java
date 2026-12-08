package com.project.domain;

import java.time.Duration;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;;

public class Brano extends ClasseRicercabile implements Riproducibile{
    String fileAudio;
    String titolo;
    Duration durataSec;
    String testo;
    GenereMusicale genere;
    Integer numeroAscolti;
    LinkedList<Artista> artisti;

    public Brano(String titolo, Duration durataSec, String testo, GenereMusicale genere, Artista... artisti) {
        this.titolo = titolo;
        this.durataSec = durataSec;
        this.testo = testo;
        this.genere = genere;
        this.numeroAscolti = 0;
        this.artisti = new LinkedList<Artista>();
        for (Artista artista : artisti) {
            this.artisti.add(artista);
        }
    }
    public String getTitolo(){
        return this.titolo;
    }
    public Integer getNumeroAscolti(){
        return this.numeroAscolti;
    } 
    public LinkedList<Artista> getArtisti(){
        return this.artisti;
    }
    public int getDurata(){
        return (int)durataSec.getSeconds();
    }
    public List<Brano> getBrani(){
        return List.of(this);
    }
    public String getId(){
        return UUID.randomUUID().toString();
    }
}