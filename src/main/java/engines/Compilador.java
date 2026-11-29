/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package engines;

import interfaces.FM;
import interfaces.IC;
import java.util.ArrayList;

/**
 *
 * @author Natan Nascimento
 */
public class Compilador implements IC {

    private static final String iNOP = "nop";
    private static final String iADD = "add";
    private static final String iSUB = "sub";
    private static final String iMUL = "mul";
    private static final String iDIV = "div";
    private static final String iAND = "and";
    private static final String iOR = "or";
    private static final String iNOT = "not";
    private static final String iMOVE = "move";
    private static final String iMOVEM = "movem";
    private static final String iMOVERM = "moverm";
    private static final String iMOVEMR = "movemr";
    private static final String iJUMP = "jump";
    private static final String iJUMPZ = "jumpz";
    private static final String iSTOP = "stop";
    private static final String iR1 = "r1";
    private static final String iR2 = "r2";
    private static final String iTRUE = "true";
    private static final String iFALSE = "false";
    private static final String iBRANCO = "";
    private static final int NOP = 0;
    private static final int ADD = 1;
    private static final int SUB = 2;
    private static final int MUL = 3;
    private static final int DIV = 4;
    private static final int AND = 5;
    private static final int OR = 6;
    private static final int NOT = 7;
    private static final int MOVE = 8;
    private static final int MOVEM = 9;
    private static final int MOVERM = 10;
    private static final int MOVEMR = 11;
    private static final int JUMP = 12;
    private static final int JUMPZ = 13;
    private static final int STOP = 14;
    private static final int R1 = 1;
    private static final int R2 = 2;
    private static final int TRUE = 1;
    private static final int FALSE = 0;
    private static final int ENDERECO = -1;
    private static final int ENDERECO2 = -2;
    //---
    private static final int ENDERECO3 = -3;
    //---
    private int[] codigo;
    private ArrayList<String> binCodigo;
    private ArrayList<String> binCodigoVars;
    private ArrayList<int[]> preCodigo;
    private String[][] codigoInicial;
    private ArrayList<Integer> variaveis;
    private int cont_adicionais;
    private int[] adicionais;
    private boolean[] adicional_anterior;
    private String erro;
    private int tipoErro;

    public boolean definirCodigo(String codigo) {
        boolean sucesso = codigo != null;
        if (sucesso) {
            String teste = codigo.toLowerCase();
            sucesso = teste.replace(" ", "").replace(FileManager.NEW_LINE, "").length() > 2;
            if (sucesso) {
                String[] temp = codigo.split(FileManager.NEW_LINE);
                for (String temp2 : temp) {
                    temp2 = temp2.trim();
                }
                codigoInicial = new String[temp.length][3];
                for (int i = 0; i < codigoInicial.length; i++) {
                    codigoInicial[i] = temp[i].toLowerCase().split(" ");
                }
            }
        }
        if (!sucesso) {
            erro = "Não é possível compilar este código.\nNenhuma instrução foi encontrada!";
            tipoErro = IC.ARQUIVO;
            return false;
        }
        return true;
    }

    public boolean compilar() {
        binCodigo = new ArrayList();
        binCodigoVars = new ArrayList();
        preCodigo = new ArrayList();
        variaveis = new ArrayList();
        if (preparar()) {
            processarJumps();
            processarEnderecos();
            toBinCodigo();
            toBinCodigoVar();
            addVars();
            converter();
            return true;
        }
        return false;
    }

    public int[] getCodigo() {
        return codigo;
    }
    
    public String getCodigoBin() {
        String retorno = "";
        for (int i = 0; i < codigo.length; i++) {
            retorno += FM.NEW_LINE + toBin16(codigo[i]);
        }
        retorno = retorno.replaceFirst(FM.NEW_LINE, "");
        
        return retorno;
    }

    public String getErro() {
        return erro;
    }

    private void converter() {
        codigo = new int[binCodigo.size()];
        int i = 0;
        for (String temp2 : binCodigo) {
            codigo[i] = Integer.parseInt(temp2, 2);
            i++;
        }
    }

    private boolean preparar() {
        cont_adicionais = 0;
        adicionais = new int[codigoInicial.length];
        adicional_anterior = new boolean[codigoInicial.length];
        for (int i = 0; i < codigoInicial.length; i++) {
            String[] temp = codigoInicial[i];
            boolean sucesso = temp.length <= 3;
            boolean reg_arg1 = false;
            if (sucesso) {
                try {
                    switch (temp[0]) {
                        case iNOP: {
                            if (temp.length == 1) {
                                int[] temp2 = {NOP, 0, 0};
                                preCodigo.add(temp2);
                            } else {
                                sucesso = false;
                            }
                            break;
                        }
                        case iADD: {
                            int[] temp2 = {ADD, 0, 0};
                            try {
                                int temp3 = Integer.parseInt(temp[1]);
                                variaveis.add(temp3);
                                temp2[1] = ENDERECO;
                            } catch (Exception e) {
                                switch (temp[1]) {
                                    case iR1: {
                                        reg_arg1 = true;
                                        temp2[1] = ENDERECO2;
                                        int[] temp3 = {MOVERM, R1, ENDERECO2};
                                        preCodigo.add(temp3);
                                        cont_adicionais++;
                                        adicional_anterior[i] = true;
                                        break;
                                    }
                                    case iR2: {
                                        reg_arg1 = true;
                                        temp2[1] = ENDERECO2;
                                        int[] temp3 = {MOVERM, R2, ENDERECO2};
                                        preCodigo.add(temp3);
                                        cont_adicionais++;
                                        adicional_anterior[i] = true;
                                        break;
                                    }
                                    default: {
                                        sucesso = false;
                                        break;
                                    }
                                }
                            }
                            try {
                                int temp3 = Integer.parseInt(temp[2]);
                                variaveis.add(temp3);
                                temp2[2] = ENDERECO;
                            } catch (Exception e) {
                                switch (temp[2]) {
                                    case iR1: {
                                        int t_endereco;
                                        if(reg_arg1) {
                                            temp2[2] = ENDERECO3;
                                            t_endereco = ENDERECO3;
                                        } else {
                                            temp2[2] = ENDERECO2;
                                            t_endereco = ENDERECO2;
                                        }
                                        int[] temp3 = {MOVERM, R1, t_endereco};
                                        preCodigo.add(temp3);
                                        cont_adicionais++;
                                        adicional_anterior[i] = true;
                                        break;
                                    }
                                    case iR2: {
                                        int t_endereco;
                                        if(reg_arg1) {
                                            temp2[2] = ENDERECO3;
                                            t_endereco = ENDERECO3;
                                        } else {
                                            temp2[2] = ENDERECO2;
                                            t_endereco = ENDERECO2;
                                        }
                                        int[] temp3 = {MOVERM, R2, t_endereco};
                                        preCodigo.add(temp3);
                                        cont_adicionais++;
                                        adicional_anterior[i] = true;
                                        break;
                                    }
                                    default: {
                                        sucesso = false;
                                        break;
                                    }
                                }
                            }
                            preCodigo.add(temp2);
                            break;
                        }
                        case iSUB: {
                            int[] temp2 = {SUB, 0, 0};
                            try {
                                int temp3 = Integer.parseInt(temp[1]);
                                variaveis.add(temp3);
                                temp2[1] = ENDERECO;
                            } catch (Exception e) {
                                switch (temp[1]) {
                                    case iR1: {
                                        reg_arg1 = true;
                                        temp2[1] = ENDERECO2;
                                        int[] temp3 = {MOVERM, R1, ENDERECO2};
                                        preCodigo.add(temp3);
                                        cont_adicionais++;
                                        adicional_anterior[i] = true;
                                        break;
                                    }
                                    case iR2: {
                                        reg_arg1 = true;
                                        temp2[1] = ENDERECO2;
                                        int[] temp3 = {MOVERM, R2, ENDERECO2};
                                        preCodigo.add(temp3);
                                        cont_adicionais++;
                                        adicional_anterior[i] = true;
                                        break;
                                    }
                                    default: {
                                        sucesso = false;
                                        break;
                                    }
                                }
                            }
                            try {
                                int temp3 = Integer.parseInt(temp[2]);
                                variaveis.add(temp3);
                                temp2[2] = ENDERECO;
                            } catch (Exception e) {
                                switch (temp[2]) {
                                    case iR1: {
                                        int t_endereco;
                                        if(reg_arg1) {
                                            temp2[2] = ENDERECO3;
                                            t_endereco = ENDERECO3;
                                        } else {
                                            temp2[2] = ENDERECO2;
                                            t_endereco = ENDERECO2;
                                        }
                                        int[] temp3 = {MOVERM, R1, t_endereco};
                                        preCodigo.add(temp3);
                                        cont_adicionais++;
                                        adicional_anterior[i] = true;
                                        break;
                                    }
                                    case iR2: {
                                        int t_endereco;
                                        if(reg_arg1) {
                                            temp2[2] = ENDERECO3;
                                            t_endereco = ENDERECO3;
                                        } else {
                                            temp2[2] = ENDERECO2;
                                            t_endereco = ENDERECO2;
                                        }
                                        int[] temp3 = {MOVERM, R2, t_endereco};
                                        preCodigo.add(temp3);
                                        cont_adicionais++;
                                        adicional_anterior[i] = true;
                                        break;
                                    }
                                    default: {
                                        sucesso = false;
                                        break;
                                    }
                                }
                            }
                            preCodigo.add(temp2);
                            break;
                        }
                        case iMUL: {
                            int[] temp2 = {MUL, 0, 0};
                            try {
                                int temp3 = Integer.parseInt(temp[1]);
                                variaveis.add(temp3);
                                temp2[1] = ENDERECO;
                            } catch (Exception e) {
                                switch (temp[1]) {
                                    case iR1: {
                                        reg_arg1 = true;
                                        temp2[1] = ENDERECO2;
                                        int[] temp3 = {MOVERM, R1, ENDERECO2};
                                        preCodigo.add(temp3);
                                        cont_adicionais++;
                                        adicional_anterior[i] = true;
                                        break;
                                    }
                                    case iR2: {
                                        reg_arg1 = true;
                                        temp2[1] = ENDERECO2;
                                        int[] temp3 = {MOVERM, R2, ENDERECO2};
                                        preCodigo.add(temp3);
                                        cont_adicionais++;
                                        adicional_anterior[i] = true;
                                        break;
                                    }
                                    default: {
                                        sucesso = false;
                                        break;
                                    }
                                }
                            }
                            try {
                                int temp3 = Integer.parseInt(temp[2]);
                                variaveis.add(temp3);
                                temp2[2] = ENDERECO;
                            } catch (Exception e) {
                                switch (temp[2]) {
                                    case iR1: {
                                        int t_endereco;
                                        if(reg_arg1) {
                                            temp2[2] = ENDERECO3;
                                            t_endereco = ENDERECO3;
                                        } else {
                                            temp2[2] = ENDERECO2;
                                            t_endereco = ENDERECO2;
                                        }
                                        int[] temp3 = {MOVERM, R2, t_endereco};
                                        preCodigo.add(temp3);
                                        cont_adicionais++;
                                        adicional_anterior[i] = true;
                                        break;
                                    }
                                    case iR2: {
                                        int t_endereco;
                                        if(reg_arg1) {
                                            temp2[2] = ENDERECO3;
                                            t_endereco = ENDERECO3;
                                        } else {
                                            temp2[2] = ENDERECO2;
                                            t_endereco = ENDERECO2;
                                        }
                                        int[] temp3 = {MOVERM, R2, t_endereco};
                                        preCodigo.add(temp3);
                                        cont_adicionais++;
                                        adicional_anterior[i] = true;
                                        break;
                                    }
                                    default: {
                                        sucesso = false;
                                        break;
                                    }
                                }
                            }
                            preCodigo.add(temp2);
                            break;
                        }
                        case iDIV: {
                            int[] temp2 = {DIV, 0, 0};
                            try {
                                int temp3 = Integer.parseInt(temp[1]);
                                variaveis.add(temp3);
                                temp2[1] = ENDERECO;
                            } catch (Exception e) {
                                switch (temp[1]) {
                                    case iR1: {
                                        reg_arg1 = true;
                                        temp2[1] = ENDERECO2;
                                        int[] temp3 = {MOVERM, R1, ENDERECO2};
                                        preCodigo.add(temp3);
                                        cont_adicionais++;
                                        adicional_anterior[i] = true;
                                        break;
                                    }
                                    case iR2: {
                                        reg_arg1 = true;
                                        temp2[1] = ENDERECO2;
                                        int[] temp3 = {MOVERM, R2, ENDERECO2};
                                        preCodigo.add(temp3);
                                        cont_adicionais++;
                                        adicional_anterior[i] = true;
                                        break;
                                    }
                                    default: {
                                        sucesso = false;
                                        break;
                                    }
                                }
                            }
                            try {
                                int temp3 = Integer.parseInt(temp[2]);
                                variaveis.add(temp3);
                                temp2[2] = ENDERECO;
                            } catch (Exception e) {
                                switch (temp[2]) {
                                    case iR1: {
                                        int t_endereco;
                                        if(reg_arg1) {
                                            temp2[2] = ENDERECO3;
                                            t_endereco = ENDERECO3;
                                        } else {
                                            temp2[2] = ENDERECO2;
                                            t_endereco = ENDERECO2;
                                        }
                                        int[] temp3 = {MOVERM, R1, t_endereco};
                                        preCodigo.add(temp3);
                                        cont_adicionais++;
                                        adicional_anterior[i] = true;
                                        break;
                                    }
                                    case iR2: {
                                        int t_endereco;
                                        if(reg_arg1) {
                                            temp2[2] = ENDERECO3;
                                            t_endereco = ENDERECO3;
                                        } else {
                                            temp2[2] = ENDERECO2;
                                            t_endereco = ENDERECO2;
                                        }
                                        int[] temp3 = {MOVERM, R2, t_endereco};
                                        preCodigo.add(temp3);
                                        cont_adicionais++;
                                        adicional_anterior[i] = true;
                                        break;
                                    }
                                    default: {
                                        sucesso = false;
                                        break;
                                    }
                                }
                            }
                            preCodigo.add(temp2);
                            break;
                        }
                        case iAND: {
                            int[] temp2 = {AND, 0, 0};
                            switch (temp[1]) {
                                case iR1: {
                                    reg_arg1 = true;
                                    temp2[1] = ENDERECO2;
                                    int[] temp3 = {MOVERM, R1, ENDERECO2};
                                    preCodigo.add(temp3);
                                    cont_adicionais++;
                                    adicional_anterior[i] = true;
                                    break;
                                }
                                case iR2: {
                                    reg_arg1 = true;
                                    temp2[1] = ENDERECO2;
                                    int[] temp3 = {MOVERM, R2, ENDERECO2};
                                    preCodigo.add(temp3);
                                    cont_adicionais++;
                                    adicional_anterior[i] = true;
                                    break;
                                }
                                case iTRUE: {
                                    variaveis.add(TRUE);
                                    temp2[1] = ENDERECO;
                                    break;
                                }
                                case iFALSE: {
                                    variaveis.add(FALSE);
                                    temp2[1] = ENDERECO;
                                    break;
                                }
                                default: {
                                    sucesso = false;
                                    break;
                                }

                            }
                            switch (temp[2]) {
                                case iR1: {
                                    int t_endereco = 0;
                                        if(reg_arg1) {
                                            temp2[2] = ENDERECO3;
                                            t_endereco = ENDERECO3;
                                        } else {
                                            temp2[2] = ENDERECO2;
                                            t_endereco = ENDERECO2;
                                        }
                                    int[] temp3 = {MOVERM, R1, t_endereco};
                                    preCodigo.add(temp3);
                                    cont_adicionais++;
                                    adicional_anterior[i] = true;
                                    break;
                                }
                                case iR2: {
                                    int t_endereco = 0;
                                        if(reg_arg1) {
                                            temp2[2] = ENDERECO3;
                                            t_endereco = ENDERECO3;
                                        } else {
                                            temp2[2] = ENDERECO2;
                                            t_endereco = ENDERECO2;
                                        }
                                    int[] temp3 = {MOVERM, R2, t_endereco};
                                    preCodigo.add(temp3);
                                    cont_adicionais++;
                                    break;
                                }
                                case iTRUE: {
                                    variaveis.add(TRUE);
                                    temp2[2] = ENDERECO;
                                    break;
                                }
                                case iFALSE: {
                                    variaveis.add(FALSE);
                                    temp2[2] = ENDERECO;
                                    break;
                                }
                                default: {
                                    sucesso = false;
                                    break;
                                }
                            }
                            preCodigo.add(temp2);
                            break;
                        }
                        case iOR: {
                            int[] temp2 = {OR, 0, 0};
                            switch (temp[1]) {
                                case iR1: {
                                    reg_arg1 = true;
                                    temp2[1] = ENDERECO2;
                                    int[] temp3 = {MOVERM, R1, ENDERECO2};
                                    preCodigo.add(temp3);
                                    cont_adicionais++;
                                    adicional_anterior[i] = true;
                                    break;
                                }
                                case iR2: {
                                    reg_arg1 = true;
                                    temp2[1] = ENDERECO2;
                                    int[] temp3 = {MOVERM, R2, ENDERECO2};
                                    preCodigo.add(temp3);
                                    cont_adicionais++;
                                    adicional_anterior[i] = true;
                                    break;
                                }
                                case iTRUE: {
                                    variaveis.add(TRUE);
                                    temp2[1] = ENDERECO;
                                    break;
                                }
                                case iFALSE: {
                                    variaveis.add(FALSE);
                                    temp2[1] = ENDERECO;
                                    break;
                                }
                                default: {
                                    sucesso = false;
                                    break;
                                }
                            }
                            switch (temp[2]) {
                                case iR1: {
                                    int t_endereco = 0;
                                        if(reg_arg1) {
                                            temp2[2] = ENDERECO3;
                                            t_endereco = ENDERECO3;
                                        } else {
                                            temp2[2] = ENDERECO2;
                                            t_endereco = ENDERECO2;
                                        }
                                    int[] temp3 = {MOVERM, R2, t_endereco};
                                    preCodigo.add(temp3);
                                    cont_adicionais++;
                                    adicional_anterior[i] = true;
                                    break;
                                }
                                case iR2: {
                                    int t_endereco = 0;
                                        if(reg_arg1) {
                                            temp2[2] = ENDERECO3;
                                            t_endereco = ENDERECO3;
                                        } else {
                                            temp2[2] = ENDERECO2;
                                            t_endereco = ENDERECO2;
                                        }
                                    int[] temp3 = {MOVERM, R2, t_endereco};
                                    preCodigo.add(temp3);
                                    cont_adicionais++;
                                    adicional_anterior[i] = true;
                                    break;
                                }
                                case iTRUE: {
                                    variaveis.add(TRUE);
                                    temp2[2] = ENDERECO;
                                    break;
                                }
                                case iFALSE: {
                                    variaveis.add(FALSE);
                                    temp2[2] = ENDERECO;
                                    break;
                                }
                                default: {
                                    sucesso = false;
                                    break;
                                }
                            }
                            preCodigo.add(temp2);
                            break;
                        }
                        case iNOT: {
                            if (temp.length == 2) {
                                int[] temp2 = {NOT, 0, 0};
                                switch (temp[1]) {
                                    case iR1: {
                                        temp2[1] = ENDERECO2;
                                        int[] temp3 = {MOVERM, R1, ENDERECO2};
                                        preCodigo.add(temp3);
                                        cont_adicionais++;
                                        adicional_anterior[i] = true;
                                        break;
                                    }
                                    case iR2: {
                                        temp2[1] = ENDERECO2;
                                        int[] temp3 = {MOVERM, R2, ENDERECO2};
                                        preCodigo.add(temp3);
                                        cont_adicionais++;
                                        adicional_anterior[i] = true;
                                        break;
                                    }
                                    case iTRUE: {
                                        variaveis.add(TRUE);
                                        temp2[1] = ENDERECO;
                                        break;
                                    }
                                    case iFALSE: {
                                        variaveis.add(FALSE);
                                        temp2[1] = ENDERECO;
                                        break;
                                    }
                                    default: {
                                        sucesso = false;
                                        break;
                                    }
                                }
                                preCodigo.add(temp2);
                            } else {
                                sucesso = false;
                            }
                            break;
                        }
                        case iMOVE: {
                            int[] temp2 = {MOVE, 0, 0};
                            switch (temp[1]) {
                                case iR1: {
                                    temp2[1] = R1;
                                    break;
                                }
                                case iR2: {
                                    temp2[1] = R2;
                                    break;
                                }
                                default: {
                                    sucesso = false;
                                    break;
                                }
                            }
                            switch (temp[2]) {
                                case iR1: {
                                    temp2[2] = R1;
                                    break;
                                }
                                case iR2: {
                                    temp2[2] = R2;
                                    break;
                                }
                                default: {
                                    sucesso = false;
                                    break;
                                }
                            }
                            preCodigo.add(temp2);
                        }
                        case iMOVEM: {
                            int[] temp2 = {MOVEM, 0, 0};
                            try {
                                int temp3 = Integer.parseInt(temp[1]);
                                if ((temp3 >= 0) && (temp3 < 64)) {
                                    temp2[1] = temp3;
                                }
                                temp3 = Integer.parseInt(temp[2]);
                                if ((temp3 >= 0) && (temp3 < 64)) {
                                    temp2[1] = temp3;
                                }
                            } catch (Exception e) {
                                sucesso = false;
                            }
                            break;
                        }
                        case iMOVERM: {
                            int[] temp2 = {MOVERM, 0, 0};
                            switch (temp[1]) {
                                case iR1: {
                                    temp2[1] = R1;
                                    break;
                                }
                                case iR2: {
                                    temp2[1] = R2;
                                    break;
                                }
                                default: {
                                    sucesso = false;
                                    break;
                                }
                            }
                            try {
                                int temp3 = Integer.parseInt(temp[2]);
                                if ((temp3 >= 0) && (temp3 < 64)) {
                                    temp2[1] = temp3;
                                }
                            } catch (Exception e) {
                                sucesso = false;
                            }
                            preCodigo.add(temp2);
                            break;
                        }
                        case iMOVEMR: {
                            int[] temp2 = {MOVEMR, 0, 0};
                            try {
                                int temp3 = Integer.parseInt(temp[1]);
                                if ((temp3 >= 0) && (temp3 < 64)) {
                                    temp2[1] = temp3;
                                }
                            } catch (Exception e) {
                                sucesso = false;
                            }
                            switch (temp[2]) {
                                case iR1: {
                                    temp2[2] = R1;
                                    break;
                                }
                                case iR2: {
                                    temp2[2] = R2;
                                    break;
                                }
                                default: {
                                    sucesso = false;
                                    break;
                                }
                            }
                            preCodigo.add(temp2);
                            break;
                        }
                        case iJUMP: {
                            if (temp.length == 2) {
                                int[] temp2 = {JUMP, 0, 0};
                                try {
                                    int temp3 = Integer.parseInt(temp[1]);
                                    if ((temp3 >= 0) && (temp3 < 64)) {
                                        temp2[1] = temp3 - 1;
                                    }
                                } catch (Exception e) {
                                    sucesso = false;
                                }
                                preCodigo.add(temp2);
                            } else {
                                sucesso = false;
                            }
                            break;
                        }
                        case iJUMPZ: {
                            if (temp.length == 2) {
                                int[] temp2 = {JUMPZ, 0, 0};
                                try {
                                    int temp3 = Integer.parseInt(temp[1]);
                                    if ((temp3 >= 0) && (temp3 < 64)) {
                                        temp2[1] = temp3 - 1;
                                    }
                                } catch (Exception e) {
                                    sucesso = false;
                                }
                                preCodigo.add(temp2);
                            } else {
                                sucesso = false;
                            }
                            break;
                        }
                        case iSTOP: {
                            if (temp.length == 1) {
                                int[] temp2 = {STOP, 0, 0};
                                preCodigo.add(temp2);
                            } else {
                                sucesso = false;
                            }
                            break;
                        }
                        case iBRANCO: {
                            break;
                        }
                        default: {
                            sucesso = false;
                            break;
                        }
                    }
                    adicionais[i] = cont_adicionais;
                } catch (Exception e) {
                    sucesso = false;
                }
            }
            if (!sucesso) {
                erro = "Erro na sintaxe da instrução!\nConfira a linha " + (i + 1) + ".";
                tipoErro = IC.SINTAXE;
                return false;
            }
        }
        if (preCodigo.size() > 0) {
            int[] temp = {STOP, 0, 0};
            preCodigo.add(temp);
            return true;
        } else {
            erro = "Não é possível compilar este código.\nNenhuma instrução foi encontrada!";
            tipoErro = IC.ARQUIVO;
            return false;
        }
    }

    public int tipoErro() {
        return tipoErro;
    }

    private void processarJumps() {
        for (int i = 0; i < preCodigo.size(); i++) {
            if ((preCodigo.get(i)[0] == JUMP) || (preCodigo.get(i)[0] == JUMPZ)) {
                if (adicional_anterior[adicionais[preCodigo.get(i)[1]]]) {
                    preCodigo.get(i)[1] = preCodigo.get(i)[1] + adicionais[preCodigo.get(i)[1]] - 1;
                } else {
                    preCodigo.get(i)[1] = preCodigo.get(i)[1] + adicionais[preCodigo.get(i)[1]];
                }
            }
        }
    }

    private void processarEnderecos() {
        int i = 0;
        for (int k = 0; k < preCodigo.size(); k++) {
            for (int j = 0; j < preCodigo.get(k).length; j++) {
                if (preCodigo.get(k)[j] == ENDERECO) {
                    preCodigo.get(k)[j] = i + preCodigo.size();
                    i++;
                }
            }
        }
        for (int k = 0; k < preCodigo.size(); k++) {
            for (int l = 0; l < preCodigo.get(k).length; l++) {
                if (preCodigo.get(k)[l] == ENDERECO2) {
                    preCodigo.get(k)[l] = i + preCodigo.size();
                }
            }
        }
        for (int k = 0; k < preCodigo.size(); k++) {
            for (int l = 0; l < preCodigo.get(k).length; l++) {
                if (preCodigo.get(k)[l] == ENDERECO3) {
                    preCodigo.get(k)[l] = i + preCodigo.size() + 1;
                }
            }
        }
    }

    private void toBinCodigo() {
        for (int[] temp : preCodigo) {
            String ins = toBin4(temp[0]);
            String arg1 = toBin6(temp[1]);
            String arg2 = toBin6(temp[2]);
            String temp2 = ins + arg1 + arg2;
            binCodigo.add(temp2);
        }
    }

    private void toBinCodigoVar() {
        for (Integer temp : variaveis) {
            String temp2 = toBin16(temp);
            binCodigo.add(temp2);
        }
    }

    private void addVars() {
        for (String temp : binCodigoVars) {
            binCodigo.add(temp);
        }
    }
    
    public String toBin2(int num) {
        String result = Integer.toString(num, 2);
        while (result.length() < 2) {
            result = "0" + result;
        }
        return result;
    }

    public String toBin3(int num) {
        String result = Integer.toString(num, 2);
        while (result.length() < 3) {
            result = "0" + result;
        }
        return result;
    }

    public String toBin4(int num) {
        String result = Integer.toString(num, 2);
        while (result.length() < 4) {
            result = "0" + result;
        }
        return result;
    }

    public String toBin6(int num) {
        String result = Integer.toString(num, 2);
        while (result.length() < 6) {
            result = "0" + result;
        }
        return result;
    }

    public String toBin10(int num) {
        String result = Integer.toString(num, 2);
        while (result.length() < 10) {
            result = "0" + result;
        }
        return result;
    }

    public String toBin16(int num) {
        String result = Integer.toString(num, 2);
        boolean negativo = false;
        if (num < 0) {
            result = result.substring(1);
            negativo = true;
        }
        while (result.length() < 16) {
            result = "0" + result;
        }
        if (negativo) {
            result = "-" + result;
        }
        return result;
    }

    public String toHex2(int num) {
        String result = Integer.toString(num, 16);
        result = result.replace('a', 'A');
        result = result.replace('b', 'B');
        result = result.replace('c', 'C');
        result = result.replace('d', 'D');
        result = result.replace('e', 'E');
        result = result.replace('f', 'F');
        while (result.length() < 2) {
            result = "0" + result;
        }
        return result;
    }
}