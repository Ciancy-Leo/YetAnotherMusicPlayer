package com.project;

import java.util.ArrayList;
import java.util.UUID;

public class Gruppo extends Artista{
    ArrayList<Solista> listaArtisti;
    Integer annoFondazione;

    public String getId(){
        return UUID.randomUUID().toString();
    }
}