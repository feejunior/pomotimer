package org.example;

import javax.swing.JButton;
import javax.swing.JComponent;
import javax.swing.plaf.basic.BasicScrollBarUI;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Rectangle;

public class BarraDeRolagemDiscreta extends BasicScrollBarUI {

    private static final int LARGURA = 10;
    private static final Color COR_ALCA = new Color(255, 255, 255, 70);
    private static final Color COR_ALCA_ATIVA = new Color(255, 255, 255, 120);

    @Override
    protected void configureScrollBarColors() {
        trackColor = new Color(0, 0, 0, 0);
    }

    @Override
    public Dimension getPreferredSize(JComponent componente) {
        return new Dimension(LARGURA, super.getPreferredSize(componente).height);
    }

    @Override
    protected JButton createDecreaseButton(int orientacao) {
        return botaoInvisivel();
    }

    @Override
    protected JButton createIncreaseButton(int orientacao) {
        return botaoInvisivel();
    }

    @Override
    protected void paintTrack(Graphics g, JComponent componente, Rectangle area) {
        componente.setOpaque(false);
    }

    @Override
    protected void paintThumb(Graphics g, JComponent componente, Rectangle area) {
        if (area.isEmpty()) {
            return;
        }
        Graphics2D g2 = Tema.suavizar((Graphics2D) g.create());
        g2.setColor(isDragging || isThumbRollover() ? COR_ALCA_ATIVA : COR_ALCA);
        g2.fillRoundRect(area.x + 3, area.y + 2, area.width - 5, area.height - 4, 6, 6);
        g2.dispose();
    }

    private static JButton botaoInvisivel() {
        JButton botao = new JButton();
        botao.setPreferredSize(new Dimension(0, 0));
        botao.setMinimumSize(new Dimension(0, 0));
        botao.setMaximumSize(new Dimension(0, 0));
        return botao;
    }
}
