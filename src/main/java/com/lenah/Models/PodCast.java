package com.lenah.Models;

import java.util.List;

public class PodCast extends Audio{
    
    private List<Convidado> convidados; 

    private String topico;

    public List<Convidado> getConvidados() {
        return convidados;
    }

    public void setConvidados(List<Convidado> convidados) {
        this.convidados = convidados;
    }

    public String getTopico() {
        return topico;
    }

    public void setTopico(String topico) {
        this.topico = topico;
    }

    public PodCast(List<Convidado> convidados, String topico) {
        this.convidados = convidados;
        this.topico = topico;
    }

    @Override
    public String toString() {
        return "PodCast [convidados=" + convidados + ", topico=" + topico + ", getConvidados()=" + getConvidados()
                + ", getTitulo()=" + getTitulo() + ", getDuracao()=" + getDuracao() + ", getTopico()=" + getTopico()
                + ", getTotalReproducoes()=" + getTotalReproducoes() + ", getCurtidas()=" + getCurtidas()
                + ", getClassificacao()=" + getClassificacao() + ", getClass()=" + getClass() + ", hashCode()="
                + hashCode() + ", toString()=" + super.toString() + "]";
    }
    

}
