package com.project.domain;

import java.util.LinkedList;
import java.util.List;
import java.util.Optional;

public class CodaRiproduzione implements Riproducibile{
    LinkedList<Brano> coda;
    int indiceCorrente;
    
    public void carica(Riproducibile r){
        this.coda.clear();
        this.coda.addAll(r.getBrani());
        this.indiceCorrente = 0;
    }

    public Optional<Brano> getCorrente(){
        if (this.indiceCorrente < this.coda.size()){
            return Optional.of(this.coda.get(this.indiceCorrente));
        }
        return Optional.empty();
    }
    
    public Optional<Brano> avanti(){
        if(this.indiceCorrente < this.coda.size() - 1){
            this.indiceCorrente++;
            return Optional.of(this.coda.get(this.indiceCorrente));
        }
        return Optional.empty();
    }

    public Optional<Brano> indietro(){
        if (this.indiceCorrente > 0){
            this.indiceCorrente--;
            return Optional.of(this.coda.get(this.indiceCorrente));
        }
        return Optional.empty();
    }

    //setShuffle
    //setRepeat

    public List<Brano> getBrani(){
        return this.coda;
    }

    public int getDurata(){
        int durataTot = 0;
        for (Brano brano : coda){
            durataTot += brano.getDurata();
        }
        return durataTot;
    }


}
    