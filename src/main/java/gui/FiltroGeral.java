/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package gui;

import interfaces.FM;
import java.io.File;
import javax.swing.filechooser.FileNameExtensionFilter;

/**
 *
 * @author Natan Nascimento
 */
public class FiltroGeral extends javax.swing.filechooser.FileFilter {

    private final FileNameExtensionFilter filtro = new FileNameExtensionFilter(
            "Código-fonte (*" + FM.EXT_CODIGO + ") ou imagem de memória (*" + FM.EXT_MEMORIA + ")",
            FM.EXT_CODIGO.substring(1),
            FM.EXT_MEMORIA.substring(1));

    public boolean accept(File file) {
        return filtro.accept(file);
    }

    public String getDescription() {
        return filtro.getDescription();
    }
}
