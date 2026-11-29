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
public class R1 {
    
    /**
     * Inicializa um novo objeto {@code R1}. Este será usado como registrador R1 do processador.
     * @param ui 
     *        A interface de usuário, que será usada pela unidade de controle para mostrar informações ao usuário do sistema. Deve implementar a Interface UI.
     */
    protected R1(UI ui) {
        this.ui = ui;
    }
            
    private UI ui;

    private int valor;

    /**
     * Retorna o valor armazenado no registrador R1.
     * Este método pode ser usado quando for necessário usar o valor armazenado em R1.
     * @return Inteiro com o valor armazenado em R1.
     */
    protected int getValor() {
        ui.ligar(UI.R1);
        Controle.clock();
        ui.desligar(UI.R1);
        return valor;
    }

    /**
     * Definir o valor a ser armazenado em R1.
     * Este mpetodo pode ser usado quando for necessário armazenar um valor em R1.
     * @param valor 
     *        Valor que será armazenado em R1.
     */
    protected void setValor(int valor) {
        ui.ligar(UI.R1);
        this.valor = valor;
        ui.mostrar(UI.R1, valor);
        Controle.clock();
        ui.desligar(UI.R1);
    }
}
