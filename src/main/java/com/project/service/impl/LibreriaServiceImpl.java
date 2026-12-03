package com.project.service.impl;

import java.io.FileWriter;
import java.io.FileReader;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.*;
import java.io.IOException;
import java.util.*;
import com.project.service.LibreriaService;

public class LibreriaServiceImpl implements LibreriaService{

    //per quanto riguarda l'utilizzo di jackson ho separato i metodi per convertire json | oggetto e oggetto | json nella classe JSONUtils.java per avere un codice più pulito

    public void addArtista(Artista artista) {
            try (FileWriter writer = new FileWriter(jacksonArtisti, true)) {
          	    writer.write(convertToJSON(artista));
		}
        catch(Exception ArtistaAlreadyExistsException) {

        }
    }
    public void addAlbum(Album album) {
        try (FileWriter writer = new FileWriter(jacksonAlbum, true)) {
          	    writer.write(convertToJSON(album));
        }
        catch(Exception AlbumAlreadyExistsException) {

        }
    }
    public void addBrano(Brano brano) {
        // Gestione di /resources/CoverAlbum e /resources/Musica gestiti all'interno di brano stesso
        try (FileWriter writer = new FileWriter(jacksonBrani, true)) {
          	    writer.write(convertToJSON(brano));
            
        }
        catch(Exception BranoAlreadyExistsException) {

        }
    }
    public void removeArtista(Artista artista) {
        try {
            //metodo precedente pensato con compareTo della classe, in caso non funziona provare con quello (Artista tempartista = convertToObject(); forse serve comunque?)
            while(/* fino a esaurimento oggetti all'interno del file*/) {
                JsonNode jsonNode = objectMapper.readTree(new File("jacksonArtista.json"));
                String nomeArtista = jsonNode.get("nomeArte").asText();
                if(nomeArtista==artista.getNomeArte()) {
                    /* rimuovi oggetto json dal file, forse soluzione che cicla all'interno, ricontrolla, se funziona forse togliere JSONUtils e implementare diretto

                    for (JsonNode personNode : rootNode) {
                        if (personNode instanceof ObjectNode) {
                            if (personNode.has("showTimes")) {
                                ObjectNode object = (ObjectNode) personNode;  
                                object.remove("showTimes");
                            }
                        }
                    }
                    */
                }

            }

        }
        catch(Exception ArtistaDoesNotExistsException) {

        }
    }
    public void removeAlbum(Album album) {
        try {
            
        }
        catch(Exception AlbumDoesNotExistsException) {

        }
    }
    public void removeBrano(Brano brano) {
        try {
            
        }
        catch(Exception BranoDoesNotExistsException) {

        }
    }
}