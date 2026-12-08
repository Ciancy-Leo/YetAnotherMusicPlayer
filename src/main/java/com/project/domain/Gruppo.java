package com.project.domain;

import java.util.ArrayList;
import java.util.UUID;

public class Gruppo extends Artista{
    ArrayList<Solista> listaArtisti;
    Integer annoFondazione;

    public void gruppo(String nomeArte, String biografia, GenereMusicale generePrincipale, Integer annoFondazione){
        this.annoFondazione = annoFondazione;
        this.artista(nomeArte, biografia, generePrincipale);
        this.listaArtisti = new ArrayList<Solista>();
        for(Solista solista : listaArtisti){
            this.listaArtisti.add(solista);
        }
    }
    public String getId(){
        return UUID.randomUUID().toString();
    }
    public void aggiungiComponente(Solista solista){
        this.listaArtisti.add(solista);
    }
    public void rimuoviComponente(Solista solista){
        this.listaArtisti.remove(solista);
    }
    
}