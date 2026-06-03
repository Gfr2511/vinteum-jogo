package com.example;

public class Carta {
    private int numero;
    private Naipe naipe;

    public Carta(int numero, Naipe naipe) {
        this.numero = numero;
        this.naipe = naipe;
    }

    public String imagePath() {
        String nome;
        switch (numero) {
            case 1:  nome = "Ace"; break;
            case 11: nome = "Jack"; break;
            case 12: nome = "Queen"; break;
            case 13: nome = "King"; break;
            default: nome = String.valueOf(numero);
        }
        return "classic-cards/" + nome + this.naipe + ".png";
    }

    public int getValor() {
        if (numero == 1) return 11;
        if (numero >= 11) return 10;
        return numero;
    }

    public int getNumero() {
        return numero;
    }

    public Naipe getNaipe() {
        return naipe;
    }
}