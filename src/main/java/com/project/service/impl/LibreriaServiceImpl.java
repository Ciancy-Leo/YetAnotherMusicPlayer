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
                try {
                    String artistaJson = ow.writeValueAsString(artista);
                } catch (JsonProcessingException e) {
                    e.printStackTrace();
          	    writer.write(convertToJSON(artistaJson));
		}
        catch(Exception ArtistaAlreadyExistsException) {

        }
    }
    }
    public void addAlbum(Album album) {
        try (FileWriter writer = new FileWriter(jacksonAlbum, true)) {
          	try {
                String artistaJson = ow.writeValueAsString(artista);
                } catch (JsonProcessingException e) {
                    e.printStackTrace();
          	    writer.write(convertToJSON(artistaJson));
		    }
        }
        catch(Exception AlbumAlreadyExistsException) {

        }
    }
    public void addBrano(Brano brano) {
        // Gestione di /resources/CoverAlbum e /resources/Musica gestiti all'interno di brano stesso
        try (FileWriter writer = new FileWriter(jacksonBrani, true)) {
          	try {
                String artistaJson = ow.writeValueAsString(artista);
                } catch (JsonProcessingException e) {
                    e.printStackTrace();
          	    writer.write(convertToJSON(artistaJson));
		    }
        }
        catch(Exception BranoAlreadyExistsException) {

        }
    }
    public void removeArtista(Artista artista) {
        try {
            //metodo precedente pensato con compareTo della classe, in caso non funziona provare con quello (Artista tempartista = convertToObject(); forse serve comunque?)
            Iterator it = mapper.readValues(new File("jacksonArtisti.json"), Artista.class);
            while(it.hasNext()) {
                ObjectMapper mapper = new ObjectMapper();
                Artista artistaConf = mapper.readValue(newFile("jacksonArtisti.json"), Artista.class);
                if(artistaConf.equals(artista)) {
                    // rimuovi oggetto json dal file, forse soluzione che cicla all'interno, ricontrolla, se funziona forse togliere JSONUtils e implementare diretto
                    
                    JsonNode node = mapper.readTree(new File("jacksonArtisti.json"));
                    ((ObjectNode) node.path("nomeArte")).remove(artista.getNome());
                    ((ObjectNode) node.path("biografia")).remove(artista.getBiografia());
                    ((ObjectNode) node.path("generePrincipale")).remove(artista.getGenerePrincipale());
                    ((ObjectNode) node.path("discografia")).remove(artista.getDiscografia());
                    mapper.writeValue(new File("jacksonArtisti.json"), node);

                    //in teoria così facendo rimuovo dal file tutte le cose che vengono scritte come json e poi lo sovrascrivo, gli altri dovrebbero essere uguali solo che al posto di nomeArte e altre variabili ci vanno le variabili esplicite dell'oggetto
                    
                    //Allo così come stanno dovrebbero funzionare tutti e 3
                }

            }

        }
        catch(Exception ArtistaDoesNotExistsException) {

        }
    }
    public void removeAlbum(Album album) {
        try {
            Iterator it = mapper.readValues(new File("jacksonAlbum.json"), Album.class);
            while(it.hasNext()) {
                ObjectMapper mapper = new ObjectMapper();
                Album albumConf = mapper.readValue(newFile("jacksonAlbum.json"), Album.class);
                if(albumConf.equals(album)) {
                    
                    JsonNode node = mapper.readTree(new File("jacksonAlbum.json"));
                    ((ObjectNode) node.path("fileAudio")).remove(album.getFileAudio());
                    ((ObjectNode) node.path("titolo")).remove(album.getTitolo());
                    ((ObjectNode) node.path("durata")).remove(album.getDurata());
                    ((ObjectNode) node.path("genere")).remove(album.getGenere());
                    ((ObjectNode) node.path("numeroAscolti")).remove(album.getNumeroAscolti());
                    ((ObjectNode) node.path("artisti")).remove(album.getArtisti());
                    ((ObjectNode) node.path("brani")).remove(album.getBrani());

                    mapper.writeValue(new File("jacksonAlbum.json"), node);

                }
            }
        }
        catch(Exception AlbumDoesNotExistsException) {

        }
    }
    public void removeBrano(Brano brano) {
        try {
            Iterator it = mapper.readValues(new File("jacksonBrano.json"), Brano.class);
            while(it.hasNext()) {
                ObjectMapper mapper = new ObjectMapper();
                Brano branoConf = mapper.readValue(newFile("jacksonBrano.json"), Brano.class);
                if(branoConf.equals(brano)) {

                    JsonNode node = mapper.readTree(new File("jacksonBrano.json"));
                    ((ObjectNode) node.path("listaBrani")).remove(brano.getListaBrani());
                    ((ObjectNode) node.path("titolo")).remove(brano.getTitolo());
                    ((ObjectNode) node.path("annoPublicazione")).remove(brano.getAnnoPublicazione());
                    ((ObjectNode) node.path("brani")).remove(brano.getBrani());
                    ((ObjectNode) node.path("durata")).remove(brano.getDurata());

                    mapper.writeValue(new File("jacksonBrano.json"), node);

                }
            }
        }
        catch(Exception BranoDoesNotExistsException) {

        }
    }
}