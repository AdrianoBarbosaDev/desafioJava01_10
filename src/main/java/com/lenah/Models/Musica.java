package com.lenah.Models;

public class Musica extends Audio {

    private String artista;

    private boolean temVideoclipe;

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public boolean isTemVideoclipe() {
        return temVideoclipe;
    }

    public void setTemVideoclipe(boolean temVideoclipe) {
        this.temVideoclipe = temVideoclipe;
    }

    
}
