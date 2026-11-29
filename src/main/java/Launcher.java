
import engines.Compilador;
import engines.FileManager;
import gui.GUI;
import gui.msg.Mensagem;
import interfaces.FM;
import sistema.Sistema;

/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
/**
 *
 * @author Natan
 */
public class Launcher {

    private FileManager fileManager;
    private Compilador compilador;
    private GUI gui;
    private Sistema sistema;

    
    public void iniciar() {
        iniciar(null);
    }
    
    public void iniciar(String file) {
        try {
            fileManager = new FileManager();
            fileManager.carregarCaminho();
            boolean sucesso = false;
            if(file != null) {
                sucesso = fileManager.setArquivo(file, FM.ABRIR);
                if(sucesso) {
                    sucesso = fileManager.carregarArquivo();
                }
                gui = new GUI(fileManager, true, sucesso);
            } else {
                gui = new GUI(fileManager, false, sucesso);
            }
            sistema = new Sistema(gui);
            int velocidade = fileManager.carregarVelocidade();
            if(velocidade > 0) {
                sistema.setVelocidade(velocidade);
            }
            gui.setIS(sistema);
            compilador = new Compilador();
            gui.setIC(compilador);
            if(fileManager.verErros()) {
                Mensagem.mostrarMensagem(gui.getJanela(), "O sistema do Von Neuman Visual Simulator encontrou um erro na última inicialização e foi encerrado.\nEncontramos algumas falhas nos arquivos de configuração, mas já tentamos resolvê-las.\nVerifique se o erro foi corrigido.", "Erro de inicialização!", Mensagem.INFORMATION, false);
                fileManager.resetError();
            }
            gui.start();
        } catch (Exception e) {
            Mensagem.mostrarMensagem(null, "Encontramos um erro ao tentar inicializar o aplicativo do Von Neuman Visual Simulator.\nO sistema será encerrado e nós tentaremos corrigir todas as falhas.\nAs preferências de velocidade de processamento e localização do último arquivo de código utilizado podem ser perdidas.\nReinicie o aplicativo e verifique se o erro foi corrigido.", "Erro interno!", Mensagem.ERRO, false);
            fileManager.resetConfig();
            System.exit(0);
        }
    }
}
