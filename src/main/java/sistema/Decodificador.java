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
public class Decodificador {
    
    /**
     * Inicializa um novo objeto {@code Decodificador}. Este será usado como decodificador do processador.
     * @param ui 
     *        A interface de usuário, que será usada pela unidade de controle para mostrar informações ao usuário do sistema. Deve implementar a Interface UI.
     */
    protected Decodificador(UI ui) {
        this.ui = ui;
    }

    private UI ui;
    
    private Controle controle;
    private Barramento bus;
    private int entradaDados;
    private int saida1;
    private int saida2;
    private int saida3;

    /**
     * Define o objeto instanciado de {@code Controle} a ser usado pelo decodificador.
     * @param controle 
     *        A uniade de controle a ser definida.
     */
    protected void setControle(Controle controle) {
        this.controle = controle;
    }

    /**
     * Define o objeto instanciado de {@code Barramento} a ser usado pelo decodificador.
     * @param barramento 
     *        O barramento a ser definido.
     */
    protected void setBarramento(Barramento barramento) {
        bus = barramento;
    }

    /**
     * Retorna os dados carregados do barramento sem fazer uma decodificação de instruções.
     * Este método pode ser usado quando for necessário carregar um valor (literal ou lógico) da memória.
     * @return Inteiro com o valor carregado do barramento.
     */
    protected int getEntradaDados() {
        ui.ligar(UI.DECOD);
        ui.mostrar(UI.DECOD_OUT, entradaDados);
        Controle.clock();
        return entradaDados;
    }

    /**
     * Carrega os dados do barramento e armazena no próprio decodificador.
     */
    protected void atualizarEntrada() {
        ui.ligar(UI.VIA_BU_DO);
        ui.ligar(UI.BUS);
        entradaDados = bus.getDados();
        ui.mostrar(UI.DECOD_IN, entradaDados);
        Controle.clock();
        ui.desligar(UI.BUS);
        ui.desligar(UI.VIA_BU_DO);
    }

    /**
     * Decodifica os dados carregados do barramento.
     * Esta operação também se responsabiliza por solicitar à unidade de controle que encaminhe os dados para suas respectivas unidades.
     */
    protected void decodificar() {
        ui.ligar(UI.DECOD);
        atualizarEntrada();
        String entrada = Integer.toString(entradaDados, 2);
        while (entrada.length() < 16){  
            entrada = "0" + entrada;
        }
        Controle.clock();
        ui.ligar(UI.DECOD);
        saida1 = Integer.parseInt(entrada.substring(0, 4), 2);
        saida2 = Integer.parseInt(entrada.substring(4, 10), 2);
        saida3 = Integer.parseInt(entrada.substring(10, 16), 2);
        Controle.clock();
        if ((saida1 >= ULA.INSTRUCAO_INICIAL) && (saida1 <= ULA.INSTRUCAO_FINAL)) {
            ui.mostrar(UI.DECOD_OUT, saida1);
            controle.transferir(saida1, Controle.ULA);
            Controle.clock();
            ui.mostrar(UI.DECOD_OUT, saida2);
            controle.transferirDado(saida2, Controle.R1);
            Controle.clock();
            ui.mostrar(UI.DECOD_OUT, saida3);
            controle.transferirDado(saida3, Controle.R2);
        } else {
            ui.mostrar(UI.DECOD_OUT, saida1);
            controle.transferir(saida1, Controle.UPG);
            Controle.clock();
            ui.mostrar(UI.DECOD_OUT, saida2);
            controle.transferir(saida2, Controle.UPG);
            Controle.clock();
            ui.mostrar(UI.DECOD_OUT, saida3);
            controle.transferir(saida3, Controle.UPG);
        }
        ui.desligar(UI.DECOD);
    }
}
