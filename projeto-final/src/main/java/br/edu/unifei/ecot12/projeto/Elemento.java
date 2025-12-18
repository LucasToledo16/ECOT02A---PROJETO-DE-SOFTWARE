package br.edu.unifei.ecot12.projeto;

public class Elemento {
    private String tipo;

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public void ativarElemento() {
        System.out.println("Ativando elemento " + tipo);
    }
    
}
