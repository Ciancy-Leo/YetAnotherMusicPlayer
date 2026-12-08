package com.project.domain;

import java.time.LocalDateTime;

public class VoceCronologia {
    Brano brano;
    LocalDateTime istante;
    int secondiAscoltati;

    public void voceCronologia(Brano brano, LocalDateTime istante, int secondiAscoltati){
        this.brano = brano;
        this.istante = istante;
        this.secondiAscoltati = secondiAscoltati;
    }
    public Brano getBrano(){
        return this.brano;
    }
    public LocalDateTime getIstante(){
        return this.istante;
    }
    public int getSecondiAscoltati(){
        return this.secondiAscoltati;
    }
}
