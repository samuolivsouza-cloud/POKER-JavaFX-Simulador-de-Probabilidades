package com.poker;
import java.util.ArrayList;

public class Vencedor {
    
    public static ArrayList<Jogador> maoMaisForte(ArrayList<Jogador> jogadores,Mesa mesa){
        int melhorMao=1;
        

        ArrayList<Jogador> candidatos = new ArrayList<Jogador>();
        ArrayList<Jogador> Vencedor = new ArrayList<Jogador>();
        //olha qual a maior Mao
        for (Jogador jogador : jogadores) {
            if(jogador.getDadosMao().getForca()>=melhorMao){
                melhorMao = jogador.getDadosMao().getForca();
            }
        }
        //adiciona na lista os jogadores com maior mao
        for (Jogador jogador : jogadores) {
            if(jogador.getDadosMao().getForca() == melhorMao){
                candidatos.add(jogador);
            }
        }
        //Se mais de um jogador possui a maior mao olha por criterios de desempate
        if(candidatos.size()>1){
            Vencedor = desempate(candidatos);
        }
        else{
            //se for igual a um o numero de candidatos é o vencedor
            Vencedor = candidatos;
        }

        return Vencedor;

    }
    public static ArrayList<Jogador> desempate(ArrayList<Jogador> jogadores) {
        if (jogadores == null || jogadores.isEmpty()) {
            return new ArrayList<>();
        }

        ArrayList<Jogador> canditados = new ArrayList<>(jogadores);

        for (int i = 0; i < 5; i++) {
            int maiorCarta = -1;

            // 1. Acha a maior carta da posição i entre os candidatos atuais
            for (Jogador jogador : canditados) {
                ArrayList<Integer> cartas = jogador.getDadosMao().getMaiores5Cartas();
                if (i < cartas.size() && cartas.get(i) > maiorCarta) {
                    maiorCarta = cartas.get(i);
                }
            }

            // 2. Remove com segurança quem não tem a maior carta (substitui o loop de remoção)
            final int pos = i;
            final int maior = maiorCarta;
            canditados.removeIf(jogador -> {
                ArrayList<Integer> cartas = jogador.getDadosMao().getMaiores5Cartas();
                return pos >= cartas.size() || cartas.get(pos) != maior;
            });

            // Se sobrou apenas 1 vencedor, encerra
            if (canditados.size() == 1) {
                return canditados;
            }
        }

        return canditados;
    }
    public static int compararComDealer(Jogador jogador, Jogador dealer) {
        ForcaMao maoJogador = jogador.getDadosMao();
        ForcaMao maoDealer = dealer.getDadosMao();

        // 1. Compara a força geral da mão (ex: Full House (7) > Flush (6))
        if (maoJogador.getForca() > maoDealer.getForca()) {
            return 1; // Jogador ganhou
        }
        if (maoJogador.getForca() < maoDealer.getForca()) {
            return -1; // Dealer ganhou
        }

        // 2. Se a força for igual, desempata pelas 5 maiores cartas (índice 0 ao 4)
        ArrayList<Integer> cartasJogador = maoJogador.getMaiores5Cartas();
        ArrayList<Integer> cartasDealer = maoDealer.getMaiores5Cartas();

        int limite = Math.min(cartasJogador.size(), cartasDealer.size());

        for (int i = 0; i < limite; i++) {
            int cartaJ = cartasJogador.get(i);
            int cartaD = cartasDealer.get(i);

            if (cartaJ > cartaD) {
                return 1; // Jogador ganhou no desempate
            }
            if (cartaJ < cartaD) {
                return -1; // Dealer ganhou no desempate
            }
        }

        // 3. Passou pelas 5 cartas e tudo é igual
        return 0; // Empate
    }
}
