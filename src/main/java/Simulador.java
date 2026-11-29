/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */

/**
 *
 * @author Natan Nascimento
 */
public class Simulador {

    public static void main(String args[]) {
        Launcher launcher = new Launcher();
        if (args != null) {
            if (args.length == 1) {
                launcher.iniciar(args[0]);
                return;
            }
        }
        launcher.iniciar();
    }
}