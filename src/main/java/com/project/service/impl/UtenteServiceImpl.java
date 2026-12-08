package com.project.service.impl;

import com.project.service.UtenteService;

public class UtenteServiceImpl implements UtenteService {

    public utente getUtente(Utente utente) {
        return utente.getUtente(); //penso così per non chiamare direttamente il metodo di utente
    }
    public void aggiornaEmail(String email, Utente utente) {
        utente.setEmail(email);
    }
}