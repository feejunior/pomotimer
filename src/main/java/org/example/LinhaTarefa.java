package org.example;

import javax.swing.JComponent;
import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.awt.font.TextAttribute;
import java.util.Map;

public class LinhaTarefa extends JComponent {

    private static final int ALTURA = 56;
    private static final int TAMANHO_CHECK = 22;
    private static final int AREA_REMOVER = 44;
    private static final Color COR_CARTAO = new Color(255, 255, 255, 16);
    private static final Color COR_TEXTO = new Color(255, 255, 255, 230);
    private static final Color COR_CONCLUIDA = new Color(255, 255, 255, 110);
    private static final Color COR_CHECK_VAZIO = new Color(255, 255, 255, 40);
    private static final Color COR_TIQUE = new Color(0, 0, 0, 210);
    private static final Font FONTE = Tema.fonte(Font.BOLD, 15);
    private static final Font FONTE_RISCADA = FONTE.deriveFont(Map.of(TextAttribute.STRIKETHROUGH, TextAttribute.STRIKETHROUGH_ON));

    private final String texto;
    private boolean concluida;
    private Color corDestaque = Modo.POMODORO.paleta().digito();

    public LinhaTarefa(String texto, Runnable aoRemover) {
        this.texto = texto;
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setPreferredSize(new Dimension(480, ALTURA));
        setMaximumSize(new Dimension(Integer.MAX_VALUE, ALTURA));
        addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evento) {
                if (evento.getX() > getWidth() - AREA_REMOVER) {
                    aoRemover.run();
                } else {
                    concluida = !concluida;
                    repaint();
                }
            }
        });
    }

    public void setCorDestaque(Color cor) {
        corDestaque = cor;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = Tema.suavizar((Graphics2D) g.create());

        int alturaCartao = ALTURA - 8;
        g2.setColor(COR_CARTAO);
        g2.fillRoundRect(0, 0, getWidth(), alturaCartao, 8, 8);

        int xCheck = 16;
        int yCheck = (alturaCartao - TAMANHO_CHECK) / 2;
        g2.setColor(concluida ? corDestaque : COR_CHECK_VAZIO);
        g2.fillOval(xCheck, yCheck, TAMANHO_CHECK, TAMANHO_CHECK);
        g2.setColor(concluida ? COR_TIQUE : COR_CARTAO);
        g2.setStroke(new BasicStroke(2.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
        g2.drawPolyline(
                new int[]{xCheck + 6, xCheck + 10, xCheck + 16},
                new int[]{yCheck + 11, yCheck + 15, yCheck + 7},
                3);

        g2.setFont(concluida ? FONTE_RISCADA : FONTE);
        g2.setColor(concluida ? COR_CONCLUIDA : COR_TEXTO);
        FontMetrics metricas = g2.getFontMetrics();
        g2.drawString(texto, xCheck + TAMANHO_CHECK + 14, (alturaCartao - metricas.getHeight()) / 2 + metricas.getAscent());

        int centroX = getWidth() - AREA_REMOVER / 2;
        int centroY = alturaCartao / 2;
        g2.setColor(COR_CONCLUIDA);
        g2.drawLine(centroX - 5, centroY - 5, centroX + 5, centroY + 5);
        g2.drawLine(centroX - 5, centroY + 5, centroX + 5, centroY - 5);
        g2.dispose();
    }
}
