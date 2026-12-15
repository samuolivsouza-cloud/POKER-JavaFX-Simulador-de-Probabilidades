package com.poker;
import java.util.ArrayList;
import java.util.Collections;

public class ForcaMao {

    // Atributos de instância (guardam o resultado da análise do objeto)
    private int forca;
    private ArrayList<Integer> maiores5Cartas;

    // Construtor: ao criar o objeto passando a mão, ele já calcula e armazena os dados
    public ForcaMao(ArrayList<Carta> mao) {
        this.maiores5Cartas = new ArrayList<>();
        this.forca = analisarMao(mao);
    }
    public void atualizar(ArrayList<Carta> mao) {
        this.maiores5Cartas.clear();   // 1. Apaga os dados da rodada anterior
        this.forca = analisarMao(mao); // 2. Recalcula a força com a lista atualizada
    }

    // Getters para acessar os valores armazenados
    public int getForca() {
        return this.forca;
    }

    public ArrayList<Integer> getMaiores5Cartas() {
        return this.maiores5Cartas;
    }

    // Método interno que realiza todo o cálculo
    public int analisarMao(ArrayList<Carta> mao) {
        this.maiores5Cartas.clear();

        if (mao == null || mao.isEmpty()) {
            return 0; // Mão nula ou vazia
        }

        int[] quantidadeValores = calcularQuantidadesValores(mao);
        int[] quantidadeNipes = calcularQuantidadesNipes(mao);

        // TRATAMENTO PARA PRÉ-FLOP / MÃOS COM MENOS DE 5 CARTAS
        if (mao.size() < 5) {
            // 1. Checa Par (força 2)
            for (int i = 12; i >= 0; i--) {
                if (quantidadeValores[i] == 2) {
                    int valorPar = i + 2;
                    this.maiores5Cartas.add(valorPar);
                    this.maiores5Cartas.add(valorPar);
                    // Adiciona cartas restantes que existirem
                    for (int k = 12; k >= 0; k--) {
                        if (k != i && quantidadeValores[k] > 0) {
                            this.maiores5Cartas.add(k + 2);
                        }
                    }
                    return 2;
                }
            }
            // 2. Carta Alta (força 1)
            for (int i = 12; i >= 0; i--) {
                if (quantidadeValores[i] > 0) {
                    this.maiores5Cartas.add(i + 2);
                }
            }
            return 1;
        }

        String[] tipos = {"C", "E", "O", "P"};

        boolean sequencia = false;
        boolean flush = false;
        int cartaAltaSequencia = 0;
        int cartaAltaFlush = 0;
        String naipeFlush = "";

        // 1. CALCULA FLUSH
        for (int i = 0; i <= 3; i++) {
            if (quantidadeNipes[i] >= 5) {
                flush = true;
                naipeFlush = tipos[i];
                for (Carta carta : mao) {
                    if (carta.getNaipe().equals(tipos[i]) && carta.getValor() > cartaAltaFlush) {
                        cartaAltaFlush = carta.getValor();
                    }
                }
            }
        }

        // 2. CALCULA SEQUÊNCIA GERAL
        for (int i = 0; i <= 8; i++) {
            boolean seguiu = true;
            for (int j = i; j < i + 5; j++) {
                if (quantidadeValores[j] == 0) {
                    seguiu = false;
                    break;
                }
            }
            if (seguiu) {
                sequencia = true;
                cartaAltaSequencia = (i + 4) + 2;
            }
        }

        // Sequência baixa com Ás (A-2-3-4-5)
        boolean sequenciaBaixaGeral = false;
        if (!sequencia && quantidadeValores[12] > 0 && quantidadeValores[0] > 0 
                && quantidadeValores[1] > 0 && quantidadeValores[2] > 0 && quantidadeValores[3] > 0) {
            sequencia = true;
            sequenciaBaixaGeral = true;
            cartaAltaSequencia = 5;
        }

        // 3. ROYAL FLUSH E STRAIGHT FLUSH
        if (flush) {
            int[] quantidadeValoresFlush = new int[13];
            for (Carta carta : mao) {
                if (carta.getNaipe().equals(naipeFlush)) {
                    quantidadeValoresFlush[carta.getValor() - 2]++;
                }
            }

            for (int i = 0; i <= 8; i++) {
                boolean sequenciaNoFlush = true;
                for (int j = i; j < i + 5; j++) {
                    if (quantidadeValoresFlush[j] == 0) {
                        sequenciaNoFlush = false;
                        break;
                    }
                }

                if (sequenciaNoFlush) {
                    int cartaAltaSF = (i + 4) + 2;
                    for (int v = cartaAltaSF; v > cartaAltaSF - 5; v--) {
                        this.maiores5Cartas.add(v);
                    }
                    return (cartaAltaSF == 14) ? 10 : 9;
                }
            }

            // Straight Flush Baixo (A-2-3-4-5)
            if (quantidadeValoresFlush[12] > 0 && quantidadeValoresFlush[0] > 0 
                    && quantidadeValoresFlush[1] > 0 && quantidadeValoresFlush[2] > 0 && quantidadeValoresFlush[3] > 0) {
                this.maiores5Cartas.add(5);
                this.maiores5Cartas.add(4);
                this.maiores5Cartas.add(3);
                this.maiores5Cartas.add(2);
                this.maiores5Cartas.add(14);
                return 9;
            }
        }

        // 4. QUADRA (FORÇA 8)
        for (int i = 12; i >= 0; i--) {
            if (quantidadeValores[i] == 4) {
                int valorQuadra = i + 2;
                for (int k = 0; k < 4; k++) this.maiores5Cartas.add(valorQuadra);
                for (int k = 12; k >= 0; k--) {
                    if (k != i && quantidadeValores[k] > 0) {
                        this.maiores5Cartas.add(k + 2);
                        break;
                    }
                }
                return 8;
            }
        }

        int trincas = 0;
        int pares = 0;
        for (int q : quantidadeValores) {
            if (q == 3) trincas++;
            if (q == 2) pares++;
        }

        // 5. FULL HOUSE (FORÇA 7)
        if ((trincas > 0 && pares > 0) || trincas >= 2) {
            int valorTrincaMaior = 0;
            int valorParMaior = 0;

            for (int i = 12; i >= 0; i--) {
                if (quantidadeValores[i] == 3) {
                    if (valorTrincaMaior == 0) {
                        valorTrincaMaior = i + 2;
                    } else if (valorParMaior == 0) {
                        valorParMaior = i + 2;
                    }
                }
            }
            for (int i = 12; i >= 0; i--) {
                if (quantidadeValores[i] == 2 && valorParMaior == 0) {
                    valorParMaior = i + 2;
                }
            }

            for (int k = 0; k < 3; k++) this.maiores5Cartas.add(valorTrincaMaior);
            for (int k = 0; k < 2; k++) this.maiores5Cartas.add(valorParMaior);
            return 7;
        }

        // 6. FLUSH (FORÇA 6)
        if (flush) {
            ArrayList<Integer> cartasDoFlush = new ArrayList<>();
            for (Carta carta : mao) {
                if (carta.getNaipe().equals(naipeFlush)) {
                    cartasDoFlush.add(carta.getValor());
                }
            }
            Collections.sort(cartasDoFlush, Collections.reverseOrder());
            for (int i = 0; i < 5; i++) {
                this.maiores5Cartas.add(cartasDoFlush.get(i));
            }
            return 6;
        }

        // 7. SEQUÊNCIA (FORÇA 5)
        if (sequencia) {
            if (sequenciaBaixaGeral) {
                this.maiores5Cartas.add(5);
                this.maiores5Cartas.add(4);
                this.maiores5Cartas.add(3);
                this.maiores5Cartas.add(2);
                this.maiores5Cartas.add(14);
            } else {
                for (int v = cartaAltaSequencia; v > cartaAltaSequencia - 5; v--) {
                    this.maiores5Cartas.add(v);
                }
            }
            return 5;
        }

        // 8. TRINCA (FORÇA 4)
        if (trincas > 0) {
            int valorTrinca = 0;
            for (int i = 12; i >= 0; i--) {
                if (quantidadeValores[i] == 3) {
                    valorTrinca = i + 2;
                    break;
                }
            }
            for (int k = 0; k < 3; k++) this.maiores5Cartas.add(valorTrinca);
            for (int i = 12; i >= 0; i--) {
                if (quantidadeValores[i] > 0 && (i + 2) != valorTrinca) {
                    this.maiores5Cartas.add(i + 2);
                    if (this.maiores5Cartas.size() == 5) break;
                }
            }
            return 4;
        }

        // 9. DOIS PARES (FORÇA 3)
        if (pares >= 2) {
            ArrayList<Integer> valoresPares = new ArrayList<>();
            for (int i = 12; i >= 0; i--) {
                if (quantidadeValores[i] == 2) {
                    valoresPares.add(i + 2);
                }
            }
            this.maiores5Cartas.add(valoresPares.get(0));
            this.maiores5Cartas.add(valoresPares.get(0));
            this.maiores5Cartas.add(valoresPares.get(1));
            this.maiores5Cartas.add(valoresPares.get(1));
            for (int i = 12; i >= 0; i--) {
                int valor = i + 2;
                if (quantidadeValores[i] > 0 && valor != valoresPares.get(0) && valor != valoresPares.get(1)) {
                    this.maiores5Cartas.add(valor);
                    break;
                }
            }
            return 3;
        }

        // 10. PAR (FORÇA 2)
        if (pares == 1) {
            int valorPar = 0;
            for (int i = 12; i >= 0; i--) {
                if (quantidadeValores[i] == 2) {
                    valorPar = i + 2;
                    break;
                }
            }
            this.maiores5Cartas.add(valorPar);
            this.maiores5Cartas.add(valorPar);
            for (int i = 12; i >= 0; i--) {
                int valor = i + 2;
                if (quantidadeValores[i] > 0 && valor != valorPar) {
                    this.maiores5Cartas.add(valor);
                    if (this.maiores5Cartas.size() == 5) break;
                }
            }
            return 2;
        }

        // 11. CARTA ALTA (FORÇA 1)
        for (int i = 12; i >= 0; i--) {
            if (quantidadeValores[i] > 0) {
                this.maiores5Cartas.add(i + 2);
                if (this.maiores5Cartas.size() == 5) break;
            }
        }
        return 1;
}

    private int[] calcularQuantidadesValores(ArrayList<Carta> mao) {
        int[] quantidadeValores = new int[13];
        for (Carta carta : mao) {
            quantidadeValores[carta.getValor() - 2] += 1;
        }
        return quantidadeValores;
    }

    private int[] calcularQuantidadesNipes(ArrayList<Carta> mao) {
        int[] quantidadeNipes = new int[4];
        for (Carta carta : mao) {
            if (carta.getNaipe().equals("C")) quantidadeNipes[0]++;
            if (carta.getNaipe().equals("E")) quantidadeNipes[1]++;
            if (carta.getNaipe().equals("O")) quantidadeNipes[2]++;
            if (carta.getNaipe().equals("P")) quantidadeNipes[3]++;
        }
        return quantidadeNipes;
    }
}