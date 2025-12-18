package br.edu.unifei.ecot12.projeto;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        // Criando objetos
        Aldeia konoha = new Aldeia();
        konoha.setNome("Konoha");
        konoha.setPopulacao(10000);
        konoha.setPais("País do Fogo");
        konoha.setLider("Hokage") ;

        Cla uchiha = new Cla();
        uchiha.setNome("Uchiha");
        uchiha.setHabilidade("Sharingan");
        uchiha.setAldeia(konoha);

        Ninja naruto = new Ninja();
        naruto.setNome("Naruto Uzumaki");
        naruto.setRank("Genin");
        naruto.setVila("Konoha");

        Ninja kakashi = new Ninja();
        kakashi.setNome("Kakashi Hatake");
        kakashi.setRank("Jounin");
        kakashi.setVila("Konoha");

        Sensei kakashi1 = new Sensei(kakashi);
        kakashi1.setNinja(kakashi);
        kakashi1.setAlunos(3);

        Time time7 = new Time();
        time7.setNumeroTime(7);
        time7.setSensei(kakashi1);
        time7.adicionarMembro("Naruto Uzumaki");
        time7.adicionarMembro("Sasuke Uchiha");
        time7.adicionarMembro("Sakura Haruno");
        time7.adicionarMembro("Kakashi Hatake");

        Missao missao = new Missao();
        missao.setDescricao("escoltar um carregamento");
        missao.setDificuldade("D");
        missao.setRecompensa("100 Ryo");
        List<Time> times = new ArrayList<>();
        times.add(time7);
        missao.setTimes(times);

        Organizacao akatsuki = new Organizacao();
        akatsuki.setNome("Akatsuki");
        akatsuki.setObjetivo("Capturar todas as Bijuus");
        akatsuki.setLider("Pain");
        akatsuki.setMembros(10);

        // Adicionando personagens à organização
        List<Personagem> personagens = new ArrayList<>();
        personagens.add(naruto);
        akatsuki.setPersonagens(personagens);

        // Adicionando clã à aldeia
        List<Cla> clas = new ArrayList<>();
        clas.add(uchiha);
        konoha.setClãs(clas);

        // Adicionando missões ao time
        List<Missao> missoes = new ArrayList<>();
        missoes.add(missao);
        time7.setMissoes(missoes);

        // Criando jutsus
        Elemento katon = new Elemento();
        katon.setTipo("Fogo");
        Elemento raiton = new Elemento();
        raiton.setTipo("raio");
        Elemento suiton = new Elemento();
        suiton.setTipo("água");
        Elemento doton = new Elemento();    
        doton.setTipo("terra");
        Elemento fuuton = new Elemento();
        fuuton.setTipo("vento");
        Elemento nenhum = new Elemento();

        Jutsu rasengan = new Ninjutsu();
        rasengan.setNome("Rasengan");
        rasengan.setElemento(nenhum);

        Jutsu rasenganShuriken = new Ninjutsu();
        rasenganShuriken.setNome("rasenganShuriken");
        rasenganShuriken.setElemento(fuuton);

        Jutsu kirin = new Ninjutsu();
        kirin.setNome("Kirin");
        kirin.setElemento(raiton);

        Jutsu furacaoDaFolha = new Taijutsu();
        furacaoDaFolha.setNome("furacao Da Folha");
        furacaoDaFolha.setElemento(nenhum);

        Jutsu sharingan = new Doujutsu();
        sharingan.setNome("Sharingan");
        sharingan.setElemento(nenhum);

        Jutsu tsukuyomi = new Genjutsu();
        tsukuyomi.setNome("Reino dos pesadelos");
        tsukuyomi.setElemento(nenhum);

        // Adicionando jutsus ao ninja
        List<Jutsu> jutsusNaruto = new ArrayList<>();
        jutsusNaruto.add(rasengan);
        jutsusNaruto.add(furacaoDaFolha);
        jutsusNaruto.add(rasenganShuriken);
        naruto.setJutsus(jutsusNaruto);

        List<Jutsu> jutsusSasuke = new ArrayList<>();
        jutsusSasuke.add(tsukuyomi);
        jutsusSasuke.add(sharingan);
        jutsusSasuke.add(kirin);

        Ninja sasuke = new Ninja();
        sasuke.setNome("Sasuke Uchiha");
        sasuke.setRank("Genin");
        sasuke.setVila("Konoha");
        sasuke.setJutsus(jutsusSasuke);

        // Criando outros personagens
        // Criando Samurai
        Samurai mifune = new Samurai();
        mifune.setNome("Mifune");
        mifune.setArmadura(5);
        mifune.setVila("País do Ferro");

        // Criando Invocação
        Invocacao gamakichi = new Invocacao();
        gamakichi.setCriatura("Sapo");
        gamakichi.setDuracao(30);

        // Criando Espadachim
        Espadachim Kisame = new Espadachim();
        Kisame.setNome("Kisame Hoshigaki");
        Kisame.setRank("Nukenin");
        Kisame.setVila("Kirigakure");
        Kisame.setTipoEspada("Saamehada");

        // Criando Sensorial
        Sensorial karin = new Sensorial();
        karin.setNome("Karin");
        karin.setRank("Chunin");
        karin.setVila("Kusagakure");

        // Criando ANBU
        Ambu itachi = new Ambu();
        itachi.setNome("Itachi Uchiha");
        itachi.setRank("Capitão");
        itachi.setVila("Konoha");

        // Criando Jinchuriki e Bijuu
        Biju kurama = new Biju();
        kurama.setNome("Kurama");
        

        Jinchuriki narutoJinchuriki = new Jinchuriki(kurama);
        narutoJinchuriki.setNome("Naruto Uzumaki");
        narutoJinchuriki.ativarModoBesta();
        narutoJinchuriki.setCaldas(9);

        // Criando Kage
        Kage hokage = new Kage(naruto);
        hokage.setGeracao(7);
        hokage.setReceptividade(10);

        hokage.addObservador(missao);
        hokage.addObservador(konoha);
        hokage.administrar("evitar combate");

        // Criando Batalha
        Batalha batalha = new Batalha();
        batalha.setLocal("Vale do Fim");
        batalha.adicionarPersonagem(naruto);
        batalha.adicionarPersonagem(sasuke);
        batalha.setDuracao(30);
        batalha.setObjetivo("Impedir Sasuke de se juntar a Orochimaru");
       // batalha.adicionarPersonagem(itachi);
        //batalha.adicionarPersonagem(Kisame);
        
        // Exibindo informações
        System.out.println("Aldeia: " + konoha.getNome());
        System.out.println("Clã: " + uchiha.getNome());
        System.out.println("Ninja: " + naruto.getNome());
        System.out.println("Sensei: " + kakashi1.getNinja().getNome());
        System.out.println("Time: " + time7.getNumeroTime());
        System.out.println("Missão: " + missao.getDescricao());
        System.out.println("Organização: " + akatsuki.getNome());
        System.out.println("Lider Organização: " + akatsuki.getLider());
        System.out.println("Bijuu: " + kurama.getNome());
        System.out.println("Jutsus de Naruto: ");
        for (Jutsu jutsu : naruto.getJutsus()) {
            System.out.println("- " + jutsu.getNome());
        }
        System.out.println("RasenShuriken: " + rasenganShuriken.getElemento().getTipo());
        System.out.println("Jutsus de Sasuke: ");
        for (Jutsu jutsu : sasuke.getJutsus()) {
            System.out.println("- " + jutsu.getNome());
        }
        System.out.println("Kirin: " + kirin.getElemento().getTipo());
        System.out.println("Samurai: " + mifune.getNome());
        System.out.println("Invocação: " + gamakichi.getCriatura());
        System.out.println("Espadachim: " + Kisame.getNome() + " com a espada " + Kisame.getTipoEspada());
        System.out.println("Sensorial: " + karin.getNome());
        System.out.println("ANBU: " + itachi.getNome());
        System.out.println("Jinchuriki: " + narutoJinchuriki.getNome());
        System.out.println("Numero de caldas da bijuu: " + narutoJinchuriki.getCaldas());

        System.out.println("Kage: " + hokage.getNinja().getNome());
        System.out.println("Batalha: " + batalha.getLocal());
        System.out.println("Duração da batalha: " + batalha.getDuracao() + " minutos");
        //membros da batalha
        for (Personagem personagem : batalha.getPersonagens()) {
            System.out.println("- " + personagem.getNome());
        }
        System.out.println("Objetivo da batalha: " + batalha.getObjetivo());
    }
}