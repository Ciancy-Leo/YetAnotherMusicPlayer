package com.project.domain;

import java.util.List;
import java.util.Map;

public class Catalogo<T extends Ricercabile>
{
    Map<String,T> elementi;

    public void add(T elemento){
        this.elementi.put(elemento.getId(), elemento);
    }
    public void  remove(String id){
        this.elementi.remove(id);
    }
    public List<T> trova(String id){}
    public List<T> cerca(String testo){}
    public List<T> tutti(){}
}