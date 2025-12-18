package br.edu.unifei.ecot12.projeto;

public class Invocacao {
    private String criatura;
    private int duracao;

    public String getCriatura() {
        return criatura;
    }

    public void setCriatura(String criatura) {
        this.criatura = criatura;
    }

    public int getDuracao() {
        return duracao;
    }

    public void setDuracao(int duracao) {
        this.duracao = duracao;
    }

    public void Invocar() {
        System.out.println("Invocando " + criatura + " por " + duracao + " segundos.");
    }
}
