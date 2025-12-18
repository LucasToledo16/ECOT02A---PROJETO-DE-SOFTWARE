package br.edu.unifei.ecot12.projeto;

public abstract class Jutsu {
    private boolean proibido;
    private String rank;
    private int dano;
    private int cura;
    private int consumoChakra;
    private String efeito;
    private String nome;
    private Elemento elemento;

    
    public boolean isProibido() {
        return proibido;
    }

    public void setProibido(boolean proibido) {
        this.proibido = proibido;
    }

    public String getRank() {
        return rank;
    }

    public void setRank(String rank) {
        this.rank = rank;
    }

    public int getDano() {
        return dano;
    }

    public void setDano(int dano) {
        this.dano = dano;
    }

    public int getCura() {
        return cura;
    }

    public void setCura(int cura) {
        this.cura = cura;
    }

    public int getConsumoChakra() {
        return consumoChakra;
    }

    public void setConsumoChakra(int consumoChakra) {
        this.consumoChakra = consumoChakra;
    }

    public String getEfeito() {
        return efeito;
    }

    public void setEfeito(String efeito) {
        this.efeito = efeito;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Elemento getElemento() {
        return elemento;
    }

    public void setElemento(Elemento elemento) {
        this.elemento = elemento;
    }
    
    public void Executar() {
        System.out.println("Usando jutsu " + this.getNome());
    }

}
