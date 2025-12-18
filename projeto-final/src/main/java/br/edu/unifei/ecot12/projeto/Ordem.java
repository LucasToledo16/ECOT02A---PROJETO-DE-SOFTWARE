package br.edu.unifei.ecot12.projeto;

import java.util.ArrayList;
import java.util.List;

public abstract class Ordem {
    private List<Observador> observadores = new ArrayList<Observador>();

    public void addObservador(Observador observador){
        observadores.add(observador);
    }
    public void notifica(String comando){
        for(Observador observador : observadores){
            System.out.println("Notificando observador");
            observador.comando(comando);
        }
    }
}
