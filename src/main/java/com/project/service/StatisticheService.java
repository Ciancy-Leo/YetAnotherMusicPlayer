package com.project.service;

public interface StatisticheService{

    public int getTempoTotaleAscolto();
    public void addTempoTotaleAscolto();
    public void numeroAscolti();
    public List<Brano> topBrani(int n);
    public List<Artista> topArtisti(int n);
    public List<Brano> suggerimenti(int n);
}