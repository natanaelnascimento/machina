/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package interfaces;

/**
 *
 * @author Natan Nascimento
 */
public interface IC {
    
    public static final int ARQUIVO = 0;
    public static final int SINTAXE = 1;
    
    public boolean definirCodigo(String codigo);
    public boolean compilar();
    public int[] getCodigo();
    public String getCodigoBin();
    public String getErro();
    public int tipoErro();
    public String toBin2(int num);
    public String toBin3(int num);
    public String toBin4(int num);
    public String toBin6(int num);
    public String toBin10(int num);
    public String toBin16(int num);
    public String toHex2(int num);
}
