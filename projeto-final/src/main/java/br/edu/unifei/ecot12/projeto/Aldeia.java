package br.edu.unifei.ecot12.projeto;

import java.util.ArrayList;
import java.util.List;

public class Aldeia extends Observador {
    private String nome;
    private int populacao;
    private String pais;
    private String lider;
    private List<Cla> clãs = new ArrayList<Cla>();

    public List<Cla> getClãs() {
        return clãs;
    }

    public void setClãs(List<Cla> clãs) {
        this.clãs = clãs;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getPopulacao() {
        return populacao;
    }

    public void setPopulacao(int populacao) {
        this.populacao = populacao;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }

    public String getLider() {
        return lider;
    }

    public void setLider(String lider) {
        this.lider = lider;
    }

    @Override
    public void comando(String comando) {
        comando = "Seguir as ordens do kage com o comando "+comando;
        System.out.println(comando);
    }

}
