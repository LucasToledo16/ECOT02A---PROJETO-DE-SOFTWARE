package br.edu.unifei.ecot12.projeto;

public class Kage extends Ordem{
    private int geracao;
    private String conselheiro;
    private int receptividade;
    private String posicaoPolitica;
    private Ninja ninja;

    
    
    public Kage(Ninja ninja){
        this.ninja = ninja;
    }

    public int getGeracao() {
        return geracao;
    }
    public void setGeracao(int geracao) {
        this.geracao = geracao;
    }
    public String getConselheiro() {
        return conselheiro;
    }
    public void setConselheiro(String conselheiro) {
        this.conselheiro = conselheiro;
    }
    public int getReceptividade() {
        return receptividade;
    }
    public void setReceptividade(int receptividade) {
        this.receptividade = receptividade;
    }
    public String getPosicaoPolitica() {
        return posicaoPolitica;
    }
    public void setPosicaoPolitica(String posicaoPolitica) {
        this.posicaoPolitica = posicaoPolitica;
    }

    public void administrar(String comando){
        System.out.println("Administrar a vila");
        notifica(comando);
    }

    public Ninja getNinja() {
        return ninja;
    }

    public void setNinja(Ninja ninja) {
        this.ninja = ninja;
    }
    
}
