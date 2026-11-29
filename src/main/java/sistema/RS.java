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
public class RS {
    
    /**
     * Inicializa um novo objeto {@code RS}. Este será usado como resgitrador de estado da ULA.
     * @param ui 
     *        A interface de usuário, que será usada pela unidade de controle para mostrar informações ao usuário do sistema. Deve implementar a Interface UI.
     */
    protected RS(UI ui) {
        this.ui = ui;
    }
    
    protected static final int ZERO = 1;
    protected static final int OVERFLOW = 2;
    protected static final int DIVZERO = 3;
    
    private UI ui;

    private int valor;

    /**
     * Retorna o valor armazenado no registrador RS.
     * Este método pode ser usado quando for necessário usar o valor armazenado em RS.
     * @return Inteiro com o valor armazenado em RS.
     */
    protected int getValor() {
        ui.ligar(UI.RS);
        Controle.clock();
        ui.desligar(UI.RS);
        return valor;
    }

    /**
     * Definir o valor a ser armazenado em RS.
     * Este mpetodo pode se usado para armazenar o valor de estado da ULA em RS.
     * @param valor 
     *        Valor que será armazenado em RS.
     */
    protected void setValor(int valor) {
        ui.ligar(UI.RS);
        this.valor = valor;
        ui.mostrar(UI.RS, valor);
        Controle.clock();
        ui.desligar(UI.RS);
    }
}
