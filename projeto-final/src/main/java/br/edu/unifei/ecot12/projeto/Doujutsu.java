package br.edu.unifei.ecot12.projeto;

public class Doujutsu extends Jutsu {
    private String tipo;
    private String habilidade;
    private boolean kekenGenkai;

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getHabilidade() {
        return habilidade;
    }

    public void setHabilidade(String habilidade) {
        this.habilidade = habilidade;
    }

    public boolean isKekenGenkai() {
        return kekenGenkai;
    }

    public void setKekenGenkai(boolean kekenGenkai) {
        this.kekenGenkai = kekenGenkai;
    }

    public void executarDoujutsu() {
        System.out.println("Executando doujutsu " + getNome());
    }
}
