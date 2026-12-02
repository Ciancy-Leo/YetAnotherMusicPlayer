package com.project;

import java.util.List;

abstract class Artista extends ClasseRicercabile{
    String nomeArte;
    String biografia;
    GenereMusicale generePrincipale;
    List<Album> discografia;
}