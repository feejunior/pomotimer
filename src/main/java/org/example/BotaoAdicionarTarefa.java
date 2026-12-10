package org.example;

import javax.swing.JButton;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;

public class BotaoAdicionarTarefa extends JButton {

    private static final Color FUNDO = new Color(255, 255, 255, 8);
    private static final Color FUNDO_HOVER = new Color(255, 255, 255, 18);
    private static final Color BORDA = new Color(255, 255, 255, 70);
    private static final Color TEXTO = new Color(255, 255, 255, 200);
    private static final int ALTURA = 62;

    public BotaoAdicionarTarefa() {
        super("+  Adicionar tarefa");
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setFont(Tema.fonte(Font.BOLD, 16));
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setPreferredSize(new Dimension(480, ALTURA));
        setMaximumSize(new Dimension(Integer.MAX_VALUE, ALTURA));
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = Tema.suavizar((Graphics2D) g.create());
        g2.setColor(getModel().isRollover() ? FUNDO_HOVER : FUNDO);
        g2.fillRoundRect(1, 1, getWidth() - 2, getHeight() - 2, 8, 8);
        g2.setColor(BORDA);
        g2.setStroke(new BasicStroke(2f, BasicStroke.CAP_BUTT, BasicStroke.JOIN_ROUND, 10f, new float[]{6f, 5f}, 0f));
        g2.drawRoundRect(1, 1, getWidth() - 3, getHeight() - 3, 8, 8);

        g2.setFont(getFont());
        g2.setColor(TEXTO);
        FontMetrics metricas = g2.getFontMetrics();
        int x = (getWidth() - metricas.stringWidth(getText())) / 2;
        int y = (getHeight() - metricas.getHeight()) / 2 + metricas.getAscent();
        g2.drawString(getText(), x, y);
        g2.dispose();
    }
}
