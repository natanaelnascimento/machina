/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sistema;

/**
 *
 * @author Natan Nascimento
 */
public class Barramento {
    
    private int dados;
    private int endereco;
    private int sinal;

    /**
     * Retorna os dados que estão no barramento.
     * Esses dados devem ter sido carregados anteriormente através do método {@code setDados(int dados)}.
     * @return Inteiro com os dados
     */
    protected int getDados() {
        return dados;
    }

    /**
     * Carrega os dados no argumento para o barramento, tonando-os deisponíveis para serem carregados posteriormente através do método {@code getdados()}.
     * @param dados
     *        Dados que serão carregados no barramento.
     */
    protected void setDados(int dados) {
        this.dados = dados;
    }

    /**
     * Retorna o endereço que está no barramento.
     * O endereço deve ter sido carregado anteriormente através do método {@code setEndereço(int endereço)}.
     * @return Inteiro com o endereço
     */
    protected int getEndereco() {
        return endereco;
    }

    /**
     * Define o endereço que será usado por componentes conectados ao barramento.
     * @param endereco
     *        O endereço a ser carregado no barramento.
     */
    protected void setEndereco(int endereco) {
        this.endereco = endereco;
    }

    /**
     * Retorna o sinal de operação da memória disponível no barramento.
     * O sinal definine se a operação será de leitura ou escrita.
     * @return Inteiro com o sinal.
     */
    protected int getSinal() {
        return sinal;
    }

    /**
     * Define o sinal de operação da memória.
     * O sinal poderá ser usado através do método {@code getSinal()} para definir a operação da memória como escrita ou leitura.
     * @param sinal 
     *        Inteiro que representa o sinal de leitura ou escrita
     */
    protected void setSinal(int sinal) {
        this.sinal = sinal;
    }
}
