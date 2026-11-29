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
public class PC {

    /**
     * Inicializa um novo objeto {@code PC}. Este será usado como contador de programa do processador.
     * @param ui 
     *        A interface de usuário, que será usada pela unidade de controle para mostrar informações ao usuário do sistema. Deve implementar a Interface UI.
     */
    protected PC(UI ui) {
        this.ui = ui;
    }
    private UI ui;
    private int contagem = 0;
    private boolean definido = false;

    /**
     * Incrementa o valor do contador de programa.
     * Este método pode ser utilizado pela unidade de controle após uma instrução ser executada.
     */
    protected void incrementar() {
        ui.ligar(UI.PC);
        if (!definido) {
            contagem++;
        } else {
            definido = false;
        }
        ui.mostrar(UI.PC, contagem);
        Controle.clock();
        ui.desligar(UI.PC);
    }

    /**
     * Zera o valor do contador de programa.
     * Este método pode ser utilizado ao interromper o processamento.
     */
    protected void zerar() {
        ui.ligar(UI.PC);
        contagem = 0;
        ui.mostrar(UI.PC, contagem);
        Controle.clock();
        ui.desligar(UI.PC);
    }

    /**
     * Definir o valor do contador de progrma.
     * Este método pode ser usado pela unidade de controle, em solicitação da unidade geral de processamento, para realizar uma instrução de salto.
     * @param contagem 
     *        Valor a ser definido no contador de programa.
     */
    protected void definirContagem(int contagem) {
        ui.ligar(UI.PC);
        this.contagem = contagem;
        definido = true;
        ui.mostrar(UI.PC, this.contagem);
        Controle.clock();
        ui.desligar(UI.PC);
    }

    /**
     * Retorna o valor atual do contador de programa.
     * Este método pode ser usado quando uma nova instrução for buscada na memória.
     * @return Inteiro com o valor do contador de programa.
     */
    protected int getContagem() {
        ui.ligar(UI.PC);
        Controle.clock();
        ui.desligar(UI.PC);
        return contagem;
    }
}
