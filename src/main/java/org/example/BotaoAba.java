package org.example;

import javax.swing.JButton;
import javax.swing.border.EmptyBorder;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;

public class BotaoAba extends JButton {

    private static final Color FUNDO_SELECIONADO = new Color(255, 255, 255, 30);
    private static final Color FUNDO_HOVER = new Color(255, 255, 255, 14);
    private static final Color TEXTO_NORMAL = new Color(255, 255, 255, 215);
    private static final Font FONTE_NORMAL = Tema.fonte(Font.PLAIN, 16);
    private static final Font FONTE_SELECIONADA = Tema.fonte(Font.BOLD, 16);

    private boolean selecionada;

    public BotaoAba(String texto) {
        super(texto);
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setBorder(new EmptyBorder(7, 14, 7, 14));
        setFont(FONTE_SELECIONADA);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
    }

    public void setSelecionada(boolean selecionada) {
        this.selecionada = selecionada;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = Tema.suavizar((Graphics2D) g.create());
        if (selecionada || getModel().isRollover()) {
            g2.setColor(selecionada ? FUNDO_SELECIONADO : FUNDO_HOVER);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
        }
        g2.setFont(selecionada ? FONTE_SELECIONADA : FONTE_NORMAL);
        g2.setColor(selecionada ? Color.WHITE : TEXTO_NORMAL);
        FontMetrics metricas = g2.getFontMetrics();
        int x = (getWidth() - metricas.stringWidth(getText())) / 2;
        int y = (getHeight() - metricas.getHeight()) / 2 + metricas.getAscent();
        g2.drawString(getText(), x, y);
        g2.dispose();
    }
}
