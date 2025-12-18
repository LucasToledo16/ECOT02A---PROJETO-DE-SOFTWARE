package br.edu.unifei.ecot12.projeto;

import java.util.ArrayList;
import java.util.List;

public class Ninja extends Personagem {
    private int nivelChackra;
    private String armamento;
    private String rank;
    private List<Invocacao> invocacoes = new ArrayList<Invocacao>();
    private List<Jutsu> jutsus = new ArrayList<Jutsu>();
    
    
    public int getNivelChackra() {
        return nivelChackra;
    }

    public void setNivelChackra(int nivelChackra) {
        this.nivelChackra = nivelChackra;
    }

    public String getArmamento() {
        return armamento;
    }

    public void setArmamento(String armamento) {
        this.armamento = armamento;
    }

    public String getRank() {
        return rank;
    }

    public void setRank(String rank) {
        this.rank = rank;
    }

    public List<Invocacao> getInvocacoes() {
        return invocacoes;
    }

    public void setInvocacoes(List<Invocacao> invocacoes) {
        this.invocacoes = invocacoes;
    }

    public List<Jutsu> getJutsus() {
        return jutsus;
    }

    public void setJutsus(List<Jutsu> jutsus) {
        this.jutsus = jutsus;
    }

    public void addJuJutsu(Jutsu jutsu) {
        jutsus.add(jutsu);
    }

    public void usarJutsu(Jutsu jutsu) {
        System.out.println("Usando jutsu " + jutsu.getNome());
    }

}
