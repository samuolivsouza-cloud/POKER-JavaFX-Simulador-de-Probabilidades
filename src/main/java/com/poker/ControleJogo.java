package com.poker;
import com.poker.TelaPoker;
import java.util.ArrayList;
import java.util.Scanner;

public class ControleJogo {
    private int numeroJogadores;
    private int faseJogo; //0-Nao comecou //1-Pre Flop // 2-Flop //3-Turn //4-River
    private Mesa dealer;
    private Baralho deck;
    private ArrayList<Jogador> jogadores;

    public ControleJogo(){
        this.faseJogo = 0;
        this.numeroJogadores=0;
        this.jogadores = new ArrayList<Jogador>();
    }
    public void iniciarJogo(int numeroJogadores){
        faseJogo=1;
        this.numeroJogadores = numeroJogadores;
        jogadores = new ArrayList<Jogador>();

        deck = new Baralho();
        dealer= new Mesa();

        for(int i=0;i<numeroJogadores;i++){
            Jogador novoJogador = new Jogador(deck,"Jogador "+(i+1));
            jogadores.add(novoJogador);
        }
        this.atualizarForcaMao();
        
        
    }
    public void resetar(int numeroJogadores){
        this.numeroJogadores=numeroJogadores;
        faseJogo=1;
        dealer = new Mesa();
        deck = new Baralho();
        jogadores.clear();
        for(int i=0;i<numeroJogadores;i++){
            Jogador novoJogador = new Jogador(deck,"Jogador "+(i+1));
            jogadores.add(novoJogador);
        }
        this.atualizarForcaMao();
       
        
    }
    public void flop(){
        faseJogo++;
        dealer.flop(deck);
        this.atualizarForcaMao();
    }
    public void river(){
        faseJogo++;
        dealer.river(deck);
        this.atualizarForcaMao();
    }
    public void turn(){
        faseJogo++;
        dealer.turn(deck);
        this.atualizarForcaMao();
    }
    public void atualizarForcaMao(){
        for (Jogador jogador : jogadores) {
        jogador.atualizarForcaMao(dealer.getMesa());
       }
    }
    public int getNumeroJogadores(){
        return numeroJogadores;
    }
    public int getFaseJogo(){
        return faseJogo;
    }
    public Mesa getDealer(){
        return dealer;
    }
    public Baralho getDeck(){
        return deck;
    }
    public ArrayList<Jogador> getjJogadores(){
        return jogadores;
    }
}
