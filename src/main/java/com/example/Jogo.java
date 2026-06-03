package com.example;

public class Jogo {
    Monte monte = new Monte();
    Jogador jogador = new Jogador();
    Computador computador = new Computador();

    public Jogo() {
        monte.embaralhar();
    }

    public Carta distribuiCartaParaJogador(Jogador jogador) {
        if (jogador.parou()) return null;

        Carta carta = monte.virar();
        jogador.receberCarta(carta);

        if (jogador != this.computador && !this.computador.parou()) {
            Carta cartaComputador = monte.virar();
            this.computador.receberCarta(cartaComputador);
        }

        return carta;
    }

    public boolean acabou() {
        return jogador.parou() && computador.parou();
    }

    public String resultado() {
        int pontosJogador = jogador.getPontos();
        int pontosComputador = computador.getPontos();

        boolean jogadorEstourou = pontosJogador > 21;
        boolean computadorEstourou = pontosComputador > 21;

        if (jogadorEstourou && computadorEstourou) return "Empate";
        if (jogadorEstourou) return "Você perdeu";
        if (computadorEstourou) return "Você ganhou";

        if (pontosJogador > pontosComputador) return "Você ganhou";
        if (pontosComputador > pontosJogador) return "Você perdeu";
        return "Empate";
    }

    public Computador getComputador() {
        return computador;
    }

    public Jogador getJogador() {
        return jogador;
    }
}