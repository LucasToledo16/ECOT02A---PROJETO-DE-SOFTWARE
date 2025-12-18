package br.edu.unifei.ecot12.projeto;

public class Taijutsu extends Jutsu {
    private int forcaFisica;
    private int velocidade;
    private boolean riscoAutoDano;

    public int getForcaFisica() {
        return forcaFisica;
    }

    public void setForcaFisica(int forcaFisica) {
        this.forcaFisica = forcaFisica;
    }

    public int getVelocidade() {
        return velocidade;
    }

    public void setVelocidade(int velocidade) {
        this.velocidade = velocidade;
    }

    public boolean isRiscoAutoDano() {
        return riscoAutoDano;
    }

    public void setRiscoAutoDano(boolean riscoAutoDano) {
        this.riscoAutoDano = riscoAutoDano;
    }

    public void executarTaijutsu() {
        System.out.println("Executando Taijutsu");
    }
}
