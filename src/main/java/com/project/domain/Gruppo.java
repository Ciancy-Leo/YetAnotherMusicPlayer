package com.project.domain;

import java.util.ArrayList;
import java.util.UUID;

public class Gruppo extends Artista{
    ArrayList<Solista> listaArtisti;
    Integer annoFondazione;

    public Gruppo(String nomeArte, String biografia, GenereMusicale generePrincipale, Integer annoFondazione){
        super(nomeArte, biografia, generePrincipale);
        this.annoFondazione = annoFondazione;
        this.listaArtisti = new ArrayList<>();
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