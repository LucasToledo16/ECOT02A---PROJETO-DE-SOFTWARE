package br.edu.unifei.ecot12.projeto;

import java.util.ArrayList;
import java.util.List;

public abstract class Personagem {
    private String nome;;
    private int idade;
    private String sexo;
    private String vila;
    private List<Batalha> batalhas = new ArrayList<Batalha>();
    private List<Artefato> artefatos = new ArrayList<Artefato>();   


    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getVila() {
        return vila;
    }

    public void setVila(String vila) {
        this.vila = vila;
    }

    public List<Batalha> getBatalhas() {
        return batalhas;
    }
    public void setBatalhas(List<Batalha> batalhas) {
        this.batalhas = batalhas;
    }

    public List<Artefato> getArtefatos() {
        return artefatos;
    }

    public void setArtefatos(List<Artefato> artefatos) {
        this.artefatos = artefatos;
    }

    public void addArtefato(Artefato artefato) {
        artefatos.add(artefato);
    }

    public void addBatalha(Batalha batalha) {
        batalhas.add(batalha);
    }
    public void atacar() {
        System.out.println("Atacando");
    }
    public void defender() {
        System.out.println("Defendendo");
    }
    
}
