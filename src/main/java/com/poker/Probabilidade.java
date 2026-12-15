package com.poker;
import java.util.ArrayList;

public class Probabilidade {
    public static final int NUMERO_SIMULACOES = 2000; //quanto maior o numero de simulacoes menor o erro

    public static String probabilidadeVitoriaJogador(Jogador player, Mesa dealer, int totalJogadores) {
        double[] probabilidade = new double[3]; // [0]=Vitória, [1]=Empate, [2]=Derrota
        double[] probPorMao = new double[11];   // Índices de 1 (Carta Alta) a 10 (Royal Flush)
        int[] contagemMaos = new int[11];


        int vitorias = 0;
        int empates = 0;
        int derrotas = 0;

        // Quantidade de oponentes ativos na mesa (excluindo o jogador principal)
        int qtdOponentes = Math.max(1, totalJogadores - 1);

        Baralho deck = new Baralho(player, dealer);
        // Cria uma cópia real da lista para não ser apagada pelo deck.clear()
        ArrayList<Carta> baralhoBase = new ArrayList<>(deck.getDeck());

        ArrayList<Jogador> candidatos = new ArrayList<>();

        for (int i = 0; i < NUMERO_SIMULACOES; i++) {
            deck.resetarRapido(baralhoBase);

            // 1. Cria uma mesa simulada com as cartas já reveladas e completa até 5 cartas
            Mesa mesaSimulada = new Mesa();
            mesaSimulada.getMesa().addAll(dealer.getMesa());
            while (mesaSimulada.getMesa().size() < 5) {
                mesaSimulada.getMesa().add(deck.sortearCarta());
            }

            // 2. Cria uma cópia do player principal para calcular a força com a mesa simulada
            Jogador playerSimulado = new Jogador(player.getMao(), player.getNome());
            playerSimulado.atualizarForcaMao(mesaSimulada.getMesa());

            // Registra qual jogo (1 a 10) o jogador formou nesta simulação
            int forcaObtida = playerSimulado.getDadosMao().getForca();
            if (forcaObtida >= 1 && forcaObtida <= 10) {
                contagemMaos[forcaObtida]++;
            }

            // 3. Cria dinamicamente os oponentes simulados e calcula a força deles
            candidatos.clear();
            candidatos.add(playerSimulado);

            for (int o = 1; o <= qtdOponentes; o++) {
                Jogador oponente = new Jogador(deck, "Oponente " + o);
                oponente.atualizarForcaMao(mesaSimulada.getMesa());
                candidatos.add(oponente);
            }

            // 4. Avalia quem venceu a simulação
            ArrayList<Jogador> vencedores = Vencedor.maoMaisForte(candidatos, mesaSimulada);

            // Verifica se a mesa (board) empatou com o melhor jogo
            Jogador mesaJogador = new Jogador(mesaSimulada);
            int resultadoContraMesa = Vencedor.compararComDealer(vencedores.get(0), mesaJogador);

            if (resultadoContraMesa == 0) {
                // Todos empataram jogando apenas com as cartas da mesa (Split Pot)
                empates++;
            } else if (vencedores.size() == 1 && vencedores.get(0) == playerSimulado) {
                vitorias++;
            } else if (vencedores.contains(playerSimulado)) {
                empates++;
            } else {
                derrotas++;
            }
        }

        // Calcula as porcentagens finais APENAS UMA VEZ após o fim das simulações
        probabilidade[0] = (double) vitorias / NUMERO_SIMULACOES;
        probabilidade[1] = (double) empates / NUMERO_SIMULACOES;
        probabilidade[2] = (double) derrotas / NUMERO_SIMULACOES;

        for (int forca = 1; forca <= 10; forca++) {
            probPorMao[forca] = (double) contagemMaos[forca] / NUMERO_SIMULACOES;
        }

        // Exibe os resultados formatados no console
        StringBuilder sbVitoria = new StringBuilder();
        
        sbVitoria.append(String.format("VITÓRIA : %6.2f%%\n", probabilidade[0] * 100.0));
        sbVitoria.append(String.format("EMPATE  : %6.2f%%\n", probabilidade[1] * 100.0));
        sbVitoria.append(String.format("DERROTA : %6.2f%%\n", probabilidade[2] * 100.0));

        // 2ª parte: Probabilidades específicas de cada mão
        String textoMaos = imprimirProbabilidadesMaos(probPorMao);

        // Retorna tudo junto separado pelo caractere "*"
        return sbVitoria.toString() + "*" + textoMaos;
    }
    public static String probabilidadeVitoriaEspectador(ArrayList<Jogador> jogadores, Mesa dealer,int totalJogadores){
        int[][] estatisticasJogadores = new int[6][3]; //6 linhas de Jogador e 3 colunas com resultados(0-vitoria,1-Empate,2-Derrota)
        double[][] probabilidadesJogadores = new double[6][3]; 

        Baralho deck = new Baralho(jogadores,dealer);

        ArrayList<Carta> baralhoBase = new ArrayList<>(deck.getDeck());

        for(int i=0;i< NUMERO_SIMULACOES;i++){
            deck.resetarRapido(baralhoBase);

            //Cria uma Mesa nova a cada simulação e adiciona as cartas que faltam pra ter 5 cartas.
            Mesa mesaSimulada = new Mesa();
            mesaSimulada.getMesa().addAll(dealer.getMesa());
            while(mesaSimulada.getMesa().size() <5){
                mesaSimulada.getMesa().add(deck.sortearCarta());
            }

            for (Jogador j : jogadores) {
                j.atualizarForcaMao(mesaSimulada.getMesa());
            }
            

            ArrayList<Jogador> vencedores = Vencedor.maoMaisForte(jogadores, mesaSimulada);

            Jogador mesaJogador = new Jogador(mesaSimulada);

            int quantidadeVencedores = vencedores.size();
            // Basta comparar o primeiro vencedor com a mesa, pois todos em 'vencedores' têm a mesma força
            int compararComDealer = Vencedor.compararComDealer(vencedores.get(0), mesaJogador);

            for (int j = 0; j < totalJogadores; j++) {
                boolean estaNosVencedores = vencedores.contains(jogadores.get(j));

                if (!estaNosVencedores) {
                    // Não tem a mão mais forte da mesa: é derrota garantida
                    estatisticasJogadores[j][2]++; // +1 derrota
                } else if (quantidadeVencedores == 1 && compararComDealer == 1) {
                    // Único vencedor e superou as cartas comunitárias
                    estatisticasJogadores[j][0]++; // +1 vitória
                } else {
                    // Está entre os vencedores, mas dividiu o pote (quantidadeVencedores > 1)
                    // OU empatou com a mesa (compararComDealer == 0)
                    estatisticasJogadores[j][1]++; // +1 empate
                }
            }
        }
        for (int i = 0; i < totalJogadores; i++) {
            probabilidadesJogadores[i][0] = (double) estatisticasJogadores[i][0] / NUMERO_SIMULACOES; // Vitória
            probabilidadesJogadores[i][1] = (double) estatisticasJogadores[i][1] / NUMERO_SIMULACOES; // Empate
            probabilidadesJogadores[i][2] = (double) estatisticasJogadores[i][2] / NUMERO_SIMULACOES; // Derrota
        }

        // 2. Cria um array com os índices dos jogadores ativos [0, 1, ..., totalJogadores - 1]
        int[] ordemJogadores = new int[totalJogadores];
        for (int i = 0; i < totalJogadores; i++) {
            ordemJogadores[i] = i;
        }

        // 3. Ordena os índices em ordem decrescente pela probabilidade de VITÓRIA (coluna 0)
        for (int i = 0; i < totalJogadores - 1; i++) {
            for (int j = i + 1; j < totalJogadores; j++) {
                int idxA = ordemJogadores[i];
                int idxB = ordemJogadores[j];

                if (probabilidadesJogadores[idxB][0] > probabilidadesJogadores[idxA][0]) {
                    int temp = ordemJogadores[i];
                    ordemJogadores[i] = ordemJogadores[j];
                    ordemJogadores[j] = temp;
                }
            }
        }

        // 4. Monta a String ordenada de cima para baixo
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < totalJogadores; i++) {
            int idx = ordemJogadores[i];
            String nome = jogadores.get(idx).getNome();

            double vitoria = probabilidadesJogadores[idx][0] * 100.0;
            double derrota = probabilidadesJogadores[idx][2] * 100.0;
            double empate  = probabilidadesJogadores[idx][1] * 100.0;

            sb.append(String.format(
                "%s : Vitoria = %.2f%% // Derrota = %.2f%% // Empate = %.2f%%\n",
                nome, vitoria, derrota, empate
            ));
        }
        for (Jogador j : jogadores) {
            j.atualizarForcaMao(dealer.getMesa());
        }

        return sb.toString();

    }

    public static String imprimirProbabilidadesMaos(double[] probPorMao) {
        if (probPorMao == null || probPorMao.length < 11) {
            return "Vetor de probabilidades inválido.";
        }

        String[] nomesMaos = {
            "",               // Índice 0 (não utilizado)
            "Carta Alta",     // Índice 1
            "Par",            // Índice 2
            "Dois Pares",     // Índice 3
            "Trinca",         // Índice 4
            "Sequência",      // Índice 5
            "Flush",          // Índice 6
            "Full House",     // Índice 7
            "Quadra",         // Índice 8
            "Straight Flush", // Índice 9
            "Royal Flush"     // Índice 10
        };

        StringBuilder sb = new StringBuilder();
        
        for (int i = 10; i >= 1; i--) {
            double porcentagem = probPorMao[i] * 100.0;
            sb.append(String.format("%-15s : %6.2f%%\n", nomesMaos[i], porcentagem));
        }
        
        sb.append("==================================");

        return sb.toString();
    }
}