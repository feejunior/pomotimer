package org.example;

import javax.swing.JComponent;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;

public class Cabecalho extends JComponent {

    private static final int ALTURA = 52;
    private static final int TAMANHO_ICONE = 22;
    private static final Color LINHA = new Color(255, 255, 255, 28);
    private static final Font FONTE = Tema.fonte(Font.BOLD, 21);

    private double progresso;
    private transient Paleta paleta = Modo.POMODORO.paleta();

    public Cabecalho() {
        setPreferredSize(new Dimension(480, ALTURA));
        setMaximumSize(new Dimension(Integer.MAX_VALUE, ALTURA));
    }

    public void setPaleta(Paleta novaPaleta) {
        paleta = novaPaleta;
        repaint();
    }

    public void setProgresso(double novoProgresso) {
        if (Math.abs(novoProgresso - progresso) > 0.0005) {
            progresso = novoProgresso;
            repaint();
        }
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = Tema.suavizar((Graphics2D) g.create());
        int centroY = (ALTURA - 4) / 2;

        int yIcone = centroY - TAMANHO_ICONE / 2;
        g2.setColor(paleta.digito());
        g2.fillOval(0, yIcone, TAMANHO_ICONE, TAMANHO_ICONE);
        g2.setColor(paleta.fundoBase());
        g2.setStroke(new BasicStroke(2.6f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.drawPolyline(new int[]{6, 10, 16}, new int[]{yIcone + 11, yIcone + 15, yIcone + 7}, 3);

        g2.setFont(FONTE);
        g2.setColor(Color.WHITE);
        FontMetrics metricas = g2.getFontMetrics();
        g2.drawString("Pomotimer", TAMANHO_ICONE + 8, centroY - metricas.getHeight() / 2 + metricas.getAscent());

        int yLinha = ALTURA - 4;
        g2.setColor(LINHA);
        g2.fillRect(0, yLinha, getWidth(), 1);
        g2.setColor(paleta.digito());
        g2.fillRoundRect(0, yLinha - 1, (int) Math.round(getWidth() * progresso), 3, 3, 3);
        g2.dispose();
    }
}
