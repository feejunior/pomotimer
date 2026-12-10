package org.example;

import java.time.Duration;
import java.util.function.LongSupplier;

public class Cronometro {

    private final LongSupplier relogioMs;
    private long totalMs;
    private long restanteMs;
    private long fimMs;
    private boolean rodando;

    public Cronometro(LongSupplier relogioMs) {
        this.relogioMs = relogioMs;
    }

    public void definir(Duration duracao) {
        rodando = false;
        totalMs = duracao.toMillis();
        restanteMs = totalMs;
    }

    public void iniciar() {
        if (rodando || restanteMs <= 0) {
            return;
        }
        fimMs = relogioMs.getAsLong() + restanteMs;
        rodando = true;
    }

    public void pausar() {
        if (!rodando) {
            return;
        }
        restanteMs = restanteAgora();
        rodando = false;
    }

    public boolean estaRodando() {
        return rodando;
    }

    public boolean terminou() {
        return restanteAgora() <= 0;
    }

    public int segundosRestantes() {
        return (int) ((restanteAgora() + 999) / 1000);
    }

    public double progresso() {
        return totalMs == 0 ? 0 : 1 - (double) restanteAgora() / totalMs;
    }

    private long restanteAgora() {
        return rodando ? Math.max(0, fimMs - relogioMs.getAsLong()) : restanteMs;
    }
}
