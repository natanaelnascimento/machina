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
public class R2 {
    
    /**
     * Inicializa um novo objeto {@code R2}. Este será usado como registrador R2 do processador.
     * @param ui 
     *        A interface de usuário, que será usada pela unidade de controle para mostrar informações ao usuário do sistema. Deve implementar a Interface UI.
     */
    protected R2(UI ui) {
        this.ui = ui;
    }
            
    private UI ui;

    private int valor;

    /**
     * Retorna o valor armazenado no registrador R2.
     * Este método pode ser usado quando for necessário usar o valor armazenado em R2.
     * @return Inteiro com o valor armazenado em R2.
     */
    protected int getValor() {
        ui.ligar(UI.R2);
        Controle.clock();
        ui.desligar(UI.R2);
        return valor;
    }

    /**
     * Definir o valor a ser armazenado em R2.
     * Este mpetodo pode ser usado quando for necessário armazenar um valor em R2.
     * @param valor 
     *        Valor que será armazenado em R2.
     */
    protected void setValor(int valor) {
        ui.ligar(UI.R2);
        this.valor = valor;
        ui.mostrar(UI.R2, valor);
        Controle.clock();
        ui.desligar(UI.R2);
    }
}
