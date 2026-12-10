package org.example;

import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.KeyStroke;
import javax.swing.SwingConstants;
import javax.swing.Timer;
import javax.swing.AbstractAction;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Component;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.util.EnumMap;
import java.util.Map;

public class JanelaPomodoro extends JFrame {

    private static final int LARGURA_COLUNA = 480;

    private final transient SessaoPomodoro sessao = new SessaoPomodoro();
    private final transient Cronometro cronometro = new Cronometro(System::currentTimeMillis);
    private final Map<Modo, BotaoAba> abas = new EnumMap<>(Modo.class);
    private final Cabecalho cabecalho = new Cabecalho();
    private final DisplayDigital display = new DisplayDigital();
    private final BotaoIniciar botaoIniciar = new BotaoIniciar();
    private final JLabel rotuloCiclo = criarRotulo(16, Font.PLAIN, new Color(255, 255, 255, 170));
    private final JLabel rotuloMensagem = criarRotulo(19, Font.PLAIN, Color.WHITE);
    private final PainelTarefas painelTarefas = new PainelTarefas();
    private final PainelFundo raiz = new PainelFundo();
    private final transient TransicaoDePaleta transicao = new TransicaoDePaleta(Modo.POMODORO.paleta(), this::pintarCom);

    public JanelaPomodoro() {
        super("Pomotimer");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setContentPane(raiz);
        raiz.add(criarAreaRolavel(), BorderLayout.CENTER);
        registrarAtalhoEspaco();

        botaoIniciar.addActionListener(e -> alternarCronometro());
        aplicarModo(Modo.POMODORO);
        new Timer(100, e -> atualizarTempo()).start();

        setMinimumSize(new Dimension(560, 560));
        setSize(600, 780);
        setLocationRelativeTo(null);
    }

    private JScrollPane criarAreaRolavel() {
        JPanel envoltorio = new JPanel(new GridBagLayout());
        envoltorio.setOpaque(false);
        GridBagConstraints posicao = new GridBagConstraints();
        posicao.anchor = GridBagConstraints.NORTH;
        posicao.weighty = 1;
        posicao.insets = new Insets(12, 0, 36, 0);
        envoltorio.add(criarColuna(), posicao);

        JScrollPane rolagem = new JScrollPane(envoltorio);
        rolagem.setOpaque(false);
        rolagem.getViewport().setOpaque(false);
        rolagem.setBorder(null);
        rolagem.getVerticalScrollBar().setUnitIncrement(16);
        rolagem.getVerticalScrollBar().setUI(new BarraDeRolagemDiscreta());
        rolagem.getVerticalScrollBar().setOpaque(false);
        return rolagem;
    }

    private JPanel criarColuna() {
        JPanel coluna = new JPanel();
        coluna.setOpaque(false);
        coluna.setLayout(new BoxLayout(coluna, BoxLayout.Y_AXIS));

        JPanel cartao = criarCartao();

        coluna.add(cabecalho);
        coluna.add(Box.createVerticalStrut(36));
        coluna.add(cartao);
        coluna.add(Box.createVerticalStrut(22));
        coluna.add(rotuloCiclo);
        coluna.add(Box.createVerticalStrut(4));
        coluna.add(rotuloMensagem);
        coluna.add(Box.createVerticalStrut(30));
        coluna.add(painelTarefas);
        fixarLargura(cabecalho);
        fixarLargura(cartao);
        fixarLargura(painelTarefas);
        return coluna;
    }

    private JPanel criarCartao() {
        PainelCartao cartao = new PainelCartao();
        cartao.setLayout(new BoxLayout(cartao, BoxLayout.Y_AXIS));
        cartao.setBorder(BorderFactory.createEmptyBorder(22, 26, 30, 26));

        JPanel linhaAbas = new JPanel(new FlowLayout(FlowLayout.CENTER, 2, 0));
        linhaAbas.setOpaque(false);
        for (Modo modo : Modo.values()) {
            BotaoAba aba = new BotaoAba(modo.nome());
            aba.addActionListener(e -> selecionarModo(modo));
            abas.put(modo, aba);
            linhaAbas.add(aba);
        }

        display.setAlignmentX(Component.CENTER_ALIGNMENT);
        display.setMaximumSize(new Dimension(Integer.MAX_VALUE, 150));

        JPanel linhaBotao = new JPanel(new FlowLayout(FlowLayout.CENTER, 0, 0));
        linhaBotao.setOpaque(false);
        linhaBotao.add(botaoIniciar);

        cartao.add(linhaAbas);
        cartao.add(Box.createVerticalStrut(34));
        cartao.add(display);
        cartao.add(Box.createVerticalStrut(38));
        cartao.add(linhaBotao);
        return cartao;
    }

    private void fixarLargura(JComponent componente) {
        componente.setAlignmentX(Component.CENTER_ALIGNMENT);
        componente.setMaximumSize(new Dimension(LARGURA_COLUNA, Integer.MAX_VALUE));
    }

    private void registrarAtalhoEspaco() {
        raiz.getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW).put(KeyStroke.getKeyStroke("SPACE"), "alternar");
        raiz.getActionMap().put("alternar", new AbstractAction() {
            @Override
            public void actionPerformed(ActionEvent evento) {
                alternarCronometro();
            }
        });
    }

    private void alternarCronometro() {
        if (cronometro.estaRodando()) {
            cronometro.pausar();
        } else {
            cronometro.iniciar();
        }
        atualizarBotao();
    }

    private void selecionarModo(Modo modo) {
        if (modo == sessao.modoAtual()) {
            return;
        }
        if (cronometro.estaRodando() && !confirmarTroca()) {
            return;
        }
        sessao.trocarPara(modo);
        aplicarModo(modo);
    }

    private boolean confirmarTroca() {
        int resposta = JOptionPane.showConfirmDialog(this,
                "O cronômetro ainda está rodando. Trocar mesmo assim?",
                "Trocar modo", JOptionPane.YES_NO_OPTION);
        return resposta == JOptionPane.YES_OPTION;
    }

    private void aplicarModo(Modo modo) {
        cronometro.definir(modo.duracao());
        transicao.irPara(modo.paleta());
        abas.forEach((modoAba, aba) -> aba.setSelecionada(modoAba == modo));
        rotuloCiclo.setText("#" + sessao.numeroDoCiclo());
        rotuloMensagem.setText(modo.mensagem());
        atualizarBotao();
        atualizarTempo();
    }

    private void pintarCom(Paleta paleta) {
        raiz.setPaleta(paleta);
        display.setCor(paleta.digito());
        botaoIniciar.setCores(paleta.botao(), paleta.textoBotao());
        cabecalho.setPaleta(paleta);
        painelTarefas.setCorDestaque(paleta.digito());
    }

    private void atualizarBotao() {
        boolean rodando = cronometro.estaRodando();
        botaoIniciar.setText(rodando ? "PAUSAR" : "INICIAR");
        botaoIniciar.setAfundado(rodando);
    }

    private void atualizarTempo() {
        if (cronometro.estaRodando() && cronometro.terminou()) {
            Toolkit.getDefaultToolkit().beep();
            aplicarModo(sessao.concluirModoAtual());
            return;
        }
        int segundos = cronometro.segundosRestantes();
        String tempo = String.format("%02d:%02d", segundos / 60, segundos % 60);
        display.setTexto(tempo);
        display.setDoisPontosAcesos(!cronometro.estaRodando() || System.currentTimeMillis() % 1000 < 500);
        cabecalho.setProgresso(cronometro.progresso());
        setTitle(tempo + " - " + sessao.modoAtual().mensagem());
    }

    private static JLabel criarRotulo(int tamanho, int estilo, Color cor) {
        JLabel rotulo = new JLabel(" ", SwingConstants.CENTER);
        rotulo.setFont(Tema.fonte(estilo, tamanho));
        rotulo.setForeground(cor);
        rotulo.setAlignmentX(Component.CENTER_ALIGNMENT);
        return rotulo;
    }
}
