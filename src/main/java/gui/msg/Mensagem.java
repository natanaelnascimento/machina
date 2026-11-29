/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gui.msg;

import java.awt.Component;
import javax.swing.JDialog;
import javax.swing.JFrame;

/**
 *
 * @author Natan
 */
public abstract class Mensagem {

    public static final int WARNING = MsgWindow.WARNING;
    public static final int INFORMATION = MsgWindow.INFORMATION;
    public static final int ERRO = MsgWindow.ERRO;
    public static final int QUESTION = MsgWindow.QUESTION;
    public static final int SIM = MsgWindow.SIM;
    public static final int NAO = MsgWindow.NAO;
    public static final int OK = MsgWindow.OK;
    public static final int CANCELAR = MsgWindow.CANCELAR;

    public static int mostrarMensagem(Component pai, String mensagem, String titulo, int tipo, boolean darkBackground) {
        if(pai instanceof JFrame) {
            JFrame temp = (JFrame) pai;
            return mostrarMensagem(null, temp, mensagem, titulo, tipo, darkBackground);
        } else if (pai instanceof JDialog) {
            JDialog temp = (JDialog) pai;
            return mostrarMensagem(temp, null, mensagem, titulo, tipo, darkBackground);
        } else {
            return mostrarMensagem(null, null, mensagem, titulo, tipo, darkBackground);
        }
    }

    private static int mostrarMensagem(JDialog paid, JFrame paif, String mensagem, String titulo, int tipo, boolean darkBackground) {
        MsgWindow mw = new MsgWindow();
        MsgBackPanel mbp = null;
        if (paid != null) {
            mw = new MsgWindow(paid);
            mbp = new MsgBackPanel(paid);
        } else if (paif != null) {
            mw = new MsgWindow(paif);
            mbp = new MsgBackPanel(paif);
        }
        int retorno = -1;
        if (darkBackground) {
            mbp.mostrar();
            mbp.setVisible(true);
        }
        gui.GUI.setLookAndFeel();
        mw.mostrarMensagem(mensagem, titulo, tipo);
        mw.setVisible(true);
        retorno = mw.getValue();
        if (darkBackground) {
            mbp.ocultar();
        }
        mw.dispose();
        gui.GUI.restoreLookAndFeel();
        return retorno;
    }
}
