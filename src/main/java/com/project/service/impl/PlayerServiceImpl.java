package com.project.service.impl;

import java.util.Collections;

import com.project.service.PlayerService;

public class PlayerServiceImpl implements PlayerService{
    //per implementare le funzionalità del player serve l'interfaccia grafica, ci provo comunque per buttare delle basi

    private statoPlayer stato = statoPlayer.PAUSA; // non penso sia così facile? da ricontrollare, same per tutti i statoPlayer.qualcosa

    public void play() {
        stato = statoPlayer.RIPRODUZIONE;
    }
    public void pause() {
        stato = statoPlayer.PAUSA;
    }
    public void stop() {
        // contatore index a 0
        stato = statoPlayer.FERMO;
    }
    public void next() {
        if(/*un contatore per capire a che punto stai? > playlist.getBrani().Size, diretto aggiungere getSize? */) {
            stato = statoPlayer.FERMO;
        } else {
            // contatore++?
            stato = statoPlayer.RIPRODUZIONE;
        }
    }
    public Playlist shuffle(Playlist playlist) {
        Arraylist shuflist= new Arraylist(playlist); // così fai shuffle e poi ripassi la collection shufflata, index 0?
        Collections.shuffle(shuflist);
        return shuflist;
    }
    public void toggleRepeat() {
        /* Varaibile per shuffle boolean != Varaibile per shuffle boolean */
    }
    public void resume() {
        stato = statoPlayer.RIPRODUZIONE; // rindondante rispetto allo stato play?
    }
    public statoPlayer getStato() {
        return stato;
    }
}