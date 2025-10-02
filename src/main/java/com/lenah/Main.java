package com.lenah;

import java.util.ArrayList;
import java.util.List;

import com.lenah.Models.Convidado;
import com.lenah.Models.PodCast;

public class Main {
    public static void main(String[] args) {
        System.out.println("Implementação simples de polimorfismo, herança e afins:");

        List<Convidado> teste = new ArrayList<Convidado>();
        Convidado convidado = new Convidado();
        convidado.setNome("Kate");
        convidado.setProfissao("Fazendeira");

        Convidado convidado2 = new Convidado();
        convidado2.setNome("Nea");
        convidado2.setProfissao("Mecanica");
        teste.add(convidado);
        teste.add(convidado2);


        PodCast pod = new PodCast(teste, "Internet");
        System.out.println(pod.toString());

    }
}