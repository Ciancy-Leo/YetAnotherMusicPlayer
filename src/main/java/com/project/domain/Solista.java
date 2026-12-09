package com.project.domain;

import java.util.UUID;

public class Solista extends Artista{
    String nomeReale;

    public Solista(String nomeArte, String biografia, GenereMusicale generePrincipale, String nomeReale){
        super(nomeArte, biografia, generePrincipale);
        this.nomeReale = nomeReale;
    }
    public String getId(){
        return UUID.randomUUID().toString();
    }
}