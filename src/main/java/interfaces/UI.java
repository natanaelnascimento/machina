/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package interfaces;

/**
 *
 * @author Natan Nascimento
 */
public interface UI {
    
    public static final int MEM = 0;
    public static final int BUS = 1;
    public static final int DECOD = 2;
    public static final int CONTROLE = 3;
    public static final int PC = 4;
    public static final int UPG = 5;
    public static final int ULA = 6;
    public static final int R1 = 7;
    public static final int R2 = 8;
    public static final int RS = 9;
    public static final int RT = 10;
    public static final int VIA_BU_DO = 11;
    public static final int VIA_DO_CO = 12;
    public static final int VIA_CO_PC = 13;
    public static final int VIA_CO_BU = 14;
    public static final int VIA_CO_UP = 15;
    public static final int VIA_CO_R1 = 16;
    public static final int VIA_CO_R2 = 17;
    public static final int VIA_CO_UL = 18;
    public static final int VIA_R1_UL = 19;
    public static final int VIA_R2_UL = 20;
    public static final int VIA_UL_RT = 21;
    public static final int VIA_UL_RS = 22;
    public static final int VIA_RS_CO = 23;
    public static final int VIA_RT_CO = 24;
    public static final int DECOD_IN = 25;
    public static final int DECOD_OUT = 26;
    public static final int ULA_R1 = 27;
    public static final int ULA_R2 = 28;
    public static final int ULA_OP = 29;
    
    
    public void ligar(int componente);
    public void desligar(int componente);
    public void desligarTudo();
    public void mostrar(int componente, int dado);
    public void carregarMem(int[] dados);
    public void mostrarMem(int[] dados, int end);
    public void selecionarMem(int end);
    public void startComponents();
    public void parar();
    public void zerar();
    
}
