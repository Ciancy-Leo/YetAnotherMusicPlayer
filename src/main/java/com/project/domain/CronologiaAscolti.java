package com.project.domain;

import java.time.Duration;
import java.util.List;

public class CronologiaAscolti {
    List<VoceCronologia> voci;

    public void cronologiaAscolti(List<VoceCronologia> voci){
        this.voci = voci;
    }//per niente sicuro da ricontrollare.
    public void registra (Brano b, int secondi){
        VoceCronologia nuovaVoce = new VoceCronologia();
        nuovaVoce.brano = b;
        nuovaVoce.istante = java.time.LocalDateTime.now();
        nuovaVoce.secondiAscoltati = secondi;
        this.voci.add(nuovaVoce);
    }
    public List<VoceCronologia>  getVoci(){
        return this.voci;
    }
    public Duration getTempoTotale(){
        Duration tempoTotale = Duration.ZERO;
        for (VoceCronologia voce : voci){
            tempoTotale = tempoTotale.plusSeconds(voce.getSecondiAscoltati());
        }
        return tempoTotale;
    }
    public boolean giàAscoltato(){
        return !this.voci.isEmpty();
    }
}
