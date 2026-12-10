package org.example;

import java.awt.Color;

public record Paleta(Color fundoTopo, Color fundoBase, Color digito, Color botao, Color textoBotao) {

    public Paleta misturarCom(Paleta destino, double fracao) {
        return new Paleta(
                misturar(fundoTopo, destino.fundoTopo, fracao),
                misturar(fundoBase, destino.fundoBase, fracao),
                misturar(digito, destino.digito, fracao),
                misturar(botao, destino.botao, fracao),
                misturar(textoBotao, destino.textoBotao, fracao));
    }

    private static Color misturar(Color de, Color para, double fracao) {
        return new Color(
                (int) Math.round(de.getRed() + (para.getRed() - de.getRed()) * fracao),
                (int) Math.round(de.getGreen() + (para.getGreen() - de.getGreen()) * fracao),
                (int) Math.round(de.getBlue() + (para.getBlue() - de.getBlue()) * fracao));
    }
}
