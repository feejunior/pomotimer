package org.example;

import javax.swing.JComponent;
import java.awt.AlphaComposite;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Composite;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Shape;
import java.awt.geom.Ellipse2D;
import java.awt.geom.Path2D;

public class DisplayDigital extends JComponent {

    private static final double ALTURA = 150;
    private static final double LARGURA_DIGITO = 76;
    private static final double LARGURA_DOIS_PONTOS = 26;
    private static final double ESPESSURA = 11;
    private static final double FOLGA = 2.2;
    private static final double ESPACO = 16;
    private static final double INCLINACAO = 0.07;

    private static final int[] SEGMENTOS_POR_DIGITO = {
            0x3F, 0x06, 0x5B, 0x4F, 0x66, 0x6D, 0x7D, 0x07, 0x7F, 0x6F
    };

    private static final Shape[] SEGMENTOS = criarSegmentos();
    private static final BasicStroke BRILHO_LARGO = new BasicStroke(9f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND);
    private static final BasicStroke BRILHO_CURTO = new BasicStroke(4f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND);

    private Color corLigado = Color.WHITE;
    private Color corDesligado = apagada(Color.WHITE);
    private String texto = "00:00";
    private boolean doisPontosAcesos = true;

    public DisplayDigital() {
        setOpaque(false);
        setPreferredSize(new Dimension(420, 150));
    }

    public void setTexto(String novoTexto) {
        if (!texto.equals(novoTexto)) {
            texto = novoTexto;
            repaint();
        }
    }

    public void setCor(Color cor) {
        corLigado = cor;
        corDesligado = apagada(cor);
        repaint();
    }

    private static Color apagada(Color cor) {
        return new Color(cor.getRed(), cor.getGreen(), cor.getBlue(), 18);
    }

    public void setDoisPontosAcesos(boolean acesos) {
        if (doisPontosAcesos != acesos) {
            doisPontosAcesos = acesos;
            repaint();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = Tema.suavizar((Graphics2D) g.create());

        double larguraNatural = larguraNatural();
        double escala = Math.min(getWidth() / larguraNatural, getHeight() / ALTURA);
        g2.translate((getWidth() - larguraNatural * escala) / 2, (getHeight() - ALTURA * escala) / 2);
        g2.scale(escala, escala);
        g2.translate(0, ALTURA);
        g2.shear(-INCLINACAO, 0);
        g2.translate(0, -ALTURA);

        for (char caractere : texto.toCharArray()) {
            if (caractere == ':') {
                desenharDoisPontos(g2);
                g2.translate(LARGURA_DOIS_PONTOS + ESPACO, 0);
            } else {
                desenharDigito(g2, Character.digit(caractere, 10));
                g2.translate(LARGURA_DIGITO + ESPACO, 0);
            }
        }
        g2.dispose();
    }

    private double larguraNatural() {
        double largura = INCLINACAO * ALTURA - ESPACO;
        for (char caractere : texto.toCharArray()) {
            largura += (caractere == ':' ? LARGURA_DOIS_PONTOS : LARGURA_DIGITO) + ESPACO;
        }
        return largura;
    }

    private void desenharDigito(Graphics2D g2, int digito) {
        int ligados = digito >= 0 ? SEGMENTOS_POR_DIGITO[digito] : 0;
        for (int i = 0; i < SEGMENTOS.length; i++) {
            if ((ligados & (1 << i)) != 0) {
                desenharAceso(g2, SEGMENTOS[i]);
            } else {
                g2.setColor(corDesligado);
                g2.fill(SEGMENTOS[i]);
            }
        }
    }

    private void desenharDoisPontos(Graphics2D g2) {
        double diametro = ESPESSURA + 1;
        double x = (LARGURA_DOIS_PONTOS - diametro) / 2;
        Shape superior = new Ellipse2D.Double(x, ALTURA * 0.32 - diametro / 2, diametro, diametro);
        Shape inferior = new Ellipse2D.Double(x, ALTURA * 0.68 - diametro / 2, diametro, diametro);
        if (doisPontosAcesos) {
            desenharAceso(g2, superior);
            desenharAceso(g2, inferior);
        } else {
            g2.setColor(corDesligado);
            g2.fill(superior);
            g2.fill(inferior);
        }
    }

    private void desenharAceso(Graphics2D g2, Shape forma) {
        Composite original = g2.getComposite();
        g2.setColor(corLigado);
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.06f));
        g2.setStroke(BRILHO_LARGO);
        g2.draw(forma);
        g2.setComposite(AlphaComposite.getInstance(AlphaComposite.SRC_OVER, 0.12f));
        g2.setStroke(BRILHO_CURTO);
        g2.draw(forma);
        g2.setComposite(original);
        g2.fill(forma);
    }

    private static Shape[] criarSegmentos() {
        double meia = ESPESSURA / 2;
        double meio = ALTURA / 2;
        double esquerda = meia;
        double direita = LARGURA_DIGITO - meia;
        double topo = meia;
        double base = ALTURA - meia;
        return new Shape[]{
                horizontal(esquerda + FOLGA, direita - FOLGA, topo),
                vertical(direita, topo + FOLGA, meio - FOLGA),
                vertical(direita, meio + FOLGA, base - FOLGA),
                horizontal(esquerda + FOLGA, direita - FOLGA, base),
                vertical(esquerda, meio + FOLGA, base - FOLGA),
                vertical(esquerda, topo + FOLGA, meio - FOLGA),
                horizontal(esquerda + FOLGA, direita - FOLGA, meio)
        };
    }

    private static Shape horizontal(double inicio, double fim, double centroY) {
        double meia = ESPESSURA / 2;
        Path2D.Double forma = new Path2D.Double();
        forma.moveTo(inicio, centroY);
        forma.lineTo(inicio + meia, centroY - meia);
        forma.lineTo(fim - meia, centroY - meia);
        forma.lineTo(fim, centroY);
        forma.lineTo(fim - meia, centroY + meia);
        forma.lineTo(inicio + meia, centroY + meia);
        forma.closePath();
        return forma;
    }

    private static Shape vertical(double centroX, double inicio, double fim) {
        double meia = ESPESSURA / 2;
        Path2D.Double forma = new Path2D.Double();
        forma.moveTo(centroX, inicio);
        forma.lineTo(centroX + meia, inicio + meia);
        forma.lineTo(centroX + meia, fim - meia);
        forma.lineTo(centroX, fim);
        forma.lineTo(centroX - meia, fim - meia);
        forma.lineTo(centroX - meia, inicio + meia);
        forma.closePath();
        return forma;
    }
}
