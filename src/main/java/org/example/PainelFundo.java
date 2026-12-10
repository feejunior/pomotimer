package org.example;

import javax.swing.JPanel;
import java.awt.BorderLayout;
import java.awt.GradientPaint;
import java.awt.Graphics;
import java.awt.Graphics2D;

public class PainelFundo extends JPanel {

    private transient Paleta paleta = Modo.POMODORO.paleta();

    public PainelFundo() {
        super(new BorderLayout());
    }

    public void setPaleta(Paleta novaPaleta) {
        paleta = novaPaleta;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = (Graphics2D) g.create();
        g2.setPaint(new GradientPaint(0, 0, paleta.fundoTopo(), 0, getHeight(), paleta.fundoBase()));
        g2.fillRect(0, 0, getWidth(), getHeight());
        g2.dispose();
    }
}
