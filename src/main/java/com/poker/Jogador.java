package com.poker;
import java.lang.reflect.Array;
import java.util.ArrayList;

public class Jogador {
    private String nome;
    private ArrayList<Carta> mao;
    private ForcaMao dadosMao;

    public Jogador(Baralho deck,String nome){

        this.nome = nome;


        mao = new ArrayList<Carta>();


        mao.add(deck.sortearCarta());
        mao.add(deck.sortearCarta());

        dadosMao = new ForcaMao(mao);
        
    }
    public Jogador(Mesa mesa){
        this.nome = "DEALER";
        dadosMao = new ForcaMao(mesa.getMesa());
        mao = mesa.getMesa();
    }
    public Jogador(ArrayList<Carta> maoExistente, String nome) {
        this.nome = nome;
        this.mao = new ArrayList<>();
        if (maoExistente != null) {
            this.mao.addAll(maoExistente);
        }
        this.dadosMao = new ForcaMao(this.mao); // Garante que dadosMao não fique null
    }
    public void atualizarForcaMao(ArrayList<Carta> mesa){
        ArrayList<Carta> maoCompleta= new ArrayList<Carta>();
        
        maoCompleta.addAll(mao);

        if(mesa.size() != 0){
            maoCompleta.addAll(mesa);
        }

        dadosMao.atualizar(maoCompleta);
    }
    public void imprimirMao(){
        int forca = dadosMao.getForca();
        String classificacao = null;

        if (forca == 10) {
            classificacao = "Royal Flush";
        } else if (forca == 9) {
            classificacao = "Straight Flush";
        } else if (forca == 8) {
            classificacao = "Quadra";
        } else if (forca == 7) {
            classificacao = "Full House";
        } else if (forca == 6) {
            classificacao = "Flush";
        } else if (forca == 5) {
            classificacao = "Sequência";
        } else if (forca == 4) {
            classificacao = "Trinca";
        } else if (forca == 3) {
            classificacao = "Dois Pares";
        } else if (forca == 2) {
            classificacao = "Par";
        } else if (forca == 1) {
            classificacao = "Carta Alta";
        } 


        System.out.println("===MÃO JOGADOR : "+ forca + classificacao + " =====");
        mao.get(0).imprimirCarta();
        mao.get(1).imprimirCarta();
        System.out.println();
        
    }
    public ForcaMao getDadosMao(){
        return this.dadosMao;
    }
    public String getNome(){
        return this.nome;
    }
    public ArrayList<Carta> getMao(){
        return this.mao;
    }
}
