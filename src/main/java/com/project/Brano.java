package com.project;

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