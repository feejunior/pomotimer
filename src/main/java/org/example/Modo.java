package org.example;

import java.awt.Color;
import java.time.Duration;

public enum Modo {
    POMODORO("Pomodoro", Duration.ofMinutes(25), "Hora de focar!", new Paleta(
            new Color(0x1A1A1E), new Color(0x08080A), Color.WHITE,
            Color.WHITE, new Color(0x111113))),
    PAUSA_CURTA("Pausa Curta", Duration.ofMinutes(5), "Hora de uma pausa!", new Paleta(
            new Color(0x0B2616), new Color(0x020A05), new Color(0x4DFF88),
            new Color(0x4DFF88), new Color(0x04130A))),
    PAUSA_LONGA("Pausa Longa", Duration.ofMinutes(15), "Hora de uma pausa longa!", new Paleta(
            new Color(0x2E1446), new Color(0x10061C), new Color(0xFFB547),
            new Color(0xFFB547), new Color(0x2A1240)));

    private final String nome;
    private final Duration duracao;
    private final String mensagem;
    private final Paleta paleta;

    Modo(String nome, Duration duracao, String mensagem, Paleta paleta) {
        this.nome = nome;
        this.duracao = duracao;
        this.mensagem = mensagem;
        this.paleta = paleta;
    }

    public String nome() {
        return nome;
    }

    public Duration duracao() {
        return duracao;
    }

    public String mensagem() {
        return mensagem;
    }

    public Paleta paleta() {
        return paleta;
    }
}
