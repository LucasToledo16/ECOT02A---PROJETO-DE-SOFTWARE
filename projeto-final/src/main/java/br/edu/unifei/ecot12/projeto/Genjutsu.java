package br.edu.unifei.ecot12.projeto;

public class Genjutsu extends Jutsu{
    private String sentidoAfetado;

    public String getSentidoAfetado() {
        return sentidoAfetado;
    }

    public void setSentidoAfetado(String sentidoAfetado) {
        this.sentidoAfetado = sentidoAfetado;
    }
    
    public void exercutarGenjutsu(Genjutsu genjutsu) {
        System.out.println("Usando genjutsu " + genjutsu.getNome());
    }
}
