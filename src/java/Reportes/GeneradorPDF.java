/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Reportes;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.logging.Level;
import java.util.logging.Logger;


public class GeneradorPDF {
    public static void main(String[] args) {
        
        DecimalFormatSymbols simbolo=new DecimalFormatSymbols();
            simbolo.setDecimalSeparator('.');
            simbolo.setGroupingSeparator(',');
            DecimalFormat f = new DecimalFormat("000,000.00",simbolo);
            double n = 1234561235.679;
            System.out.println(" "+f.format(n));

//        GenerarPDF gp = new GenerarPDF();
//        gp.generarPDF_EstResul("C:\\Users\\BONIFACIO\\Desktop\\prueba\\LOGO CONTABLES.png",
//                System.getProperty("user.dir") + "\\Reportes\\ESTADO DE RESULTADOS.pdf");
//        
//        String ubicacionReporte = System.getProperty("user.dir") + "\\Reportes\\ESTADO DE RESULTADOS.pdf";
//        File fichero = new File(ubicacionReporte);
//        try {
//            Desktop.getDesktop().open(fichero);
//        } catch (IOException ex) {
//            Logger.getLogger(GeneradorPDF.class.getName()).log(Level.SEVERE, null, ex);
//        }
  
/*
        GenerarPDF gp = new GenerarPDF();
        gp.generarPDF_BalanceGeneral("C:\\Users\\BONIFACIO\\Desktop\\prueba\\LOGO CONTABLES.png",
                System.getProperty("user.dir") + "\\Reportes\\BALANCE GENERAL.pdf");
        
        String ubicacionReporte = System.getProperty("user.dir") + "\\Reportes\\BALANCE GENERAL.pdf";
        File fichero = new File(ubicacionReporte);
        try {
            Desktop.getDesktop().open(fichero);
        } catch (IOException ex) {
            Logger.getLogger(GeneradorPDF.class.getName()).log(Level.SEVERE, null, ex);
        }
*/
    }
    
//    public void generarReporte(String nombreArchivo) throws JRException  {
//
//        String ubicacionReporte;
//        File fichero = null;
//        Map param;
//        param = new HashMap();
//        try {
//            ubicacionReporte = System.getProperty("user.dir") + "\\src\\reportes\\" + nombreArchivo;
//            fichero = new File(ubicacionReporte);
//            if (fichero.exists() == true) {
//                JasperReport jasperReport = (JasperReport) JRLoader.loadObjectFromFile(ubicacionReporte);
//               
//                JasperPrint jasperPrint = JasperFillManager.fillReport(jasperReport, null, this.conexion.getConexion());
//                JasperViewer view = new JasperViewer(jasperPrint, false);
//                view.setVisible(true);
//            } else {
//                JOptionPane.showMessageDialog(null, "NO EXISTE EL ARCHIVO");
//            }
//        } catch (JRException | HeadlessException e) {
//            System.out.println("ERROR ------> "+e);
//            throw e;
//        }
//    }
}
