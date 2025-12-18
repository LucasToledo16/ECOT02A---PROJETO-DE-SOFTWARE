package br.edu.unifei.ecot12.projeto;

public class Sensei {
    private int alunos;
    private Ninja ninja;
    private Time time;

    
    public Sensei(Ninja ninja){
        this.ninja = ninja;
    }

    public int getAlunos() {
        return alunos;
    }

    public void setAlunos(int alunos) {
        this.alunos = alunos;
    }

    public void ensinar(){
        System.out.println("Ensinar jutsus");
    }

    public Ninja getNinja() {
        return ninja;
    }

    public void setNinja(Ninja ninja) {
        this.ninja = ninja;
    }

    public Time getTime() {
        return time;
    }

    public void setTime(Time time) {
        this.time = time;
    }
    
    
}   
