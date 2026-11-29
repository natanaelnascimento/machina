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
public class UPG {
    
    /**
     * Inicializa um novo objeto {@code UPG}. Este será usado como unidade de processamento geral do processador.
     * @param ui 
     *        A interface de usuário, que será usada pela unidade de controle para mostrar informações ao usuário do sistema. Deve implementar a Interface UI.
     */
    protected UPG(UI ui) {
        this.ui = ui;
    }
    
    private UI ui;
    
    private Controle controle;

    private int operacao;
    private int entrada1;
    private int entrada2;
    private int contagemEntradas = 0;
    private int estadoRS;
    
    /**
     * Valor da instrução NOP
     */
    protected static final int NOP = 0;
    /**
     * Valor da instrução MOVE
     */
    protected static final int MOVE = 8;
    /**
     * Valor da instrução MOVM
     */
    protected static final int MOVEM = 9;
    /**
     * Valor da instrução MOVRM
     */
    protected static final int MOVERM = 10;
    /**
     * Valor da instrução MOVEMR
     */
    protected static final int MOVEMR = 11;
    /**
     * Valor da instrução JUMP
     */
    protected static final int JUMP = 12;
    /**
     * Valor da instrução JUMPZ
     */
    protected static final int JUMPZ = 13;
    /**
     * Valor da instrução STOP
     */
    protected static final int STOP = 14;

    /**
     * Define o objeto instanciado de {@code Controle} a ser usado pela UPG.
     *
     * @param controle A unidade de controle a ser definida.
     */
    protected void setControle(Controle controle) {
        this.controle = controle;
    }
    
    /**
     * Define a operação a ser realizada pela unidade de processamento geral.
     * Este étodo pode ser usado pela unidade de controle para deifinir a operação de acordo com a instrução corrente.
     * @param entrada 
     */
    private void setOperacao(int entrada) {
        operacao = entrada;
    }

    /**
     * Definir o valor do primeiro argumento da instrução.
     * @param entrada 
     *        Valor do primeiro argumento a ser definido.
     */
    private void setEntrada1(int entrada) {
        entrada1 = entrada;
    }

    /**
     * Definir o valor do segundo argumento da instrução.
     * @param entrada 
     *        Valor do seugundo argumento a ser definido.
     */
    private void setEntrada2(int entrada) {
        entrada2 = entrada;
    }

    /**
     * Carregar um dado para a unidade de processamento geral.
     * O método é responsável por decidir se é uma instrução ou argumento, de acordo com a ordem em que é carregado.
     * O primeiro dado sempre será a instrução, o seugundo será o primenro argumento, e o terceiro será o segundo argumento.
     * Cada vez que a instrução e os dois argumentos forem carregados, automaticamente inicia-se um novo ciclo.
     * @param entrada 
     *        Dado a ser carregado na UPG.
     */
    protected void entrar(int entrada) {
        ui.ligar(UI.UPG);
        Controle.clock();
        switch (contagemEntradas) {
            case 0: {                
                ui.ligar(UI.UPG);
                setOperacao(entrada);
                contagemEntradas++;
                Controle.clock();
                break;
            }
            case 1: {
                ui.ligar(UI.UPG);
                setEntrada1(entrada);
                contagemEntradas++;
                Controle.clock();
                break;
            }
            case 2:
                ui.ligar(UI.UPG);
                setEntrada2(entrada);
                contagemEntradas = 0;
                Controle.clock();
                break;
        }
        ui.desligar(UI.UPG);
    }

    /**
     * Realizar a operação definida através do método {@code entrar(int entrada)}
     * Este método pode ser usado pela unidade de controle prar realizar a operação depois de carregar a instrução e os argumentos.
     */
    protected void operar() {
        ui.ligar(UI.UPG);
        Controle.clock();
        switch (operacao) {
            case NOP: {
                nop();
                break;
            }
            case MOVE: {
                move();
                break;
            }
            case MOVEM: {
                movem();
                break;
            }
            case MOVERM: {
                moverm();
                break;
            }
            case MOVEMR: {
                movemr();
                break;
            }
            case JUMP: {
                jump();
                break;
            }
            case JUMPZ: {
                jumpz();
                break;
            }
            case STOP: {
                stop();
                break;
            }
        }
        ui.desligar(UI.UPG);
    }
    
    /**
     * Realiza a operação nop (instrução vazia).
     * Esta operação não usa argumentos.
     */
    private void nop() {
        ui.ligar(UI.UPG);
        Controle.clock();
    }
    
    /**
     * Realiza a operação move, para mover dados entre os registradores.
     * Este método usa os argumentos carregados através do método {@code entrar(int entrada)}.
     */
    private void move() {
        ui.ligar(UI.UPG);
        entrada1 += Controle.EAR;
        entrada2 += Controle.EAR;
        Controle.clock();
        ui.ligar(UI.UPG);
        ui.ligar(UI.VIA_CO_UP);
        controle.transferirDado(entrada1, entrada2);
        ui.desligar(UI.VIA_CO_UP);
    }
    
    /**
     * Realiza a operação movem, para mover dados dentro da memória.
     * Este método usa os argumentos carregados através do método {@code entrar(int entrada)}.
     */
    private void movem() {
        ui.ligar(UI.UPG);
        ui.ligar(UI.VIA_CO_UP);
        controle.transferirDado(entrada1, entrada2);
        ui.desligar(UI.VIA_CO_UP);
    }

    /**
     * Realiza a operação moverm, para mover dados de um registrador para um endereço na memória.
     * Este método usa os argumentos carregados através do método {@code entrar(int entrada)}.
     */
    private void moverm() {
        ui.ligar(UI.UPG);
        entrada1 += Controle.EAR;
        Controle.clock();
        ui.ligar(UI.UPG);
        ui.ligar(UI.VIA_CO_UP);
        controle.transferirDado(entrada1, entrada2);
        ui.desligar(UI.VIA_CO_UP);
    }

    /**
     * Realiza a operação movemr, para mover dados de um endereço na memória para um registrador.
     * Este método usa os argumentos carregados através do método {@code entrar(int entrada)}.
     */
    private void movemr() {
        ui.ligar(UI.UPG);
        entrada2 += Controle.EAR;
        Controle.clock();
        ui.ligar(UI.UPG);
        ui.ligar(UI.VIA_CO_UP);
        controle.transferirDado(entrada1, entrada2);
        ui.desligar(UI.VIA_CO_UP);
    }
    
    /**
     * Realiza a operação jump, para realizar saltos para uma determinada posição de memória.
     * Este método usa o primeiro argumento carregado através do método {@code entrar(int entrada)}.
     */
    private void jump() {
        ui.ligar(UI.UPG);
        ui.ligar(UI.VIA_CO_UP);
        controle.definirPC(entrada1);
        ui.desligar(UI.VIA_CO_UP);
    }

    /**
     * Realiza a operação jumpz, para realizar saltos para uma determinada posição de memória, quando o valor do registrador de estado for ZERO.
     * Este método usa o primeiro argumento carregado através do método {@code entrar(int entrada)}.
     */
    private void jumpz() {
        ui.ligar(UI.UPG);
        ui.ligar(UI.VIA_CO_UP);
        estadoRS = controle.valorRS();
        ui.desligar(UI.VIA_CO_UP);
        ui.ligar(UI.UPG);
        if(estadoRS == RS.ZERO) {
            ui.ligar(UI.UPG);
            ui.ligar(UI.VIA_CO_UP);
            controle.definirPC(entrada1);
            ui.desligar(UI.VIA_CO_UP);
        }
    }

    /**
     * Realiza a operação stop para encerrar o programa.
     * Esta operação não usa argumentos.
     */
    private void stop() {
        ui.ligar(UI.UPG);
        ui.ligar(UI.VIA_CO_UP);
        controle.parar();
        ui.desligar(UI.VIA_CO_UP);
    }
}