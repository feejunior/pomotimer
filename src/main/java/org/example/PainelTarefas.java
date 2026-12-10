package org.example;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.Font;
import java.util.ArrayList;
import java.util.List;

public class PainelTarefas extends JPanel {

    private final JPanel lista = new JPanel();
    private final List<LinhaTarefa> linhas = new ArrayList<>();
    private Color corDestaque = Modo.POMODORO.paleta().digito();

    public PainelTarefas() {
        setOpaque(false);
        setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));

        JLabel titulo = new JLabel("Tarefas");
        titulo.setFont(Tema.fonte(Font.BOLD, 18));
        titulo.setForeground(Color.WHITE);
        titulo.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 2, 0, new Color(255, 255, 255, 110)),
                BorderFactory.createEmptyBorder(0, 0, 14, 0)));
        titulo.setMaximumSize(new Dimension(Integer.MAX_VALUE, titulo.getPreferredSize().height));
        titulo.setAlignmentX(Component.LEFT_ALIGNMENT);

        lista.setOpaque(false);
        lista.setLayout(new BoxLayout(lista, BoxLayout.Y_AXIS));
        lista.setAlignmentX(Component.LEFT_ALIGNMENT);

        BotaoAdicionarTarefa botaoAdicionar = new BotaoAdicionarTarefa();
        botaoAdicionar.setAlignmentX(Component.LEFT_ALIGNMENT);
        botaoAdicionar.addActionListener(e -> pedirNovaTarefa());

        add(titulo);
        add(Box.createVerticalStrut(20));
        add(lista);
        add(botaoAdicionar);
    }

    public void setCorDestaque(Color cor) {
        corDestaque = cor;
        linhas.forEach(linha -> linha.setCorDestaque(cor));
    }

    private void pedirNovaTarefa() {
        String texto = JOptionPane.showInputDialog(this, "No que você vai trabalhar?", "Nova tarefa", JOptionPane.PLAIN_MESSAGE);
        if (texto == null || texto.isBlank()) {
            return;
        }
        LinhaTarefa[] referencia = new LinhaTarefa[1];
        LinhaTarefa linha = new LinhaTarefa(texto.strip(), () -> remover(referencia[0]));
        referencia[0] = linha;
        linha.setCorDestaque(corDestaque);
        linha.setAlignmentX(Component.LEFT_ALIGNMENT);
        linhas.add(linha);
        lista.add(linha);
        atualizarLayout();
    }

    private void remover(LinhaTarefa linha) {
        linhas.remove(linha);
        lista.remove(linha);
        atualizarLayout();
    }

    private void atualizarLayout() {
        lista.revalidate();
        revalidate();
        repaint();
    }
}
