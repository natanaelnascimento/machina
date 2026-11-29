/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sistema;

import interfaces.UI;

/**
 *
 * @author Natan Nascimento
 */
public class Memoria {

    /**
     * Inicializa um novo objeto {@code Memoria}. Este será usado como memória principal do sistema.
     * @param ui 
     *        A interface de usuário, que será usada pela unidade de controle para mostrar informações ao usuário do sistema. Deve implementar a Interface UI.
     */
    protected Memoria(UI ui) {
        this.ui = ui;
        dados = new int[QTD_PALAVRAS];
    }
    
    protected UI ui;
    
    /**
     * Valor do sinal de leitura.
     */
    protected static final int LEITURA = 0;
    /**
     * Valor do sinal de escrita.
     */
    protected static final int ESCRITA = 1;
    /**
     * Quantidade máxima de palavras suportada pela memória.
     */
    protected static final int QTD_PALAVRAS = 64;
    
    private int[] dados;
    private Barramento barramento;

    /**
     * Realiza a leitura no endereço passado como argumento e retorna o dado carregado.
     * @param endereco
     *        Endereço de memória a ser lido.
     * @return Inteiro com o dado armazenado no endereço lido.
     */
    private int ler(int endereco) {
        ui.selecionarMem(endereco);
        return dados[endereco];
    }

    /**
     * Realiza a gravação do dado no endereço, ambos passados como argumento.
     * @param endereco
     *        Endereço de memória onde o dado passado será gravado.
     * @param dado 
     *        Dado que será gravado no endereço de memória passado.
     */
    private void gravar(int endereco, int dado) {
        dados[endereco] = dado;
        ui.mostrarMem(dados, endereco);
    }

    /**
     * Carrega o sinal e o endereço no barramento e realiza a operação.
     * A operação será de leitura ou escrita de acordo com o sinal carregado do barramento.
     * Caso seja leitura, o dado lido será carregado no barramento em seguida.
     * Caso seja escrita, o dado será carregado do barramento e gravado no endereço carregado do barramento.
     */
    protected void operar() {
        ui.ligar(UI.MEM);
        ui.ligar(UI.BUS);
        if (barramento.getSinal() == ESCRITA) {
            int tempd = barramento.getDados();
            int tempe = barramento.getEndereco();
            Controle.clock();
            ui.desligar(UI.BUS);
            ui.ligar(UI.MEM);
            gravar(tempe, tempd);
        } else {
            int tempe = barramento.getEndereco();
            Controle.clock();
            ui.desligar(UI.BUS);
            ui.ligar(UI.MEM);
            int tempd = ler(tempe);
            Controle.clock();
            ui.ligar(UI.MEM);
            ui.ligar(UI.BUS);
            barramento.setDados(tempd);
        }
        Controle.clock();
        ui.desligar(UI.BUS);
        ui.desligar(UI.MEM);
    }
    
    /**
     * Define o objeto instanciado de {@code Barramento} a ser usado pela memória.
     * @param barramento 
     *        O barramento a ser definido.
     */
    protected void setBarramento(Barramento barramento) {
        this.barramento = barramento;
    }
    
    /**
     * Carregar os dados do programa na memória.
     * Este método pode ser usado antes de iniciar o processamento para que as intruções e valores sejam carregados na memória.
     * @param dados 
     *        Array com as instruções e valores do programa a ser carregado.
     */
    protected void carregar(int[] dados) {
        ui.ligar(UI.MEM);
        this.dados = dados;
        ui.carregarMem(dados);
        ui.desligar(UI.MEM);
    }
}
