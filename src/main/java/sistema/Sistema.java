/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sistema;

import interfaces.IS;
import interfaces.UI;

/**
 *
 * @author Natan Nascimento
 */
public class Sistema implements IS, Runnable {

    /**
     * Inicializa um novo objeto {@code RS}. Este será usado como o gerenciador
     * do sistema computacional.
     *
     * @param ui A interface de usuário, que será usada pela unidade de controle
     * para mostrar informações ao usuário do sistema. Deve implementar a
     * Interface UI.
     */
    public Sistema(UI ui) {
        this.ui = ui;
        construir();
    }

    /**
     * Método implementado de {@code Runnable} para suportar uso de Threads.
     * Executar operação no sistema. A operação inicial irá depender da operação
     * definida anteriormente através do método {@code definiOP(int op)}.
     */
    public void run() {
        if (op == IS.RESET) {
            parar();
            rst();
            op = 0;
        } else if (op == IS.CARREGAR) {
            parar();
            carregar();
            op = 0;
        } else {
            iniciar();
        }
    }
    private int dados[];
    private UI ui;
    private Barramento bus;
    private Controle controle;
    private Decodificador decod;
    private Memoria mem;
    private PC pc;
    private RS rs;
    private R1 r1;
    private R2 r2;
    private RT rt;
    private ULA ula;
    private UPG upg;
    private int op = 0;
    private int velocidade = 100;
    private boolean carregada = false;

    /**
     * Define os componentes do sistema comutacional para que seja possível se
     * cominicar entre si.
     */
    private void conectarComponentes() {
        controle.setBarramento(bus);
        controle.setDecodificador(decod);
        controle.setMemoria(mem);
        controle.setPC(pc);
        controle.setR1(r1);
        controle.setR2(r2);
        controle.setRS(rs);
        controle.setRT(rt);
        controle.setULA(ula);
        controle.setUPG(upg);
        decod.setBarramento(bus);
        decod.setControle(controle);
        upg.setControle(controle);
        ula.setControle(controle);
        ula.setR1(r1);
        ula.setR2(r2);
        ula.setRT(rt);
        ula.setRS(rs);
        mem.setBarramento(bus);
    }

    /**
     * Verifica se a memória está carregada.
     *
     * @return Booleano com o resultado da consulta.
     */
    public boolean carregada() {
        return carregada;
    }

    /**
     * Descobre se o sistema está funcionando.
     *
     * @return Booleano com o valor {@code true} se parado, e {@code false} se
     * funcionando.
     */
    public boolean parado() {
        return controle.parado();
    }

    /**
     * Inicia o processamento.
     */
    private void iniciar() {
        zerar();
        controle.iniciar();
    }

    /**
     * Define a operação a ser realizada ao chamar o método {@code run()}.
     *
     * @param op Valor inteiro da operação.
     */
    public void definirOP(int op) {
        this.op = op;
    }

    /**
     * Interrompe o processamento. Este método pode ser usado pela interface do
     * usuário para interromper o processamento no momento que desejar.
     */
    public void parar() {
        controle.parar();
        pc.definirContagem(0);
    }

    /**
     * Pausa o processamento. Este método pode ser usado pela interface do
     * usuário para interromper o processamento no momento que desejar, podendo
     * dar continuidade posteriormente.
     */
    public void pausar() {
        controle.pausar();
    }

    /**
     * Inicializar todos os objetos das unidades do processador.
     */
    private void construir() {
        bus = new Barramento();
        controle = new Controle(ui);
        controle.setClock(velocidade);
        decod = new Decodificador(ui);
        mem = new Memoria(ui);
        pc = new PC(ui);
        rs = new RS(ui);
        r1 = new R1(ui);
        r2 = new R2(ui);
        rt = new RT(ui);
        ula = new ULA(ui);
        upg = new UPG(ui);
        conectarComponentes();
    }

    /**
     * Inicializar todos os objetos das unidades do processador, com excessão da
     * memória, para que não haja perda dos dados. Este método pode ser usado ao
     * interromper o processamento.
     */
    private void zerar() {
        ui.zerar();
        bus = new Barramento();
        controle = new Controle(ui);
        decod = new Decodificador(ui);
        pc = new PC(ui);
        rs = new RS(ui);
        r1 = new R1(ui);
        r2 = new R2(ui);
        rt = new RT(ui);
        ula = new ULA(ui);
        upg = new UPG(ui);
        conectarComponentes();
    }

    /**
     * Reinicia todo o sistema, inicalizando todos os objetos das unidades do
     * processador.
     */
    private void rst() {
        construir();
        carregada = false;
        ui.startComponents();
    }

    /**
     * Define a velocidade de processamento. Este método é útil para definir uma
     * velocidade onde seja possível acompanhar toda a alteração de valores.
     *
     * @param velocidade A velocidade em Hz a ser definida.
     */
    public void setVelocidade(int velocidade) {
        if ((velocidade > 0) && (velocidade <= 10)) {
            this.velocidade = 1000 / velocidade;
        }
        if (controle != null) {
            controle.setClock(this.velocidade);
        }
    }

    /**
     * Retorna a velocidade de processamento do sistema.
     *
     * @return Inteiro com a velocidade em Hz.
     */
    public int getVelocidade() {
        return 1000 / velocidade;
    }

    /**
     * Carrega os dados armazenados no sistema, na memória. Os dados devem ser
     * carregados anteriormente através do método
     * {@code carregarMemória(int[] dados)}.
     */
    private void carregar() {
        int[] temp = new int[Memoria.QTD_PALAVRAS];
        for (int i = 0; i < dados.length; i++) {
            temp[i] = dados[i];
        }
        mem.carregar(temp);
        carregada = true;
    }

    /**
     * Carregar os dados no sistema para serem carregados posteriormente na
     * memória através do método {@code run()}, depois de definir esta operação
     * através do método {@code definirOP(int OP)}.
     *
     * @param dados Array com os dados a serem carredos.
     */
    public void carregarMemoria(int[] dados) {
        this.dados = dados;
    }

    /**
     * Converte um array de certo tamanho para um array com o tamanho da
     * memória.
     *
     * @param dado Array a ser convertido.
     * @return Array convertido do tamanho da memória.
     */
    public int[] toMemArray(int[] dado) {
        if (dado != null) {
            int[] retorno = new int[64];
            if (dado.length < 64) {
                for (int i = 0; i < dado.length; i++) {
                    retorno[i] = dado[i];
                }
                return retorno;
            } else {
                for (int i = 0; i < 64; i++) {
                    retorno[i] = dado[i];
                }
            }
            return retorno;
        }
        return null;
    }
}
