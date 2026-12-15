package com.poker;
import java.util.ArrayList;

public class Mesa {
    private ArrayList<Carta> mesa;
    

    public Mesa(){
        mesa = new ArrayList<Carta>();
    }
    public void flop(Baralho deck){
        mesa.add(deck.sortearCarta());
        mesa.add(deck.sortearCarta());
        mesa.add(deck.sortearCarta());
        
    }
    public void turn(Baralho deck){
        mesa.add(deck.sortearCarta());
    }
    public void river(Baralho deck){
        mesa.add(deck.sortearCarta());
    }
    public void imprimirMesa(){
        System.out.println("=============MESA============");
        if(mesa.size() == 0){
            System.out.println("----------Mesa Vazia -------");
        }
        for (Carta carta : mesa) {
            carta.imprimirCarta();
        }

        System.out.println("\n=============================");
    }
    public ArrayList<Carta> getMesa(){
        return  this.mesa;
    }
}
