package br.edu.unifei.ecot12.projeto;

public class Jinchuriki extends Ninja{
    private int caldas;
    private Biju biju;
    public Jinchuriki(Biju biju){
        this.biju = biju;
    }
    public void ativarModoBesta(){
        biju.modoBesta();
    }
    public int getCaldas() {
        return caldas;
    }

    public void setCaldas(int caldas) {
        this.caldas = caldas;
    }
    
}
