/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package interfaces;

/**
 *
 * @author Natan Nascimento
 */
public interface IS {
    
    public static final int INICIAR = 0;
    public static final int RESET = 1;
    public static final int CARREGAR = 2;

    
    public void pausar();
    public void parar();
    public boolean parado();
    public void definirOP(int op);
    public void carregarMemoria(int[] dados);
    public boolean carregada();
    public void setVelocidade(int velocidade);
    public int getVelocidade();
    public int[] toMemArray(int[] dado);
    
}
