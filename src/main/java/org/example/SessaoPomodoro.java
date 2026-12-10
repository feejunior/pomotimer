package org.example;

public class SessaoPomodoro {

    private static final int FOCOS_ATE_PAUSA_LONGA = 4;

    private Modo modoAtual = Modo.POMODORO;
    private int focosCompletos;

    public Modo modoAtual() {
        return modoAtual;
    }

    public void trocarPara(Modo modo) {
        modoAtual = modo;
    }

    public Modo concluirModoAtual() {
        if (modoAtual == Modo.POMODORO) {
            focosCompletos++;
            modoAtual = focosCompletos % FOCOS_ATE_PAUSA_LONGA == 0 ? Modo.PAUSA_LONGA : Modo.PAUSA_CURTA;
        } else {
            modoAtual = Modo.POMODORO;
        }
        return modoAtual;
    }

    public int numeroDoCiclo() {
        int numero = modoAtual == Modo.POMODORO ? focosCompletos + 1 : focosCompletos;
        return Math.max(1, numero);
    }
}
