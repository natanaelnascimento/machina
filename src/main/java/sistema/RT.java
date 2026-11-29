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
public class RT {
    
    /**
     * Inicializa um novo objeto {@code RS}. Este será usado como resgitrador resultado das operações da ULA.
     * @param ui 
     *        A interface de usuário, que será usada pela unidade de controle para mostrar informações ao usuário do sistema. Deve implementar a Interface UI.
     */
    protected RT(UI ui) {
        this.ui = ui;
    }
    
    private UI ui;

    private int valor;

    /**
     * Retorna o valor armazenado no registrador RT.
     * Este método pode ser usado quando for necessário usar o valor armazenado em RT.
     * @return Inteiro com o valor armazenado em RT.
     */
    protected int getValor() {
        ui.ligar(UI.RT);
        Controle.clock();
        ui.desligar(UI.RT);
        return valor;
    }

    /**
     * Definir o valor a ser armazenado em RT.
     * Este mpetodo pode se usado para armazenar o valor do resultado de uma operação da ULA em RT.
     * @param valor 
     *        Valor que será armazenado em RS.
     */
    protected void setValor(int valor) {
        ui.ligar(UI.RT);
        this.valor = valor;
        ui.mostrar(UI.RT, valor);
        Controle.clock();
        ui.desligar(UI.RT);
    }
}
