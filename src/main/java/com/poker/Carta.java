package com.poker;
public class Carta{
    //Convenções Valete = 11, Dama = 12, Rei = 13, A = 14
    private String naipe;
    private int valor;

    public Carta(String naipe,int valor){
        this.naipe = naipe;
        this.valor = valor;
    }
    public String getNaipe(){
        return this.naipe;
    }
    public int getValor(){
        return this.valor;
    }
    public void imprimirCarta(){
        
        if(valor>=11){
            String[] familiaReal = {"J","Q","K","A"};

            System.out.print(familiaReal[this.valor - 11]+"-"+this.naipe+" /");
        }else{
             System.out.print(this.valor+"-" +this.naipe+" /");
        }

    }
    @Override
    public boolean equals(Object obj) {
        // 1. Verifica se são exatamente a mesma referência na memória
        if (this == obj) {
            return true;
        }
        
        // 2. Verifica se o objeto passado é nulo ou de outra classe
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        
        // 3. Converte o objeto para Carta e compara o valor e o naipe
        Carta outraCarta = (Carta) obj;
        return this.valor == outraCarta.getValor() && 
            this.naipe != null && this.naipe.equals(outraCarta.getNaipe());
    }

}