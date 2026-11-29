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
public class FiltroCodigo extends javax.swing.filechooser.FileFilter {

    private final FileNameExtensionFilter filtro = new FileNameExtensionFilter(
            "Código-fonte (*" + FM.EXT_CODIGO + ")",
            FM.EXT_CODIGO.substring(1));

    public boolean accept(File file) {
        return filtro.accept(file);
    }

    public String getDescription() {
        return filtro.getDescription();
    }
}
