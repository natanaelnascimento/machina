/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gui;

import gui.msg.Mensagem;
import interfaces.FM;
import interfaces.IC;
import interfaces.IS;
import interfaces.UI;
import java.util.ArrayList;
import javax.swing.LookAndFeel;

/**
 *
 * @author Natan Nascimento
 */
public class GUI extends Thread implements UI {

    public GUI(FM fileManager, boolean load_file, boolean no_errors) {
        this.fileManager = fileManager;
        this.load_file = load_file;
        this.no_errors = no_errors;
    }

    public void run() {
        iniciar();
    }
    private Janela janela;
    private IS sistema;
    private FM fileManager;
    private IC compilador;
    private static LookAndFeel laf;
    String temp;
    private boolean load_file;
    private boolean no_errors;
    Thread t;

    public void setIS(IS sistema) {
        this.sistema = sistema;
    }

    public void setIC(IC compilador) {
        this.compilador = compilador;
    }

    public void ligar(int componente) {
        switch (componente) {
            case UI.MEM: {
                janela.desligarMem();
                timerFast();
                janela.ligarMem();
                break;
            }
            case UI.BUS: {
                janela.desligarBus();
                timerFast();
                janela.ligarBus();
                break;
            }
            case UI.DECOD: {
                janela.desligarDecod();
                timerFast();
                janela.ligarDecod();
                break;
            }
            case UI.CONTROLE: {
                janela.desligarControle();
                timerFast();
                janela.ligarControle();
                break;
            }
            case UI.PC: {
                janela.desligarPC();
                timerFast();
                janela.ligarPC();
                break;
            }
            case UI.UPG: {
                janela.desligarUPG();
                timerFast();
                janela.ligarUPG();
                break;
            }
            case UI.R1: {
                janela.desligarR1();
                timerFast();
                janela.ligarR1();
                break;
            }
            case UI.R2: {
                janela.desligarR2();
                timerFast();
                janela.ligarR2();
                break;
            }
            case UI.ULA: {
                janela.desligarULA();
                timerFast();
                janela.ligarULA();
                break;
            }
            case UI.RT: {
                janela.desligarRT();
                timerFast();
                janela.ligarRT();
                break;
            }
            case UI.RS: {
                janela.desligarRS();
                timerFast();
                janela.ligarRS();
                break;
            }
            case UI.VIA_BU_DO: {
                janela.desligarViaBU_DO();
                timerFast();
                janela.ligarViaBU_DO();
                break;
            }
            case UI.VIA_CO_BU: {
                janela.desligarViaCO_BU();
                timerFast();
                janela.ligarViaCO_BU();
                break;
            }
            case UI.VIA_CO_PC: {
                janela.desligarViaCO_PC();
                timerFast();
                janela.ligarViaCO_PC();
                break;
            }
            case UI.VIA_CO_R1: {
                janela.desligarViaCO_R1();
                timerFast();
                janela.ligarViaCO_R1();
                break;
            }
            case UI.VIA_CO_R2: {
                janela.desligarViaCO_R2();
                timerFast();
                janela.ligarViaCO_R2();
                break;
            }
            case UI.VIA_CO_UL: {
                janela.desligarViaCO_UL();
                timerFast();
                janela.ligarViaCO_UL();
                break;
            }
            case UI.VIA_CO_UP: {
                janela.desligarViaCO_UP();
                timerFast();
                janela.ligarViaCO_UP();
                break;
            }
            case UI.VIA_DO_CO: {
                janela.desligarViaDO_CO();
                timerFast();
                janela.ligarViaDO_CO();
                break;
            }
            case UI.VIA_R1_UL: {
                janela.desligarViaR1_UL();
                timerFast();
                janela.ligarViaR1_UL();
                break;
            }
            case UI.VIA_R2_UL: {
                janela.desligarViaR2_UL();
                timerFast();
                janela.ligarViaR2_UL();
                break;
            }
            case UI.VIA_RS_CO: {
                janela.desligarViaRS_CO();
                timerFast();
                janela.ligarViaRS_CO();
                break;
            }
            case UI.VIA_RT_CO: {
                janela.desligarViaRT_CO();
                timerFast();
                janela.ligarViaRT_CO();
                break;
            }
            case UI.VIA_UL_RS: {
                janela.desligarViaUL_RS();
                timerFast();
                janela.ligarViaUL_RS();
                break;
            }
            case UI.VIA_UL_RT: {
                janela.desligarViaUL_RT();
                timerFast();
                janela.ligarViaUL_RT();
                break;
            }
        }
    }

    public void desligar(int componente) {
        switch (componente) {
            case UI.MEM: {
                janela.desligarMem();
                break;
            }
            case UI.BUS: {
                janela.desligarBus();
                break;
            }
            case UI.DECOD: {
                janela.desligarDecod();
                break;
            }
            case UI.CONTROLE: {
                janela.desligarControle();
                break;
            }
            case UI.PC: {
                janela.desligarPC();
                break;
            }
            case UI.UPG: {
                janela.desligarUPG();
                break;
            }
            case UI.R1: {
                janela.desligarR1();
                break;
            }
            case UI.R2: {
                janela.desligarR2();
                break;
            }
            case UI.ULA: {
                janela.desligarULA();
                break;
            }
            case UI.RT: {
                janela.desligarRT();
                break;
            }
            case UI.RS: {
                janela.desligarRS();
                break;
            }
            case UI.VIA_BU_DO: {
                janela.desligarViaBU_DO();
                break;
            }
            case UI.VIA_CO_BU: {
                janela.desligarViaCO_BU();
                break;
            }
            case UI.VIA_CO_PC: {
                janela.desligarViaCO_PC();
                break;
            }
            case UI.VIA_CO_R1: {
                janela.desligarViaCO_R1();
                break;
            }
            case UI.VIA_CO_R2: {
                janela.desligarViaCO_R2();
                break;
            }
            case UI.VIA_CO_UL: {
                janela.desligarViaCO_UL();
                break;
            }
            case UI.VIA_CO_UP: {
                janela.desligarViaCO_UP();
                break;
            }
            case UI.VIA_DO_CO: {
                janela.desligarViaDO_CO();
                break;
            }
            case UI.VIA_R1_UL: {
                janela.desligarViaR1_UL();
                break;
            }
            case UI.VIA_R2_UL: {
                janela.desligarViaR2_UL();
                break;
            }
            case UI.VIA_RS_CO: {
                janela.desligarViaRS_CO();
                break;
            }
            case UI.VIA_RT_CO: {
                janela.desligarViaRT_CO();
                break;
            }
            case UI.VIA_UL_RS: {
                janela.desligarViaUL_RS();
                break;
            }
            case UI.VIA_UL_RT: {
                janela.desligarViaUL_RT();
                break;
            }
        }
    }

    public void mostrar(int componente, int dado) {
        switch (componente) {
            case UI.DECOD_IN: {
                mostrarDecodIn(dado);
                break;
            }
            case UI.DECOD_OUT: {
                mostrarDecodOut(dado);
                break;
            }
            case UI.PC: {
                mostrarPC(dado);
                break;
            }
            case UI.R1: {
                mostrarR1(dado);
                break;
            }
            case UI.R2: {
                mostrarR2(dado);
                break;
            }
            case UI.ULA_R1: {
                mostrarULAR1(dado);
                break;
            }
            case UI.ULA_R2: {
                mostrarULAR2(dado);
                break;
            }
            case UI.ULA_OP: {
                mostrarULAOP(dado);
                break;
            }
            case UI.RT: {
                mostrarRT(dado);
                break;
            }
            case UI.RS: {
                mostrarRS(dado);
                break;
            }
        }
    }

    public void desligarTudo() {
        janela.desligarTudo();
    }

    public void carregarMem(int[] dados) {
        janela.desativarBotoes();
        janela.definirStatus(Janela.LOAD);
        int[] temp = new int[64];
        mostrarMemoria(temp, 0);
        carregarMemoria(dados);
        zerar2();
        janela.definirStatus(Janela.STOP);
        janela.ativarBotoes();
    }

    public void mostrarMem(int[] dados, int end) {
        mostrarMemoria(dados, end);
    }

    public void selecionarMem(int ind) {
        janela.selecionarMemoria(ind);
    }

    public void parar() {
        janela.definirStatus(Janela.STOP);
    }

    private void iniciar() {
        janela = new Janela(fileManager, sistema, compilador);
        janela.setThread(t);
        janela.start();
        timer2();
        janela.desativarBotoes();
        startComponents();
    }

    public void startComponents() {
        janela.desativarBotoes();
        janela.definirStatus(Janela.LOAD);
        janela.ligarLEDs1();
        timer2();
        janela.ligarLEDs2();
        timer2();
        janela.ligarLEDs3();
        timer2();
        int[] mem;
        if (load_file && (fileManager.getTipo() == FM.MEMORIA) && no_errors) {
            mem = fileManager.getConteudoArquivoMemoria();
            sistema.definirOP(IS.CARREGAR);
            sistema.carregarMemoria(mem);
            t = new Thread((Runnable) sistema);
            t.start();
        } else {
            mem = new int[64];
            carregarMemoria(mem);
        }
        timer3();
        janela.desligarLEDs1();
        janela.desligarLEDs2();
        janela.desligarLEDs3();
        janela.ativarBotoes();
        janela.definirStatus(Janela.STOP);
        if (load_file && (fileManager.getTipo() == FM.CODIGO) && no_errors) {
            janela.novoEditor();
        }
        if (!no_errors && load_file) {
            Mensagem.mostrarMensagem(janela, "Parece que há um problema com este arquivo.\n" + fileManager.getErro(), "Encontramos um problema!", Mensagem.WARNING, true);
        }
    }

    public void zerar() {
        mostrarDecodIn(0);
        mostrarDecodOut(0);
        mostrarPC(0);
        mostrarR1(0);
        mostrarR2(0);
        mostrarULAR1(0);
        mostrarULAR2(0);
        mostrarULAOP(0);
        mostrarRT(0);
        mostrarRS(0);
    }

    private void zerar2() {
        mostrarDecodIn(0);
        timer1();
        mostrarDecodOut(0);
        timer1();
        mostrarPC(0);
        timer1();
        mostrarR1(0);
        timer1();
        mostrarR2(0);
        timer1();
        mostrarULAR1(0);
        timer1();
        mostrarULAR2(0);
        timer1();
        mostrarULAOP(0);
        timer1();
        mostrarRT(0);
        timer1();
        mostrarRS(0);
    }

    public Janela getJanela() {
        return janela;
    }

    private void timerFast() {
        try {
            Thread.sleep(40);
        } catch (InterruptedException ex) {
        }
    }

    private void timer1() {
        try {
            Thread.sleep(250);
        } catch (InterruptedException ex) {
        }
    }

    private void timer2() {
        try {
            Thread.sleep(500);
        } catch (InterruptedException ex) {
        }
    }

    private void timer3() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException ex) {
        }
    }

    private void carregarMemoria(int[] dados) {
        ArrayList<String> temp = new ArrayList<>();
        int[] temp2 = sistema.toMemArray(dados);
        for (int i = 0; i < 64; i++) {
            temp.add(compilador.toHex2(i) + " " + compilador.toBin16(temp2[i]));
            String[] temp3 = new String[temp.size()];
            temp3 = temp.toArray(temp3);
            janela.mostrarMemoria(temp3);
            janela.selecionarMemoria(i);
            timerFast();
        }
        janela.selecionarMemoria(0);
        janela.removerSelecaoMemoria();
    }

    private void mostrarMemoria(int[] dados, int ind) {
        String[] temp = new String[64];
        for (int i = 0; i < 64; i++) {
            temp[i] = compilador.toHex2(i) + " " + compilador.toBin16(dados[i]);
        }
        janela.mostrarMemoria(temp);
        janela.selecionarMemoria(ind);
    }

    private void mostrarDecodIn(int valor) {
        janela.mostrarDecodIn(compilador.toBin16(valor));
    }

    private void mostrarDecodOut(int valor) {
        janela.mostrarDecodOut(compilador.toBin16(valor));
    }

    private void mostrarPC(int valor) {
        janela.mostrarPC(compilador.toBin6(valor));
    }

    private void mostrarULAR1(int valor) {
        janela.mostrarULAR1(compilador.toBin16(valor));
    }

    private void mostrarULAR2(int valor) {
        janela.mostrarULAR2(compilador.toBin16(valor));
    }

    private void mostrarULAOP(int valor) {
        janela.mostrarULAOP(compilador.toBin3(valor));
    }

    private void mostrarR1(int valor) {
        janela.mostrarR1(compilador.toBin16(valor));
    }

    private void mostrarR2(int valor) {
        janela.mostrarR2(compilador.toBin16(valor));
    }

    private void mostrarRS(int valor) {
        janela.mostrarRS(compilador.toBin2(valor));
    }

    private void mostrarRT(int valor) {
        janela.mostrarRT(compilador.toBin16(valor));
    }

    public static void setLookAndFeel() {
        /* Set the look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel ">
        if (!System.getProperty("os.name").toLowerCase().contains("windows")) {
            try {
                laf = javax.swing.UIManager.getLookAndFeel();
                for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                    if ("Nimbus".equals(info.getName())) {
                        javax.swing.UIManager.setLookAndFeel(info.getClassName());
                        break;
                    }
                }
            } catch (ClassNotFoundException ex) {
                java.util.logging.Logger.getLogger(Sobre.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
            } catch (InstantiationException ex) {
                java.util.logging.Logger.getLogger(Sobre.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
            } catch (IllegalAccessException ex) {
                java.util.logging.Logger.getLogger(Sobre.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
            } catch (javax.swing.UnsupportedLookAndFeelException ex) {
                java.util.logging.Logger.getLogger(Sobre.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
            }
        }
        //</editor-fold>
    }

    public static void restoreLookAndFeel() {
        /* Set the old look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel ">
        if (laf != null) {
            try {
                javax.swing.UIManager.setLookAndFeel(laf);
            } catch (javax.swing.UnsupportedLookAndFeelException ex) {
                java.util.logging.Logger.getLogger(Sobre.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
            }
        }
        //</editor-fold>
    }
}