package com.poker;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Random;
import java.util.random.*;
public class Baralho{
    private ArrayList<Carta> deck ;
    private final Random random = new Random();
    public static int quantidadeCartas;

    public Baralho(){
        String [] tipos = {"C","O","P","E"};
        deck = new ArrayList<Carta>();

        for (String naipe : tipos ){

            for(int i=2;i<=14;i++){
                Carta novaCarta = new Carta(naipe, i);
                deck.add(novaCarta);
                quantidadeCartas++;
            }
        }
    }
    public Baralho(Jogador jogador,Mesa dealer){
        String[] tipos = {"C", "O", "P", "E"};
        this.deck = new ArrayList<Carta>();

        for (String naipe : tipos) {
            for (int i = 2; i <= 14; i++) {
                deck.add(new Carta(naipe, i));
            }
        }

        deck.removeAll(jogador.getMao());
        deck.removeAll(dealer.getMesa());
    }
    public Baralho(ArrayList<Jogador> jogadores,Mesa dealer){
        String[] tipos = {"C", "O", "P", "E"};
        this.deck = new ArrayList<Carta>();

        for (String naipe : tipos) {
            for (int i = 2; i <= 14; i++) {
                deck.add(new Carta(naipe, i));
            }
        }
        for (Jogador jogador : jogadores) {
            deck.removeAll(jogador.getMao());
        }
        deck.removeAll(dealer.getMesa());
    }
    public void imprimirBaralho(){
        System.out.println("========BARALHO ========");
        System.out.println("Quantidade Cartas : "+ quantidadeCartas);

        for (Carta carta : deck) {
            carta.imprimirCarta();
            System.out.println();
        }
    }
    public Carta sortearCarta(){
        int indice = random.nextInt(deck.size());
        Carta cartaSorteada = deck.get(indice);
        deck.remove(indice);
        quantidadeCartas--;
        return cartaSorteada;

    }
    
    public void resetarRapido(ArrayList<Carta> baralhoBase) {
        deck.clear();
        deck.addAll(baralhoBase); // Apenas copia os ponteiros das cartas já criadas
        Collections.shuffle(deck); // Embaralha
        quantidadeCartas = deck.size();
    }

    public ArrayList<Carta> getDeck(){
            return this.deck;
    }
        
}