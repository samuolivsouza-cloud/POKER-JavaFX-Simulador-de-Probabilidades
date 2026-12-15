# ♠️ ♥️ Simulador de Texas Hold’em em Java ♦️ ♣️

Aplicação desktop em **Java + JavaFX** que simula rodadas de Texas Hold’em, identifica a mão de cada jogador e estima probabilidades pelo **método de Monte Carlo**.

<img width="1097" height="597" alt="image" src="https://github.com/user-attachments/assets/a5d0c0b3-ea52-4886-9c85-10f0769507a7" />

## 📑 Tópicos

- [Sobre o projeto](#-sobre-o-projeto)
- [Funcionalidades](#-funcionalidades)
- [Tecnologias](#-tecnologias)
- [Arquitetura](#-arquitetura)
- [Como as probabilidades são calculadas](#-como-as-probabilidades-são-calculadas)
- [Como executar](#-como-executar)
- [Como usar](#-como-usar)
- [Próximos passos](#-próximos-passos)
- [Autor](#-autor)

## 🎯 Sobre o projeto

O projeto distribui cartas para 2 a 6 jogadores e avança pelas fases **Pré-Flop, Flop, Turn e River**. A cada fase, a interface mostra as cartas, a força atual das mãos e as chances de vitória, empate e derrota.

É um simulador para estudo: não há apostas, fichas ou blinds.

## ✨ Funcionalidades

- Mesa gráfica com 5 cartas comunitárias e até 6 jogadores
- Classificação automática das mãos, de Carta Alta a Royal Flush
- Indicação de vitória, empate ou derrota com base nas mãos atuais
- **Perspectiva do jogador:** considera apenas as cartas dele e as da mesa; as dos oponentes são sorteadas
- **Visão do espectador:** considera as cartas de todos os jogadores
- Probabilidade de o jogador terminar a rodada com cada tipo de mão

## 🛠 Tecnologias

- Java 17 ou superior
- JavaFX (módulo `javafx.controls`)

## 🧩 Arquitetura

| Classe | Responsabilidade |
|---|---|
| `TelaPoker` | Interface gráfica e eventos |
| `ControleJogo` | Fluxo das fases da rodada |
| `Baralho` | Criação do baralho e sorteio de cartas |
| `Carta` | Valor e naipe |
| `Jogador` | Nome, cartas e força da mão |
| `Mesa` | Cartas comunitárias |
| `ForcaMao` | Classificação das mãos |
| `Vencedor` | Comparação e desempate |
| `Probabilidade` | Simulações estatísticas |


## 🎲 Como as probabilidades são calculadas

1. As cartas já conhecidas são retiradas do baralho.
2. As cartas que faltam na mesa (e as dos oponentes, na perspectiva do jogador) são sorteadas.
3. As mãos são avaliadas e comparadas.
4. O processo se repete **2.000 vezes** por cálculo.
5. Os resultados são convertidos em percentuais.

Os valores são **estimativas** e podem variar alguns pontos percentuais entre execuções.

## 🚀 Como executar

### Pré-requisitos

- [JDK 17+](https://adoptium.net/)
- [JavaFX SDK](https://openjfx.io/)

### Estrutura de pastas

As classes usam o pacote `com.poker`:

```
src/
└── com/
    └── poker/
        ├── Baralho.java
        ├── Carta.java
        └── ...
```

### Compilar e rodar

-Compile Tela.Poker.java

## 🕹 Como usar

1. Digite o número de jogadores (2 a 6).
2. Clique em **Distribuir / Próxima Fase** para iniciar.
3. Clique novamente para revelar Flop, Turn e River.
4. Escolha um jogador no seletor para ver a perspectiva dele.
5. Clique em **RESETAR** para distribuir uma nova rodada.

## 🗺 Próximos passos

- [ ] Adicionar opcao de escolher as cartas
- [ ] Adicionar testes automatizados (JUnit)
- [ ] Executar simulações em segundo plano

## 👤 Autor

**Samuel Oliveira Souza** 
-**Linkedin** : https://www.linkedin.com/in/samuel-oliveira-souza-b87969228/
-**Github** : https://github.com/samuolivsouza-cloud
