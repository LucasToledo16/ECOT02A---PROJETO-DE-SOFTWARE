package br.edu.unifei.ecot12.projeto;

public class Ninjutsu extends Jutsu {
    private int alcance;
    private int tempoPreparo;

    public int getAlcance() {
        return alcance;
    }

    public void setAlcance(int alcance) {
        this.alcance = alcance;
    }

    public int getTempoPreparo() {
        return tempoPreparo;
    }

    public void setTempoPreparo(int tempoPreparo) {
        this.tempoPreparo = tempoPreparo;
    };

    public void executarNinjutsu() {
        System.out.println("Executando Ninjutsu " + this.getNome());
    }
}
