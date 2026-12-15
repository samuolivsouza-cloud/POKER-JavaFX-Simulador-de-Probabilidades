package com.poker;

import java.util.ArrayList;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.Separator;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextAlignment;
import javafx.stage.Stage;

public class TelaPoker extends Application {

    // Arrays para guardar as referências dos "slots" das cartas e atualizar depois na lógica
    private Label[] cartasMesa = new Label[5];
    private Label[][] cartasJogadores = new Label[6][2];
    private Label[] nomesJogadores = new Label[6];
    private Label tituloMesa;
    private Label[] resultadosJogadores = new Label[6];

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage janela) {
        // Container principal (fundo estilo mesa de poker)
        ControleJogo Poker = new ControleJogo();
        VBox raiz = new VBox(20);
        raiz.setPadding(new Insets(20));
        raiz.setAlignment(Pos.TOP_CENTER);
        raiz.setStyle("-fx-background-color: #1b4d3e;");

        // =====================================================================
        // 1. TOPO: 5 CARTAS COMUNITÁRIAS DA MESA
        // =====================================================================
        tituloMesa = new Label("MESA (CARTAS COMUNITÁRIAS)\n\n");
        tituloMesa.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 13px;");
        tituloMesa.setTextAlignment(TextAlignment.CENTER);

        HBox boxMesa = new HBox(12);
        boxMesa.setAlignment(Pos.CENTER);

        for (int i = 0; i < 5; i++) {
            cartasMesa[i] = criarSlotCarta();
            boxMesa.getChildren().add(cartasMesa[i]);
        }

        VBox secaoMesa = new VBox(6, tituloMesa, boxMesa);
        secaoMesa.setAlignment(Pos.CENTER);

        // =====================================================================
        // 2. MEIO: JOGADORES 1 A 6 (2 CARTAS VAZIAS POR JOGADOR)
        // =====================================================================
        HBox boxJogadores = new HBox(18);
        boxJogadores.setAlignment(Pos.CENTER);

        for (int j = 0; j < 6; j++) {
            nomesJogadores[j] = new Label("Jog " + (j + 1));
            nomesJogadores[j].setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 13px;");
            nomesJogadores[j].setTextAlignment(javafx.scene.text.TextAlignment.CENTER);

            cartasJogadores[j][0] = criarSlotCarta();
            cartasJogadores[j][1] = criarSlotCarta();

            HBox parCartas = new HBox(5, cartasJogadores[j][0], cartasJogadores[j][1]);
            parCartas.setAlignment(Pos.CENTER);

            resultadosJogadores[j] = new Label("");
            resultadosJogadores[j].setStyle("-fx-font-weight: bold; -fx-font-size: 13px;");
            resultadosJogadores[j].setAlignment(Pos.CENTER);

            VBox colunaJogador = new VBox(6, nomesJogadores[j], parCartas, resultadosJogadores[j]);
            colunaJogador.setAlignment(Pos.CENTER);

            boxJogadores.getChildren().add(colunaJogador);
        }

        // =====================================================================
        // 3. PARTE SUPERIOR: CONTROLES (ESQUERDA) + MESA E JOGADORES (DIREITA)
        // =====================================================================
        VBox painelControles = new VBox(12);
        painelControles.setPrefWidth(210);
        painelControles.setMinWidth(210);
        painelControles.setAlignment(Pos.CENTER);

        Button botaoResetar = new Button("RESETAR");
        botaoResetar.setMaxWidth(Double.MAX_VALUE);
        botaoResetar.setPrefHeight(40);
        botaoResetar.setStyle("-fx-font-weight: bold; -fx-font-size: 13px;");

        Label labelQtd = new Label("Número de Jogadores (2-6):");
        labelQtd.setStyle("-fx-text-fill: white; -fx-font-size: 12px;");

        TextField campoNumJogadores = new TextField();
        campoNumJogadores.setPromptText("Ex: 3");
        campoNumJogadores.setPrefHeight(35);

        Button botaoAvancar = new Button("Distribuir / Próxima Fase");
        botaoAvancar.setMaxWidth(Double.MAX_VALUE);
        botaoAvancar.setPrefHeight(38);
        botaoAvancar.setStyle("-fx-font-weight: bold;");

        painelControles.getChildren().addAll(
            botaoResetar,
            labelQtd,
            campoNumJogadores,
            botaoAvancar
        );

        // Agrupa a Mesa e os Jogadores juntos para que a Mesa fique centralizada em relação aos Jogadores
        VBox areaMesaEJogadores = new VBox(20, secaoMesa, boxJogadores);
        areaMesaEJogadores.setAlignment(Pos.CENTER);
        HBox.setHgrow(areaMesaEJogadores, Priority.ALWAYS);

        HBox secaoSuperior = new HBox(20, painelControles, areaMesaEJogadores);
        secaoSuperior.setAlignment(Pos.CENTER);

        // =====================================================================
        // 4. PARTE INFERIOR: PAINEL DE PROBABILIDADES (LARGURA TOTAL)
        // =====================================================================
        HBox painelProbabilidades = new HBox(15);
        painelProbabilidades.setPadding(new Insets(15));
        painelProbabilidades.setStyle(
            "-fx-background-color: #13382d; " +
            "-fx-border-color: #8fb9aa; " +
            "-fx-border-width: 1.5; " +
            "-fx-border-radius: 6; " +
            "-fx-background-radius: 6;"
        );
        VBox.setVgrow(painelProbabilidades, Priority.ALWAYS);

        // Coluna Esquerda do Painel: Probabilidade de Vitória / Empate / Derrota
        VBox colunaVitoria = new VBox(10);
        colunaVitoria.setPrefWidth(230);

        Label tituloProb = new Label("Probabilidade Vitória\n(Perpectiva Jogador)");
        tituloProb.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px;");

        TextArea areaVitoria = new TextArea();
        areaVitoria.setEditable(false);
        areaVitoria.setPromptText("Vitória: --%\nEmpate: --%\nDerrota: --%");
        areaVitoria.setStyle("-fx-font-family: 'Consolas', 'Monospaced'; -fx-font-size: 12px;");
        VBox.setVgrow(areaVitoria, Priority.ALWAYS);

        colunaVitoria.getChildren().addAll(tituloProb, areaVitoria);

        Separator divisorVertical = new Separator(javafx.geometry.Orientation.VERTICAL);

        // Coluna Central do Painel: Seletor de Jogador + Lista de Mãos
        VBox colunaMaos = new VBox(8);
        colunaMaos.setPrefWidth(260);

        Label labelJogador = new Label("Jogador:");
        labelJogador.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 14px;");

        ComboBox<String> seletorJogadorProb = new ComboBox<>();
        seletorJogadorProb.getItems().addAll("1", "2", "3", "4", "5", "6");
        seletorJogadorProb.setValue("1");

        HBox cabecalhoJogador = new HBox(10, labelJogador, seletorJogadorProb);
        cabecalhoJogador.setAlignment(Pos.CENTER_LEFT);

        Label tituloMaos = new Label("MÃOS");
        tituloMaos.setStyle("-fx-text-fill: #d4af37; -fx-font-weight: bold; -fx-font-size: 13px;");

        TextArea areaMaos = new TextArea();
        areaMaos.setEditable(false);
        areaMaos.setPromptText("Royal Flush     : --%\nStraight Flush  : --%\n...");
        areaMaos.setStyle("-fx-font-family: 'Consolas', 'Monospaced'; -fx-font-size: 12px;");
        VBox.setVgrow(areaMaos, Priority.ALWAYS);

        colunaMaos.getChildren().addAll(cabecalhoJogador, tituloMaos, areaMaos);

        Separator divisorVertical2 = new Separator(javafx.geometry.Orientation.VERTICAL);

        // Coluna Direita do Painel: Probabilidade Visão do Espectador
        VBox colunaEspectador = new VBox(10);
        HBox.setHgrow(colunaEspectador, Priority.ALWAYS);

        Label tituloEspectador = new Label("Probabilidade Vitória\n(Visão do Espectador)");
        tituloEspectador.setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 15px;");

        TextArea areaEspectador = new TextArea();
        areaEspectador.setEditable(false);
        areaEspectador.setPromptText("Jogador 1 : Vitoria = --% // Derrota = --% // Empate = --%");
        areaEspectador.setStyle("-fx-font-family: 'Consolas', 'Monospaced'; -fx-font-size: 12px;");
        VBox.setVgrow(areaEspectador, Priority.ALWAYS);

        colunaEspectador.getChildren().addAll(tituloEspectador, areaEspectador);

        painelProbabilidades.getChildren().addAll(
            colunaVitoria,
            divisorVertical,
            colunaMaos,
            divisorVertical2,
            colunaEspectador
        );

        // Adiciona a seção superior (Controles + Mesa/Jogadores) e o painel inferior na raiz
        raiz.getChildren().addAll(secaoSuperior, painelProbabilidades);

        botaoResetar.setOnAction(evento ->{
            int numeroJogadores = 0;
            try {
                numeroJogadores = Integer.parseInt(campoNumJogadores.getText());
                if(numeroJogadores <2 || numeroJogadores >6){
                    throw new Exception("Digite um valor valido 2-6");
                }
                Poker.resetar(numeroJogadores);
                atualizarOpcoesSeletor(seletorJogadorProb, numeroJogadores);
                Mesa dealer = Poker.getDealer();
                
                ArrayList<Jogador> jogadores = Poker.getjJogadores();
                for (Label[] labels : cartasJogadores) {
                    for (Label label : labels) {
                        atualizarVisualCarta(label, null);
                    }
                }
                for (Label label : cartasMesa) {
                    atualizarVisualCarta(label, null);
                }
                for (int i=0;i<5;i++){
                    if(i<dealer.getMesa().size()){
                        atualizarVisualCarta(cartasMesa[i], dealer.getMesa().get(i));
                    }else{
                        atualizarVisualCarta(cartasMesa[i], null);
                    }
                }
                for(int i=0;i<6;i++){
                    for(int j=0;j<2;j++){
                        if(i<numeroJogadores){
                            atualizarVisualCarta(cartasJogadores[i][j], jogadores.get(i).getMao().get(j));
                        }
                        else{
                            atualizarVisualCarta(cartasJogadores[i][j], null);
                            }
                    }
                }
                seletorJogadorProb.fireEvent(new javafx.event.ActionEvent());
                atualizarTextoForcaMaos(jogadores, dealer, numeroJogadores);
                atualizarResultadoJogadores(jogadores,dealer,numeroJogadores);
                areaEspectador.setText(Probabilidade.probabilidadeVitoriaEspectador(jogadores, dealer, numeroJogadores));
            } catch (Exception e) {
                System.out.println("ERRO : "+e.getMessage());
            }
        });
        botaoAvancar.setOnAction(evento ->{
           int faseJogo = Poker.getFaseJogo();
           int numeroJogadores =Poker.getNumeroJogadores();
           ArrayList<Jogador> jogadores = Poker.getjJogadores();
           Mesa dealer;
           try {
                if(faseJogo == 0){
                    numeroJogadores = Integer.parseInt(campoNumJogadores.getText());
                }
                if(numeroJogadores <2 || numeroJogadores >6){
                    throw new Exception("Digite um valor valido (2-6)");
                }
                else if(faseJogo==0){
                    Poker.iniciarJogo(numeroJogadores);
                    jogadores = Poker.getjJogadores();
                    atualizarOpcoesSeletor(seletorJogadorProb, numeroJogadores);
                }
                else if(faseJogo==1){
                    Poker.flop();
                }
                else if(faseJogo==2){
                    Poker.turn();
                }
                else if(faseJogo==3){
                    Poker.river();
                }else if(faseJogo==4){
                    return;
                }
                dealer = Poker.getDealer();
                for (int i=0;i<5;i++){
                    if(i<dealer.getMesa().size()){
                        atualizarVisualCarta(cartasMesa[i], dealer.getMesa().get(i));
                    }else{
                        atualizarVisualCarta(cartasMesa[i], null);
                    }
                }
                for(int i=0;i<6;i++){
                    for(int j=0;j<2;j++){
                        if(i<numeroJogadores){
                            atualizarVisualCarta(cartasJogadores[i][j], jogadores.get(i).getMao().get(j));
                        }
                        else{
                            atualizarVisualCarta(cartasJogadores[i][j], null);
                        }
                    }
                }
                seletorJogadorProb.fireEvent(new javafx.event.ActionEvent());
                atualizarTextoForcaMaos(jogadores, dealer, numeroJogadores);
                atualizarResultadoJogadores(jogadores,dealer,numeroJogadores);
                areaEspectador.setText(Probabilidade.probabilidadeVitoriaEspectador(jogadores, dealer, numeroJogadores));

           } catch (Exception e) {
                System.out.println("Erro : "+ e.getMessage());
           }
           
        });

        seletorJogadorProb.setOnAction(evento->{
            ArrayList<Jogador> jogadores = Poker.getjJogadores();
            String valor = seletorJogadorProb.getValue();

            if(valor==null || jogadores.isEmpty()){
                return;
            }

            char ultimoChar = valor.charAt(valor.length()-1);

            
            
            int numeroJogador=Character.getNumericValue(ultimoChar);
            if(numeroJogador > jogadores.size()){
                areaVitoria.setText("");
                areaMaos.setText("");
            }else{
                String probabilidades = Probabilidade.probabilidadeVitoriaJogador(jogadores.get(numeroJogador-1),Poker.getDealer(),jogadores.size());
                String []textosProbabilidades = probabilidades.split("\\*");
                areaVitoria.setText(textosProbabilidades[0]);
                areaMaos.setText(textosProbabilidades[1]);
            }
            

            
        });
        

        Scene cena = new Scene(raiz, 1100, 600);
        janela.setTitle("Texas Hold'em Poker - Simulador");
        janela.setScene(cena);
        janela.show();


    }

    /**
- Cria um retângulo vazio estilizado representando uma carta virada/vazia.
     */
    private Label criarSlotCarta() {
        Label carta = new Label("");
        carta.setPrefSize(52, 74);
        carta.setAlignment(Pos.CENTER);
        carta.setStyle(
            "-fx-background-color: #26614f; " +
            "-fx-border-color: #a3c9bd; " +
            "-fx-border-width: 1.5; " +
            "-fx-border-radius: 5; " +
            "-fx-background-radius: 5; " +
            "-fx-font-weight: bold; " +
            "-fx-font-size: 15px;"
        );
        return carta;
    }
    private void atualizarVisualCarta(Label slot, Carta carta) {
    if (carta == null) {
        // Volta para o estado vazio (escondido)
        slot.setText("");
        slot.setStyle(
            "-fx-background-color: #26614f; " +
            "-fx-border-color: #a3c9bd; " +
            "-fx-border-width: 1.5; " +
            "-fx-border-radius: 5; " +
            "-fx-background-radius: 5;"
        );
        return;
    }

    // Converte valor numérico (11..14) para letra usando if/else tradicional
    String valorTexto;
    int valor = carta.getValor();

    if (valor == 14) {
        valorTexto = "A";
    } else if (valor == 13) {
        valorTexto = "K";
    } else if (valor == 12) {
        valorTexto = "Q";
    } else if (valor == 11) {
        valorTexto = "J";
    } else {
        valorTexto = String.valueOf(valor);
    }

    // Converte naipe ("C", "O", "P", "E") para símbolo e define a cor
    String simboloNaipe;
    String corTexto;
    String naipe = carta.getNaipe();

    if ("C".equals(naipe)) {
        simboloNaipe = "♥"; // Copas
        corTexto = "#d32f2f"; // Vermelho
    } else if ("O".equals(naipe)) {
        simboloNaipe = "♦"; // Ouros
        corTexto = "#d32f2f"; // Vermelho
    } else if ("P".equals(naipe)) {
        simboloNaipe = "♣"; // Paus
        corTexto = "#111111"; // Preto
    } else {
        simboloNaipe = "♠"; // Espadas
        corTexto = "#111111"; // Preto
    }

    slot.setText(valorTexto + "\n" + simboloNaipe);
    slot.setStyle(
        "-fx-background-color: white; " +
        "-fx-text-fill: " + corTexto + "; " +
        "-fx-border-color: #222222; " +
        "-fx-border-width: 1.5; " +
        "-fx-border-radius: 5; " +
        "-fx-background-radius: 5; " +
        "-fx-font-weight: bold; " +
        "-fx-font-size: 16px;"
    );
}
    private void atualizarOpcoesSeletor(ComboBox<String> seletor, int numeroJogadores) {
        seletor.getItems().clear();
        for (int i = 1; i <= numeroJogadores; i++) {
            seletor.getItems().add(""+i);
        }
        seletor.setValue("1"); // Seleciona o Jog 1 por padrão
    }
    private void atualizarTextoForcaMaos(ArrayList<Jogador> jogadores, Mesa dealer, int numeroJogadores) {
        String[] nomesMaos = {
            "",               // 0
            "Carta Alta",     // 1
            "Par",            // 2
            "Dois Pares",     // 3
            "Trinca",         // 4
            "Sequência",      // 5
            "Flush",          // 6
            "Full House",     // 7
            "Quadra",         // 8
            "Straight Flush", // 9
            "Royal Flush"     // 10
        };

        // 1. Atualiza o texto acima da MESA
        if (dealer == null || dealer.getMesa() == null || dealer.getMesa().isEmpty()) {
            tituloMesa.setText("MESA (CARTAS COMUNITÁRIAS)\n\n");
        } else {
            Jogador mesaAvaliada = new Jogador(dealer);
            int forcaMesa = mesaAvaliada.getDadosMao().getForca();
            String textoForcaMesa = (forcaMesa >= 1 && forcaMesa <= 10) ? nomesMaos[forcaMesa] : "";
            tituloMesa.setText("MESA (CARTAS COMUNITÁRIAS)\n" + textoForcaMesa);
            tituloMesa.setTextAlignment(TextAlignment.CENTER);
            tituloMesa.setAlignment(Pos.CENTER);
        }

        // 2. Atualiza os textos acima dos 6 JOGADORES
        for (int i = 0; i < 6; i++) {
            String nomeBase = "Jog " + (i + 1);

            if (jogadores != null && i < numeroJogadores && i < jogadores.size()) {
                int forcaJog = jogadores.get(i).getDadosMao().getForca();
                String textoForcaJog = (forcaJog >= 1 && forcaJog <= 10) ? nomesMaos[forcaJog] : "";

                // 1ª linha: força da mão | 2ª linha: nome do jogador
                nomesJogadores[i].setText(textoForcaJog + "\n" + nomeBase);
            } else {
                // Jogador fora da partida: mostra apenas o nome
                nomesJogadores[i].setText("\n"+nomeBase);
            }
        }
    }
    private void atualizarResultadoJogadores(ArrayList<Jogador> jogadores, Mesa dealer, int numeroJogadores) {
        // Limpa todos os textos antes de avaliar
        for (int i = 0; i < 6; i++) {
            resultadosJogadores[i].setText("");
        }

        if (jogadores == null || jogadores.isEmpty() || dealer == null) {
            return;
        }

        ArrayList<Jogador> vencedor = Vencedor.maoMaisForte(jogadores, dealer);
        Jogador mesaAvaliada = new Jogador(dealer);
        int resultado = Vencedor.compararComDealer(vencedor.get(0), mesaAvaliada);

        // Considera empate se empatou com a mesa (resultado == 0) ou se há mais de 1 vencedor entre si
        boolean houveEmpate = (resultado == 0) || (vencedor.size() > 1);

        for (int i = 0; i < 6; i++) {
            if (i < numeroJogadores && i < jogadores.size()) {
                    Jogador jogadorAtual = jogadores.get(i);

                    if (vencedor.contains(jogadorAtual)) {
                        if (houveEmpate) {
                            resultadosJogadores[i].setText("EMPATE");
                            resultadosJogadores[i].setStyle("-fx-text-fill: white; -fx-font-weight: bold; -fx-font-size: 13px;");
                        } else {
                            resultadosJogadores[i].setText("VITÓRIA");
                            resultadosJogadores[i].setStyle("-fx-text-fill: #d4af37; -fx-font-weight: bold; -fx-font-size: 13px;");
                        }
                    } else {
                        resultadosJogadores[i].setText("DERROTA");
                        resultadosJogadores[i].setStyle("-fx-text-fill: #ff5252; -fx-font-weight: bold; -fx-font-size: 13px;");
                    }
                } else {
                    // Jogadores fora do jogo não exibem nenhum texto
                    resultadosJogadores[i].setText("");
                }
        }
    }
}