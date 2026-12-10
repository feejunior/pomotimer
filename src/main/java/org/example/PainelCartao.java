package org.example;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Graphics2D;

public class PainelCartao extends JPanel {

    private static final Color FUNDO = new Color(255, 255, 255, 14);

    public PainelCartao() {
        setOpaque(false);
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = Tema.suavizar((Graphics2D) g.create());
        g2.setColor(FUNDO);
        g2.fillRoundRect(0, 0, getWidth(), getHeight(), 14, 14);
        g2.dispose();
    }
}
