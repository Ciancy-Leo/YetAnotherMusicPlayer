package com.project;

import java.time.LocalDateTime;

public class VoceCronologia {
    Brano brano;
    LocalDateTime istante;
    int secondiAscoltati;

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
