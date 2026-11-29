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
public class ULA {

    /**
     * Inicializa um novo objeto {@code ULA}. Este será usado como unidade de lógica e aritimética do processador.
     * @param ui 
     *        A interface de usuário, que será usada pela unidade de controle para mostrar informações ao usuário do sistema. Deve implementar a Interface UI.
     */
    protected ULA(UI ui) {
        this.ui = ui;
    }
    private UI ui;
    private R1 r1;
    private R2 r2;
    private RS rs;
    private RT rt;
    private Controle controle;
    private int entrada1;
    private int entrada2;
    private int operacao;
    private int resultado;
    private int resultado2;
    private int estado = 0;
    /**
     * Valor da instrução ADD
     */
    protected static final int ADD = 1;
    /**
     * Valor da instrução SUB
     */
    protected static final int SUB = 2;
    /**
     * Valor da instrução MUL
     */
    protected static final int MUL = 3;
    /**
     * Valor da instrução DIV
     */
    protected static final int DIV = 4;
    /**
     * Valor da instrução AND
     */
    protected static final int AND = 5;
    /**
     * Valor da instrução OR
     */
    protected static final int OR = 6;
    /**
     * Valor da instrução NOT
     */
    protected static final int NOT = 7;
    /**
     * Valor da instrução MUL
     */
    protected static final int INSTRUCAO_INICIAL = 1;
    /**
     * Valor da primeira instrução da ULA (ADD)
     */
    protected static final int INSTRUCAO_FINAL = 7;
    /**
     * Valor da última instrução da ULA (NOT)
     */

    /**
     * Define o objeto instanciado de {@code R1} a ser usado pela ULA.
     *
     * @param r1 O registrador R1 a ser definido.
     */
    protected void setR1(R1 r1) {
        this.r1 = r1;
    }

    /**
     * Define o objeto instanciado de {@code R2} a ser usado pela ULA.
     *
     * @param r2 O registrador R2 a ser definido.
     */
    protected void setR2(R2 r2) {
        this.r2 = r2;
    }

    /**
     * Define o objeto instanciado de {@code RT} a ser usado pela ULA.
     *
     * @param rt O registrador de resultados da ULA a ser definido.
     */
    protected void setRT(RT rt) {
        this.rt = rt;
    }

    /**
     * Define o objeto instanciado de {@code Controle} a ser usado pela ULA.
     *
     * @param controle A unidade de controle a ser definida.
     */
    protected void setControle(Controle controle) {
        this.controle = controle;
    }

    /**
     * Define o objeto instanciado de {@code RS} a ser usado pela ULA.
     *
     * @param rs O registrador de estado a ser definido.
     */
    protected void setRS(RS rs) {
        this.rs = rs;
    }

    /**
     * Definir qual operação será realizada pela ULA.
     * Este método pode sert utilizado pela unidade de controle para definir a operação.
     * @param operacao 
     *        Valor da operação a ser definida.
     */
    protected void setOperacao(int operacao) {
        ui.ligar(UI.ULA);
        this.operacao = operacao;
        ui.mostrar(UI.ULA_OP, operacao);
        Controle.clock();
        ui.desligar(UI.ULA);
    }

    /**
     * Realiza a operação definida anteriormente através do método {@code setOperacao(int operacao)}.
     * Este método também se responsabiliza por transferir o resultado para RT e posteriormente para o registrador definido, e por transferir o valor de estado para RS.
     */
    protected void operar() {
        ui.ligar(UI.ULA);
        ui.ligar(UI.VIA_R1_UL);
        entrada1 = r1.getValor();
        ui.mostrar(UI.ULA_R1, entrada1);
        ui.desligar(UI.VIA_R1_UL);
        ui.ligar(UI.ULA);
        ui.ligar(UI.VIA_R2_UL);
        entrada2 = r2.getValor();
        ui.mostrar(UI.ULA_R2, entrada2);
        ui.desligar(UI.VIA_R2_UL);
        ui.ligar(UI.ULA);
        calcular();
        Controle.clock();
        ui.ligar(UI.ULA);
        ui.ligar(UI.VIA_UL_RT);
        rt.setValor(resultado);
        ui.desligar(UI.VIA_UL_RT);
        if (estado > 0) {
            ui.ligar(UI.ULA);
            ui.ligar(UI.VIA_UL_RS);
            rs.setValor(estado);
            ui.desligar(UI.VIA_UL_RS);
        }
        ui.ligar(UI.ULA);
        ui.ligar(UI.VIA_CO_UL);
        controle.definirR1();
        ui.desligar(UI.VIA_CO_UL);
        if (operacao == DIV) {
            ui.ligar(UI.ULA);
            ui.ligar(UI.VIA_UL_RT);
            rt.setValor(resultado2);
            ui.desligar(UI.VIA_UL_RT);
            ui.ligar(UI.ULA);
            ui.ligar(UI.VIA_CO_UL);
            controle.definirR2();
            ui.desligar(UI.VIA_CO_UL);
        }
        ui.desligar(UI.ULA);
    }

    /**
     * Seleciona a operação para realizar o cálculo específico.
     */
    private void calcular() {
        ui.ligar(UI.ULA);
        Controle.clock();
        switch (operacao) {
            case ADD: {
                soma();
                break;
            }
            case SUB: {
                subtracao();
                break;
            }
            case MUL: {
                multiplicacao();
                break;
            }
            case DIV: {
                divisao();
                break;
            }
            case AND: {
                e();
                break;
            }
            case OR: {
                ou();
                break;
            }
            case NOT: {
                nao();
                break;
            }
        }
    }

    /**
     * Realiza a operação soma de acordo com os valores carregados de R1 e R2.
     */
    private void soma() {
        int res = entrada1 + entrada2;
        Controle.clock();
        ui.ligar(UI.ULA);
        if (res > Controle.MAX_PALAVRA) {
            estado = RS.OVERFLOW;
        } else {
            resultado = res;
            Controle.clock();
            ui.ligar(UI.ULA);
            if (resultado == 0) {
                estado = RS.ZERO;
            }
            Controle.clock();
        }
    }

    /**
     * Realiza a operação subtração de acordo com os valores carregados de R1 e R2.
     */
    private void subtracao() {
        int res = entrada1 - entrada2;
        Controle.clock();
        ui.ligar(UI.ULA);
        if (res > Controle.MAX_PALAVRA) {
            estado = RS.OVERFLOW;
        } else {
            resultado = res;
            Controle.clock();
            ui.ligar(UI.ULA);
            if (resultado == 0) {
                estado = RS.ZERO;
            }
            Controle.clock();
        }
    }

    /**
     * Realiza a operação multiplicação de acordo com os valores carregados de R1 e R2.
     */
    private void multiplicacao() {
        int res = entrada1 * entrada2;
        Controle.clock();
        ui.ligar(UI.ULA);
        if (res > Controle.MAX_PALAVRA) {
            estado = RS.OVERFLOW;
        } else {
            resultado = res;
            Controle.clock();
            ui.ligar(UI.ULA);
            if (resultado == 0) {
                estado = RS.ZERO;
            }
            Controle.clock();
        }
    }

    /**
     * Realiza a operação divisão de acordo com os valores carregados de R1 e R2.
     */
    private void divisao() {
        if (entrada2 == 0) {
            ui.ligar(UI.ULA);
            estado = RS.DIVZERO;
            Controle.clock();
        } else {
            float res = (float) entrada1 / entrada2;
            Controle.clock();
            ui.ligar(UI.ULA);
            if (res > Controle.MAX_PALAVRA) {
                estado = RS.OVERFLOW;
            } else {
                resultado = (int) res;
                Controle.clock();
                ui.ligar(UI.ULA);
                resultado2 = Integer.parseInt(String.valueOf(res).split("\\.")[1]);
                //Se a parte decimal for maior que um inteiro de 16 bits, ele pegará apenas os 5 primeiros dígitos
                if (resultado2 > Controle.MAX_PALAVRA) {
                    String temp = "" + resultado2;
                    resultado2 = Integer.parseInt(temp.substring(0, 5));
                }
                Controle.clock();
                ui.ligar(UI.ULA);
                if (res == 0) {
                    estado = RS.ZERO;
                }
                Controle.clock();
            }
        }
    }

    /**
     * Realiza a operação e de acordo com os valores carregados de R1 e R2.
     */
    private void e() {
        resultado = entrada1 * entrada2;
        Controle.clock();
        ui.ligar(UI.ULA);
        if (resultado == 0) {
            estado = RS.ZERO;
        }
    }

    /**
     * Realiza a operaação ou de acordo com os valores carregados de R1 e R2.
     */
    private void ou() {
        resultado = entrada1 + entrada2;
        if(resultado > 1) {
            resultado = 1;
        }
        Controle.clock();
        ui.ligar(UI.ULA);
        if (resultado == 0) {
            estado = RS.ZERO;
        }
    }

    /**
     * Realiza a operação não de acordo com os valores carregados de R1.
     */
    private void nao() {
        ui.ligar(UI.ULA);
        Controle.clock();
        if (entrada1 == 0) {
            resultado = 1;
        } else {
            resultado = 0;
            estado = RS.ZERO;
        }
        Controle.clock();
        ui.ligar(UI.ULA);
    }
}