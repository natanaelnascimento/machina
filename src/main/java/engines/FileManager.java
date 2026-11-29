/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package engines;

import static engines.FileManager.NEW_LINE;
import interfaces.FM;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.Locale;

/**
 *
 * @author Natan Nascimento
 */
public class FileManager implements FM {

    private String arquivoCodigoAtual = "";
    private String arquivoMemoriaAtual = "";
    private String conteudoCodigo = "";
    private String conteudoMemoria = "";
    private String caminhoAtual;
    private String erro;
    private int tipo = OUTRO;

    public File getCaminhoAtual() {
        return new File(caminhoAtual);
    }

    public boolean carregarArquivo() {
        if (((tipo == CODIGO) && (arquivoCodigoAtual != null)) || ((tipo == MEMORIA) && (arquivoMemoriaAtual != null))) {
            String arq = "", cont = "";
            if (tipo == CODIGO) {
                arq = arquivoCodigoAtual;
            } else if (tipo == MEMORIA) {
                arq = arquivoMemoriaAtual;
            }
            try {
                FileReader arquivo = new FileReader(arq);
                BufferedReader leitor = new BufferedReader(arquivo);
                String linha = leitor.readLine();
                cont = "";
                while (linha != null) {
                    cont += NEW_LINE + linha;
                    linha = leitor.readLine();
                }
                cont = cont.replaceFirst(NEW_LINE, "");
            } catch (IOException e) {
                erro = "Erro ao carregar o arquivo.";
            }
            if (tipo == CODIGO) {
                conteudoCodigo = cont;
                return true;
            } else if (tipo == MEMORIA) {
                String[] temp = cont.split(NEW_LINE);
                for (int i = 0; i < temp.length; i++) {
                    String temp2 = temp[i];
                    if (temp2.length() == 16) {
                        for (int j = 0; j < 16; j++) {
                            if ((temp2.charAt(j) != '0') && (temp2.charAt(j) != '1')) {
                                erro = "Erro no arquivo de memória. Verifique a linha " + (i + 1) + " do código binário.\nGaranta que o arquivo possui apenas caracteres \"0\" e \"1\".";
                                return false;
                            }
                        }
                    } else {
                        erro = "Erro no arquivo de memória. Verifique a linha " + (i + 1) + " do código binário.\nGaranta que o arquivo possui apenas linhas com exatamente 16 caracteres.";
                        return false;
                    }
                }
                if (temp.length > 64) {
                    erro = "Memória esgotada! É possível carregar arquivos de até 64 instruções.";
                    return false;
                }
                conteudoMemoria = cont;
                return true;
            }
        }
        return false;
    }

    public boolean existe(String caminho) {
        try {
            FileReader arquivo = new FileReader(caminho);
            BufferedReader leitor = new BufferedReader(arquivo);
        } catch (IOException e) {
            return false;
        }
        return true;
    }

    public void salvarArquivo(int tipo) {
        if (((tipo == CODIGO) && (arquivoCodigoAtual != null)) || ((tipo == MEMORIA) && (arquivoMemoriaAtual != null))) {
            String arq = "", cont = "";
            if (tipo == CODIGO) {
                arq = arquivoCodigoAtual;
                cont = conteudoCodigo;
            } else if (tipo == MEMORIA) {
                arq = arquivoMemoriaAtual;
                cont = conteudoMemoria;
            }
            try {
                BufferedWriter saida = new BufferedWriter(new FileWriter(arq));
                saida.write(cont);
                saida.close();
                salvarCaminho();
            } catch (IOException e) {
            }
            carregarArquivo();
        }
    }

    public void setConteudoArquivo(String conteudo, int tipo) {
        if (conteudo != null) {
            if (tipo == CODIGO) {
                conteudoCodigo = conteudo;
            } else if (tipo == MEMORIA) {
                conteudoMemoria = conteudo;
            }
        }
    }

    public void resetCaminhoArquivo() {
        arquivoCodigoAtual = "";
        arquivoMemoriaAtual = "";
    }

    /** Retorna o caminho de um novo programa .vn, ou null para um nome inválido. */
    public static String caminhoParaSalvarCodigo(String caminho) {
        if (caminho == null || caminho.isEmpty()) {
            return null;
        }
        File arquivo = new File(caminho);
        if (arquivo.isDirectory()) {
            return null;
        }
        String nome = arquivo.getName().toLowerCase(Locale.ROOT);
        if (nome.endsWith(EXT_CODIGO)) {
            return caminho;
        }
        return nome.indexOf('.') < 0 ? caminho + EXT_CODIGO : null;
    }

    public boolean setArquivo(String caminho, int op) {
        if (caminho == null || caminho.isEmpty()) {
            return false;
        }

        int tipoArquivo = getTipo(caminho);
        if (op == SALVAR && tipoArquivo != MEMORIA) {
            caminho = caminhoParaSalvarCodigo(caminho);
            if (caminho == null) {
                erro = "Use a extensão " + EXT_CODIGO + " para salvar o código-fonte.";
                return false;
            }
            tipoArquivo = CODIGO;
        }
        if (tipoArquivo == OUTRO) {
            erro = "Este arquivo não é suportado!";
            return false;
        }

        File arquivo = new File(caminho).getAbsoluteFile();
        if (arquivo.isDirectory()) {
            erro = "Selecione um arquivo.";
            return false;
        }
        if (op == ABRIR && !arquivo.isFile()) {
            erro = "Este arquivo não foi encontrado!";
            return false;
        }

        if (tipoArquivo == CODIGO) {
            arquivoCodigoAtual = arquivo.getPath();
            arquivoMemoriaAtual = arquivoCodigoAtual.substring(0, arquivoCodigoAtual.lastIndexOf('.')) + EXT_MEMORIA;
        } else {
            arquivoMemoriaAtual = arquivo.getPath();
        }
        caminhoAtual = arquivo.getParent();
        tipo = tipoArquivo;
        return true;
    }

    public String getErro() {
        return erro;
    }

    public void reset() {
        arquivoCodigoAtual = "";
        arquivoMemoriaAtual = "";
        conteudoCodigo = "";
        conteudoMemoria = "";
        caminhoAtual = "";
    }

    public boolean disponivel(int tipo) {
        if (tipo == CODIGO) {
            return arquivoCodigoAtual.length() > 0;
        } else if (tipo == MEMORIA) {
            return arquivoMemoriaAtual.length() > 0;
        }
        return false;
    }

    public boolean caminhoCarregado() {
        return caminhoAtual != null;
    }

    public String getConteudoArquivoCodigo() {
        return conteudoCodigo;
    }

    public int[] getConteudoArquivoMemoria() {
        String[] temp = conteudoMemoria.split(NEW_LINE);
        int[] retorno = new int[temp.length];
        for (int i = 0; i < retorno.length; i++) {
            retorno[i] = Integer.parseInt(temp[i], 2);
        }
        return retorno;
    }

    public String carregarArquivoAbout(String nome) {
        InputStream arquivo = FileManager.class.getResourceAsStream("/about/" + nome + ".eif");
        if (arquivo == null) {
            return "Arquivo não encontrado...";
        }
        try (BufferedReader leitor = new BufferedReader(new InputStreamReader(arquivo, StandardCharsets.UTF_8))) {
            StringBuilder conteudo = new StringBuilder();
            String linha;
            while ((linha = leitor.readLine()) != null) {
                if (conteudo.length() > 0) {
                    conteudo.append(NEW_LINE);
                }
                conteudo.append(linha);
            }
            return conteudo.toString();
        } catch (IOException e) {
            return "Arquivo não encontrado...";
        }
    }

    private BufferedWriter abrirConfiguracaoParaEscrita(String nome) throws IOException {
        File pasta = new File("config");
        Files.createDirectories(pasta.toPath());
        return new BufferedWriter(new FileWriter(new File(pasta, nome)));
    }

    public void carregarCaminho() throws Exception {
        try {
            FileReader arquivo = new FileReader("config" + NEW_PATH + "cam.ecf");
            BufferedReader leitor = new BufferedReader(arquivo);
            String linha = leitor.readLine();
            if (linha != null) {
                File temp = new File(linha);
                if (temp.isDirectory()) {
                    caminhoAtual = linha;
                } else {
                    throw new Exception();
                }
            } else {
                caminhoAtual = "";
            }
        } catch (IOException e) {
            caminhoAtual = "";
        }
    }

    private void salvarCaminho() {
        try {
            BufferedWriter saida = abrirConfiguracaoParaEscrita("cam.ecf");
            saida.write(caminhoAtual);
            saida.close();
        } catch (IOException e) {
        }
    }

    public int carregarVelocidade() {
        int result;
        try {
            FileReader arquivo = new FileReader("config" + NEW_PATH + "vel.ecf");
            BufferedReader leitor = new BufferedReader(arquivo);
            String linha = leitor.readLine();
            if (linha != null) {
                result = Integer.parseInt(linha);
            } else {
                result = 0;
            }
        } catch (IOException e) {
            result = 0;
        }
        return result;
    }

    public void salvarVelocidade(int velocidade) {
        try {
            BufferedWriter saida = abrirConfiguracaoParaEscrita("vel.ecf");
            saida.write(velocidade + "");
            saida.close();
        } catch (IOException e) {
        }
    }

    public void resetConfig() {
        try {
            String vel = "config" + NEW_PATH + "vel.ecf";
            String cam = "config" + NEW_PATH + "cam.ecf";
            String err = "config" + NEW_PATH + "err.ecf";
            boolean rvel = false;
            boolean rcam = false;
            boolean rerr = false;
            if (existe(vel)) {
                try {
                    carregarVelocidade();
                } catch (Exception e) {
                    BufferedWriter saida = new BufferedWriter(new FileWriter(vel));
                    saida.write("");
                    saida.close();
                    rvel = true;
                }
            }
            if (existe(cam)) {
                try {
                    carregarCaminho();
                } catch (Exception e) {
                    BufferedWriter saida = new BufferedWriter(new FileWriter(cam));
                    saida.write("");
                    saida.close();
                    rcam = true;
                }
            }
            if (existe(err)) {
                try {
                    verErros();
                } catch (Exception e) {
                    rerr = true;
                }
            }
            salvarErros(rvel, rcam, rerr);
        } catch (IOException e) {
        }
    }

    public void resetError() {
        try {
            salvarErros(false, false, false);
        } catch (IOException ex) {
        }
    }

    private void salvarErros(boolean vel, boolean cam, boolean err) throws IOException {
        String temp = "";
        if (vel) {
            temp += NEW_LINE + "vel = true";
        } else {
            temp += NEW_LINE + "vel = false";
        }
        if (cam) {
            temp += NEW_LINE + "cam = true";
        } else {
            temp += NEW_LINE + "cam = false";
        }
        if (err) {
            temp += NEW_LINE + "err = true";
        } else {
            temp += NEW_LINE + "err = false";
        }
        temp = temp.replaceFirst(NEW_LINE, "");
        BufferedWriter saida = abrirConfiguracaoParaEscrita("err.ecf");
        saida.write(temp);
        saida.close();
    }

    public boolean verErros() throws Exception {
        try {
            String aerr = "config" + NEW_PATH + "err.ecf";
            if (existe(aerr)) {
                boolean rvel = false;
                boolean rcam = false;
                boolean rerr = false;
                FileReader arquivo = new FileReader(aerr);
                BufferedReader leitor = new BufferedReader(arquivo);
                String linha = leitor.readLine();
                String err = "";
                while (linha != null) {
                    err += NEW_LINE + linha;
                    linha = leitor.readLine();
                }
                if (err.length() > 0) {
                    err = err.replaceFirst(NEW_LINE, "");
                    String[] temp = err.split(NEW_LINE);
                    if (temp.length != 3) {
                        throw new Exception();
                    }
                    for (int i = 0; i < temp.length; i++) {
                        String[] temp2 = temp[i].split(" = ");
                        if (temp2.length != 2) {
                            throw new Exception();
                        }
                        switch (temp2[0]) {
                            case "vel": {
                                switch (temp2[1]) {
                                    case "true": {
                                        rvel = true;
                                        break;
                                    }
                                    case "false": {
                                        rvel = false;
                                        break;
                                    }
                                    default: {
                                        throw new Exception();
                                    }
                                }
                                break;
                            }
                            case "cam": {
                                switch (temp2[1]) {
                                    case "true": {
                                        rcam = true;
                                        break;
                                    }
                                    case "false": {
                                        rcam = false;
                                        break;
                                    }
                                    default: {
                                        throw new Exception();
                                    }
                                }
                                break;
                            }
                            case "err": {
                                switch (temp2[1]) {
                                    case "true": {
                                        rerr = true;
                                        break;
                                    }
                                    case "false": {
                                        rerr = false;
                                        break;
                                    }
                                    default: {
                                        throw new Exception();
                                    }
                                }
                                break;
                            }
                            default: {
                                throw new Exception();
                            }
                        }
                    }
                    if (rvel || rcam || rerr) {
                        return true;
                    }
                }
            } else {
                salvarErros(false, false, false);
            }
        } catch (IOException e) {
        }
        return false;
    }

    private int getTipo(String caminho) {
        String nome = caminho.toLowerCase(Locale.ROOT);
        if (nome.endsWith(EXT_CODIGO)) {
            return CODIGO;
        }
        if (nome.endsWith(EXT_MEMORIA)) {
            return MEMORIA;
        }
        return OUTRO;
    }

    public int getTipo() {
        return tipo;
    }
}