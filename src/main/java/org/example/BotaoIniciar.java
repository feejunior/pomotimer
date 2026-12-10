package org.example;

import javax.swing.JButton;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.font.TextAttribute;
import java.awt.font.TextLayout;
import java.util.Map;

public class BotaoIniciar extends JButton {

    private static final int SOMBRA = 6;
    private static final int ARCO = 10;
    private static final Font FONTE = Tema.fonte(Font.BOLD, 22)
            .deriveFont(Map.of(TextAttribute.TRACKING, 0.08));

    private boolean afundado;
    private Color corBotao = Color.WHITE;

    public BotaoIniciar() {
        setContentAreaFilled(false);
        setBorderPainted(false);
        setFocusPainted(false);
        setFont(FONTE);
        setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        setPreferredSize(new Dimension(210, 62));
    }

    public void setCores(Color botao, Color texto) {
        corBotao = botao;
        setForeground(texto);
        repaint();
    }

    public void setAfundado(boolean afundado) {
        this.afundado = afundado;
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        Graphics2D g2 = Tema.suavizar((Graphics2D) g.create());

        int alturaBotao = getHeight() - SOMBRA;
        int deslocamento = afundado ? SOMBRA : 0;
        if (!afundado) {
            g2.setColor(escurecer(corBotao, 0.22));
            g2.fillRoundRect(0, SOMBRA, getWidth(), alturaBotao, ARCO, ARCO);
        }
        g2.setColor(getModel().isRollover() ? escurecer(corBotao, 0.05) : corBotao);
        g2.fillRoundRect(0, deslocamento, getWidth(), alturaBotao, ARCO, ARCO);

        TextLayout layout = new TextLayout(getText(), getFont(), g2.getFontRenderContext());
        float x = (getWidth() - layout.getAdvance()) / 2;
        float y = deslocamento + (alturaBotao + layout.getAscent() - layout.getDescent()) / 2f;
        g2.setColor(getForeground());
        layout.draw(g2, x, y);
        g2.dispose();
    }

    private static Color escurecer(Color cor, double fracao) {
        return new Color(
                (int) Math.round(cor.getRed() * (1 - fracao)),
                (int) Math.round(cor.getGreen() * (1 - fracao)),
                (int) Math.round(cor.getBlue() * (1 - fracao)));
    }
}
