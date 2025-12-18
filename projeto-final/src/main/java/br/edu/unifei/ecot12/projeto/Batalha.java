package br.edu.unifei.ecot12.projeto;

import java.util.ArrayList;
import java.util.List;

public class Batalha {
    private int duracao;
    private String nome;
    private String vilasEnvolvidas;
    private String objetivo;
    private String local;
    private List<Personagem> personagens = new ArrayList<Personagem>();
    
    public int getDuracao() {
        return duracao;
    }
    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }
    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public String getVilasEnvolvidas() {
        return vilasEnvolvidas;
    }
    public void setVilasEnvolvidas(String vilasEnvolvidas) {
        this.vilasEnvolvidas = vilasEnvolvidas;
    }
    public String getObjetivo() {
        return objetivo;
    }
    public void setObjetivo(String objetivo) {
        this.objetivo = objetivo;
    }
    public String getLocal() {
        return local;
    }
    public void setLocal(String local) {
        this.local = local;
    }
    public List<Personagem> getPersonagens() {
        return personagens;
    }
    public void setPersonagens(List<Personagem> personagens) {
        this.personagens = personagens;
    }
    public void adicionarPersonagem(Personagem personagem){
        personagens.add(personagem);
        //System.out.println("Adicionando personagem " + personagem.getNome());
    }
    
}
