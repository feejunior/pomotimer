package org.example;

import javax.swing.Timer;
import java.util.function.Consumer;

public class TransicaoDePaleta {

    private static final int DURACAO_MS = 500;

    private final Consumer<Paleta> aplicar;
    private final Timer quadros;
    private Paleta origem;
    private Paleta destino;
    private Paleta atual;
    private long inicioMs;

    public TransicaoDePaleta(Paleta inicial, Consumer<Paleta> aplicar) {
        this.aplicar = aplicar;
        this.atual = inicial;
        this.quadros = new Timer(15, e -> avancar());
        aplicar.accept(inicial);
    }

    public void irPara(Paleta paleta) {
        origem = atual;
        destino = paleta;
        inicioMs = System.currentTimeMillis();
        quadros.restart();
    }

    private void avancar() {
        double t = Math.min(1, (System.currentTimeMillis() - inicioMs) / (double) DURACAO_MS);
        atual = origem.misturarCom(destino, t * t * (3 - 2 * t));
        aplicar.accept(atual);
        if (t >= 1) {
            quadros.stop();
        }
    }
}
