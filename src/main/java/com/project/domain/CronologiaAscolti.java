package com.project.domain;

import java.time.Duration;
import java.util.List;

public class CronologiaAscolti {
    List<VoceCronologia> voci;

    public CronologiaAscolti(VoceCronologia voce){
        this.voci = List.of(voce);
    }//per niente sicuro da ricontrollare.
    public void registra (Brano b, int secondi){
        VoceCronologia voce = new VoceCronologia(b, java.time.LocalDateTime.now(), secondi);
        this.voci.add(voce);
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
