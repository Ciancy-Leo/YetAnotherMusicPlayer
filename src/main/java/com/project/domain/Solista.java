package com.project.domain;

import java.util.UUID;

public class Solista extends Artista{
    String NomeReale;

    public void solista(String nomeArte, String biografia, GenereMusicale generePrincipale, String NomeReale){
        this.NomeReale = NomeReale;
        this.artista(nomeArte, biografia, generePrincipale);
    }
    public String getId(){
        return UUID.randomUUID().toString();
    }
}