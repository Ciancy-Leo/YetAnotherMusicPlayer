package com.project;

import java.util.UUID;

public class Solista extends Artista{
    String NomeReale;

    public String getId(){
        return UUID.randomUUID().toString();
    }
}