package br.edu.unifei.ecot12.projeto;

import java.util.ArrayList;
import java.util.List;

public class Time extends Observador{
    private String integrante;
    private int numeroTime;
    private Sensei sensei;
    private List<Missao> missoes = new ArrayList<Missao>();

    
    public String getIntegrante() {
        return integrante;
    }
    public void setIntegrante(String integrante) {
        this.integrante = integrante;
    }
    public int getNumeroTime() {
        return numeroTime;
    }
    public void setNumeroTime(int numeroTime) {
        this.numeroTime = numeroTime;
    }
    public Sensei getSensei() {
        return sensei;
    }
    public void setSensei(Sensei sensei) {
        this.sensei = sensei;
    }

    public void adicionarMembro(String membro){
        integrante = integrante +", "+membro;
        System.out.println("Adicionando membro " + membro);
    }
    public List<Missao> getMissoes() {
        return missoes;
    }
    public void setMissoes(List<Missao> missoes) {
        this.missoes = missoes;
    }
    @Override
    public void comando(String comando) {
        comando = "Integrantes " + integrante+ " seguindo o comando "+comando;  
        System.out.println(comando);
    }
     
}
