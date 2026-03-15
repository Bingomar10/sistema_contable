/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Reportes;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.logging.Level;
import java.util.logging.Logger;


public class GeneradorPDF1 {
    public static void main(String[] args) {
        
        GenerarPDF gp = new GenerarPDF();
//        gp.generarPDF_EstResul("C:\\Users\\BONIFACIO\\Desktop\\prueba\\LOGO CONTABLES.png",
//                "C:\\Users\\BONIFACIO\\Desktop\\prueba\\ESTADO DE RESULTADOS6.pdf",BigDecimal.valueOf(200000.00));
//        File file = new File("C:\\Users\\BONIFACIO\\Desktop\\prueba\\ESTADO DE RESULTADOS6.pdf");
        
        gp.generarPDF_BalanceGeneral("C:\\Users\\BONIFACIO\\Desktop\\prueba\\LOGO CONTABLES.png",
                "C:\\Users\\BONIFACIO\\Desktop\\prueba\\BALANCE GENERAL6.pdf");
        File file = new File("C:\\Users\\BONIFACIO\\Desktop\\prueba\\BALANCE GENERAL6.pdf");

        try {
            Desktop.getDesktop().open(file);
        } catch (IOException ex) {
            Logger.getLogger(GeneradorPDF1.class.getName()).log(Level.SEVERE, null, ex);
        }
        System.exit(0);
    }
}
