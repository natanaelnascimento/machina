/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package sistema;

import interfaces.UI;

/**
 *
 * @author Natan Nascimento Nascimento
 */
public class Controle {

    /**
     * Inicializa um novo objeto {@code Controle}. Este será usado como a
     * unidade de controle do processador.
     *
     * @param ui A interface de usuário, que será usada pela unidade de controle
     * para mostrar informações ao usuário do sistema. Deve implementar a
     * Interface UI.
     */
    protected Controle(UI ui) {
        this.ui = ui;
    }
    private UI ui;
    private Barramento bus;
    private Memoria mem;
    private Decodificador decod;
    private R1 r1;
    private R2 r2;
    private RS rs;
    private RT rt;
    private ULA ula;
    private PC pc;
    private UPG upg;
    private boolean parar;
    private boolean parado = true;
    ;
    private boolean pausar;
    private static int clock = 20;
    private int tempEntradaDado;
    private int unidade;
    /**
     * Endereço antes dos endereços dos regitradores (endereços internos)
     */
    protected static final int EAR = 65;
    /**
     * Valor máximo, em decimal, da palavra do processador
     */
    protected static final int MAX_PALAVRA = 65535;
    /**
     * Endereço interno da ULA
     */
    protected static final int ULA = 64;
    /**
     * Endereço interno da UPG
     */
    protected static final int UPG = 65;
    /**
     * Endereço interno do registrador R1
     */
    protected static final int R1 = 66;
    /**
     * Endereço interno do registrador R2
     */
    protected static final int R2 = 67;

    /**
     * Transfere o dado do endereço de origem (interno ou externo) para o
     * endereço de destino (interno ou externo).
     *
     * @param origem Endereço de onde serão carregados os dados.
     * @param destino Endereço para onde serão carregados os dados
     */
    protected void transferirDado(int origem, int destino) {
        ui.ligar(UI.CONTROLE);
        if ((origem > 0) && (origem < 64)) { //MEM
            ui.ligar(UI.VIA_CO_BU);
            ui.ligar(UI.BUS);
            bus.setEndereco(origem);
            bus.setSinal(0);
            clock();
            ui.desligar(UI.BUS);
            ui.desligar(UI.VIA_CO_BU);
            ui.ligar(UI.CONTROLE);
            mem.operar();
            ui.ligar(UI.VIA_DO_CO);
            decod.atualizarEntrada();
            ui.ligar(UI.VIA_DO_CO);
            tempEntradaDado = decod.getEntradaDados();
            ui.desligar(UI.VIA_DO_CO);
        } else {
            ui.ligar(UI.CONTROLE);
            switch (origem) {
                case R1: { //R1
                    ui.ligar(UI.VIA_CO_R1);
                    tempEntradaDado = r1.getValor();
                    ui.desligar(UI.VIA_CO_R1);
                    break;
                }
                case R2: { //R2
                    ui.ligar(UI.VIA_CO_R2);
                    tempEntradaDado = r2.getValor();
                    ui.desligar(UI.VIA_CO_R2);
                    break;
                }
            }
        }
        clock();
        ui.ligar(UI.CONTROLE);
        transferir(tempEntradaDado, destino);
    }

    /**
     * Pequena pausa no processamento para que haja a percepção dos dados sendo
     * processados. Este método deve ser utilizado em todas as unidades do
     * sistema que realizam algum tipo de processamento. Deve ser utilizado
     * todas as vezes que for necessário simular um ciclo de clock. A
     * temporização depende do valor definido através do método
     * {@code setClock(int hz)}.
     */
    protected static void clock() {
        try {
            Thread.sleep(clock);
        } catch (InterruptedException ex) {
        }
    }

    /**
     * Define a temporização do clock.
     *
     * @param hz A frequencia do clock.
     */
    protected void setClock(int hz) {
        clock = hz;
    }

    /**
     * Transferir o dado para o endereço, ambos passados como argumentos.
     *
     * @param dado Dado a ser transferido.
     * @param destino Endereço (interno ou externo) para onde o dado será
     * carregado.
     */
    protected void transferir(int dado, int destino) {
        ui.ligar(UI.CONTROLE);
        if ((destino > 0) && (destino < 64)) { //MEM
            ui.ligar(UI.BUS);
            bus.setEndereco(destino);
            bus.setDados(dado);
            bus.setSinal(1);
            clock();
            ui.desligar(UI.BUS);
            ui.ligar(UI.BUS);
            mem.operar();
        } else {
            ui.ligar(UI.CONTROLE);
            clock();
            switch (destino) {
                case R1: { //R1
                    ui.ligar(UI.VIA_CO_R1);
                    r1.setValor(dado);
                    ui.desligar(UI.VIA_CO_R1);
                    break;
                }
                case R2: { //R2
                    ui.ligar(UI.VIA_CO_R2);
                    r2.setValor(dado);
                    ui.desligar(UI.VIA_CO_R2);
                    break;
                }
                case ULA: { //ULA
                    ui.ligar(UI.VIA_CO_UL);
                    ula.setOperacao(dado);
                    unidade = ULA;
                    ui.desligar(UI.VIA_CO_UL);
                    break;
                }
                case UPG: {
                    ui.ligar(UI.VIA_CO_UP);
                    upg.entrar(dado);
                    unidade = UPG;
                    ui.desligar(UI.VIA_CO_UP);
                    break;
                }
            }
        }
    }

    /**
     * Realiza o processamento na unidade correspondente (ULA ou UPG) A unidade
     * será selecionada conforme a unidade selecionada através dos métodos
     * {@code transferir(int dado, int destino)} e
     * {@code transferirDado(int origem, int destino)}, que faz uso do anterior.
     */
    private void processar() {
        ui.ligar(UI.CONTROLE);
        switch (unidade) {
            case ULA: {
                ui.ligar(UI.VIA_CO_UL);
                ula.operar();
                ui.desligar(UI.VIA_CO_UL);
                break;
            }
            case UPG: {
                ui.ligar(UI.VIA_CO_UP);
                upg.operar();
                ui.desligar(UI.VIA_CO_UP);
                break;
            }
        }
    }

    /**
     * Define o valor do registrador R1. Este método pode ser usado pela ULA
     * para definir o valor do registrador R1 com os dados armazenados no
     * registrador específico de resultado RT.
     */
    protected void definirR1() {
        ui.ligar(UI.CONTROLE);
        ui.ligar(UI.VIA_RT_CO);
        int temp = rt.getValor();
        ui.desligar(UI.VIA_RT_CO);
        ui.ligar(UI.CONTROLE);
        Controle.clock();
        ui.ligar(UI.VIA_CO_R1);
        r1.setValor(temp);
        ui.desligar(UI.VIA_CO_R1);
    }

    /**
     * Define o valor do registrador R2. Este método pode ser usado pela ULA
     * para definir o valor do registrador R2 com os dados armazenados no
     * registrador específico de resultado RT.
     */
    protected void definirR2() {
        ui.ligar(UI.CONTROLE);
        ui.ligar(UI.VIA_RT_CO);
        int temp = rt.getValor();
        ui.desligar(UI.VIA_RT_CO);
        ui.ligar(UI.CONTROLE);
        Controle.clock();
        ui.ligar(UI.VIA_CO_R2);
        r2.setValor(temp);
        ui.desligar(UI.VIA_CO_R2);
    }

    /**
     * Definir a contagem do contador de programa. Este método pode ser usado
     * pela UPG para instruções de salto.
     *
     * @param contagem O valor inteiro da contagem a ser definida no contador de
     * programa.
     */
    protected void definirPC(int contagem) {
        ui.ligar(UI.CONTROLE);
        ui.ligar(UI.VIA_CO_PC);
        pc.definirContagem(contagem);
        ui.desligar(UI.VIA_CO_PC);
    }

    /**
     * Retorna o valor armazenado no registrador específico de estado.
     *
     * @return Inteiro com o valor de estado.
     */
    protected int valorRS() {
        ui.ligar(UI.CONTROLE);
        ui.ligar(UI.VIA_RS_CO);
        int result = rs.getValor();
        ui.desligar(UI.VIA_RS_CO);
        return result;
    }

    /**
     * Encerra o processamento em andamento. Este método pode ser usado pela UPG
     * para a instrução STOP, ou pela interface do usuário, para que este possa
     * interromper o processamento no momento que desejar. O processamento só
     * será encerrado após a instrução corrente acabar de ser processada.
     */
    protected void parar() {
        if (!parado) {
            ui.ligar(UI.CONTROLE);
            parar = true;
            clock();
            ui.desligarTudo();
            ui.selecionarMem(0);
            ui.parar();
            parado = true;
        }
    }
    /**
     * Descobre se o sistema está funcionando.
     * @return Booleano com o valor {@code true} se parado, e {@code false} se funcionando.
     */
    protected boolean parado() {
        return parado;
    }

    /**
     * Pausa o processamento em andamento. Esse método pode ser usado pela
     * interface do usuário para pausar o processamento no momento que desejar,
     * podendo dar continuidade posteriormente. O processamento só será pausado
     * após a instrução corrente acabar de ser processada.
     */
    protected void pausar() {
        if (!parado) {
            ui.ligar(UI.CONTROLE);
            pausar = true;
            clock();
        }
    }

    /**
     * Inicia o processamento geral do processador. Este método inclui operações
     * como definir o endereço no barramento e solicitar ao decodificador que
     * carregue os dados do barramento e encaminhe para suas respectivas
     * unidades.
     */
    protected void iniciar() {
        if (parado) {
            ui.ligar(UI.CONTROLE);
            parar = false;
            parado = false;
            pausar = false;
            while (!parar) {
                ui.ligar(UI.CONTROLE);
                ui.ligar(UI.VIA_CO_PC);
                int end = pc.getContagem();
                ui.desligar(UI.VIA_CO_PC);
                ui.ligar(UI.CONTROLE);
                ui.ligar(UI.VIA_CO_BU);
                ui.ligar(UI.BUS);
                bus.setSinal(Memoria.LEITURA);
                bus.setEndereco(end);
                Controle.clock();
                mem.operar();
                ui.desligar(UI.BUS);
                ui.desligar(UI.VIA_CO_BU);
                ui.ligar(UI.CONTROLE);
                ui.ligar(UI.VIA_DO_CO);
                decod.decodificar();
                ui.desligar(UI.VIA_DO_CO);
                processar();
                ui.ligar(UI.CONTROLE);
                ui.ligar(UI.VIA_CO_PC);
                if (parar) {
                    ui.desligarTudo();
                    ui.selecionarMem(0);
                    break;
                }
                if (pc.getContagem() < Memoria.QTD_PALAVRAS - 1) {
                    pc.incrementar();
                } else {
                    pc.zerar();
                }
                if (pausar) {
                    break;
                }
            }
        }
    }

    /**
     * Define o objeto instanciado de {@code Memoria} a ser usado pela unidade
     * de controle.
     *
     * @param memoria A memória a ser definida.
     */
    protected void setMemoria(Memoria memoria) {
        mem = memoria;
    }

    /**
     * Define o objeto instanciado de {@code Barramento} a ser usado pela
     * unidade de controle.
     *
     * @param barramento O barramento a ser definido.
     */
    protected void setBarramento(Barramento barramento) {
        bus = barramento;
    }

    /**
     * Define o objeto instanciado de {@code Decodificador} a ser usado pela
     * unidade de controle.
     *
     * @param decodificador O decodificador a ser definido.
     */
    protected void setDecodificador(Decodificador decodificador) {
        decod = decodificador;
    }

    /**
     * Define o objeto instanciado de {@code UPG} a ser usado pela unidade de
     * controle.
     *
     * @param upg A unidade de processamento geral a ser definida.
     */
    protected void setUPG(UPG upg) {
        this.upg = upg;
    }

    /**
     * Define o objeto instanciado de {@code PC} a ser usado pela unidade de
     * controle.
     *
     * @param pc O contador de programa a ser definido.
     */
    protected void setPC(PC pc) {
        this.pc = pc;
    }

    /**
     * Define o objeto instanciado de {@code ULA} a ser usado pela unidade de
     * controle.
     *
     * @param ula A unidade de lógica e aritimética a ser definida.
     */
    protected void setULA(ULA ula) {
        this.ula = ula;
    }

    /**
     * Define o objeto instanciado de {@code R1} a ser usado pela unidade de
     * controle.
     *
     * @param r1 O registrador R1 a ser definido.
     */
    protected void setR1(R1 r1) {
        this.r1 = r1;
    }

    /**
     * Define o objeto instanciado de {@code R2} a ser usado pela unidade de
     * controle.
     *
     * @param r2 O registrador R2 a ser definido.
     */
    protected void setR2(R2 r2) {
        this.r2 = r2;
    }

    /**
     * Define o objeto instanciado de {@code RS} a ser usado pela unidade de
     * controle.
     *
     * @param rs O registrador de estado a ser definido.
     */
    protected void setRS(RS rs) {
        this.rs = rs;
    }

    /**
     * Define o objeto instanciado de {@code RT} a ser usado pela unidade de
     * controle.
     *
     * @param rt O registrador de resultados da ULA a ser definido.
     */
    protected void setRT(RT rt) {
        this.rt = rt;
    }
}
