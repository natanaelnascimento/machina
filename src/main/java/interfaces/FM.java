/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package interfaces;

import java.io.File;

/**
 *
 * @author Natan Nascimento
 */
public interface FM {

    public static final int ABRIR = 0;
    public static final int SALVAR = 1;
    public static final int CODIGO = 2;
    public static final int MEMORIA = 3;
    public static final int OUTRO = 4;
    public static final String NEW_LINE = System.getProperty("line.separator");
    public static final String NEW_PATH = System.getProperty("file.separator");
    public static final String EXT_CODIGO = ".vn";
    public static final String EXT_MEMORIA = ".vnm";
    
    public File getCaminhoAtual();
    public boolean carregarArquivo();
    public boolean existe(String caminho);
    public void salvarArquivo(int tipo);
    public void setConteudoArquivo(String conteudo, int tipo);
    public void resetCaminhoArquivo();
    public boolean setArquivo(String caminho, int op);
    public boolean disponivel(int tipo);
    public String getConteudoArquivoCodigo();
    public int[] getConteudoArquivoMemoria();
    public String carregarArquivoAbout(String nome);
    public boolean caminhoCarregado();
    public void salvarVelocidade(int velocidade);
    public int carregarVelocidade();
    public String getErro();
    public void reset();
    public int getTipo();
}