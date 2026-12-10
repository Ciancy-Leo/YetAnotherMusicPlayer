package com.project.service.impl;

import java.util.Scanner;

import com.project.domain.Brano;
import com.project.service.StatisticheService;

public class StatisticheServiceImpl implements StatisticheService {
    Scanner read = new Scanner("/*filedaleggere*/");
    int temptot = read.nextLine();
    public int getTempoTotaleAscolto() { // ritorna in minuti
        return temptot;
    }
    public addTempoTotaleAscolto(Brano brano /* presuppongo sempre tutto il brano? o serve un "puntatore" di dove sei nella canzone? */) {
        temptot =+ brano.getDurata();
    }
    public List<Brano> numeroAscolti(List<Brano> brani, int numBrani) {
        //get di tutte le istanze di brano? oppure da file? oppure salvato su file?
        /*
        Map<Brano, Integer> counts = new HashMap<>();
        for (Brano play : brani) {
            counts.merge(play.getTrack(), 1, Integer::sum);
        }
        return topTracks(plays, limit);    
        0 idea se può funzionare così*/
    }
    public List<Brano> topBrani(int n) {
        //stessa problematica di sopra, una volta sistemato il problema però basta fare un ordinamento per numero di stream in ordine decrescente
    }
    public List<Artista> topArtisti(int n) {
        //stessa problematica ma per gli artisti, qui la soluzione cambia un pò dipendentemente da quale è scelta prima, sempre ordine decrescente in ordine di stream
    }
    public List<Brano> suggerimenti(int n) {
        //per suggerimenti per renderli più randomici possibili implementiamo random, filtriamo per generi che l'utente ascolta e ne scegliamo vari da quella lista
    }
}