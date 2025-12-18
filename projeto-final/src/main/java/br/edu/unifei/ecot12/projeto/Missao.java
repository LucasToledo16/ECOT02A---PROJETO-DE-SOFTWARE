package br.edu.unifei.ecot12.projeto;

import java.util.ArrayList;
import java.util.List;

public class Missao extends Observador {
    private String dificuldade;
    private String descricao;
    private String recompensa;
    private List<Time> times = new ArrayList<Time>();

    public List<Time> getTimes() {
        return times;
    }

    public void setTimes(List<Time> times) {
        this.times = times;
    }

    public String getDificuldade() {
        return dificuldade;
    }

    public void setDificuldade(String dificuldade) {
        this.dificuldade = dificuldade;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getRecompensa() {
        return recompensa;
    }

    public void setRecompensa(String recompensa) {
        this.recompensa = recompensa;
    }

    @Override
    public void comando(String comando) {
        comando = "Executar Missao " + descricao+" com o comando "+comando;
        System.out.println(comando);
    }

}
