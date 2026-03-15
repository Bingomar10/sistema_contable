/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Reportes;

import Entidades.Cuentas;
import Entidades.EstadoDeResultados;
import ModeloDao.DaoBalanceGeneral;
import ModeloDao.DaoDettransacciones;
import ModeloDao.DaoEstadoDeResultados;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.Image;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.Phrase;
import com.itextpdf.text.Rectangle;
import com.itextpdf.text.pdf.ColumnText;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import java.io.FileOutputStream;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;


public class GenerarPDF {

    private Font fuenteBold = new Font(Font.FontFamily.COURIER, 16, Font.BOLDITALIC);//tipo de letra
    private Font fuenteNormal = new Font(Font.FontFamily.COURIER, 12, Font.NORMAL);//tipo de letra
    private Font fuenteItalic = new Font(Font.FontFamily.COURIER, 10, Font.ITALIC);//tipo de letra
    private PdfPTable tabla;

    /**
     * ****ESTADO DE RESULTADOS*********
     */
    EstadoDeResultados estResul = new EstadoDeResultados(BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO,
            BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO,
            BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO,
            BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO,
            BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO, BigDecimal.ZERO);
    DaoEstadoDeResultados dER = new DaoEstadoDeResultados();

    /**
     * ****ESTADO DE RESULTADOS*********
     */
    public void generarPDF_EstResul(String rutaImagen, String salida, BigDecimal inveFin) {
        estResul = dER.llenarEstadoResult(estResul, inveFin);
        DecimalFormatSymbols simbolo = new DecimalFormatSymbols();
        simbolo.setDecimalSeparator('.');
        simbolo.setGroupingSeparator(',');
        DecimalFormat f = new DecimalFormat("###,##0.00", simbolo);
        try {
            tabla = new PdfPTable(3);//tabla con el numero de columnas
            float[] medidaCeldas = {80.5f, 30.5f, 30.5f}; //medidas de celda
            tabla.setWidths(medidaCeldas);
            tabla.getDefaultCell().setBorder(Integer.MIN_VALUE);//7
            tabla.getDefaultCell().setVerticalAlignment(0);
            tabla.setWidthPercentage(90f);//porcentaje de ancho que usara la tabla en la pag
            PdfPCell cel = new PdfPCell();

            Document document = new Document(PageSize.A4, 40, 40, 30, 30);//TAMAÑO DE PAG,MARGENES: IZQ,DER,ARRIBA,ABAJO
            PdfWriter writer = PdfWriter.getInstance(document, new FileOutputStream(salida));
            document.open();

            Calendar fecha = Calendar.getInstance();//obtener fecha actual
            Image imagen = Image.getInstance(rutaImagen);
            imagen.scaleAbsolute(70, 70);//tamaño imagen
//            imagen.setAlignment(Element.ALIGN_JUSTIFIED_ALL);
            imagen.setAlignment(Element.ALIGN_TOP);//alineacion de la imagen 
            imagen.setBorder(0);
            imagen.setSpacingAfter(0);//antes de la imagen
            imagen.setSpacingBefore(10);//despues de la imagen

            document.add(imagen);
            document.add(setTitulo("\tCONTABILIDAD SISTEMATIZADA SA DE CV  "));//agregado TITULO
            document.add(setNombreCuenta(" "));//agregado parrafo
            document.add(setTitulo("\t\tESTADO DE RESULTADOS"));//agregado ENCABEZADO
            document.add(getTitulo(" EXPRESADO EN DÓLARES DE LOS ESTADOS UNIDOS DE AMERICA "));
            document.add(getTitulo("\t\t\t\t DEL 1 DE ENERO AL 31 DE DICIEMBRE DE " + fecha.get(Calendar.YEAR) + ""));//agregado ENCABEZADO

            document.add(setNombreCuenta(" "));//agregado parrafo
            document.add(setNombreCuenta(" "));//agregado parrafo
            tabla.addCell(setNombreCuenta("(=) VENTAS: "));
            cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(estResul.getVentas().toString()))));
            agregarCel_1(cel);
            tabla.addCell(setNombreCuenta("(-) REBAJAS SOBRE VENTAS: "));
            cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(estResul.getRebVentas().toString()))));
            agregarCel_1(cel);
            tabla.addCell(setNombreCuenta("(-) DEVOLUCIONES SOBRE VENTAS: "));
            cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(estResul.getDevVentas().toString()))));
            agregarCel_1(cel);
            tabla.addCell(setNombreCuenta("(=) VENTAS NETAS: "));
            cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(estResul.getVentasNetas().toString()))));
            agregarCel_1(cel);
            tabla.addCell(setNombreCuenta("(-) COSTOS DE VENTAS: "));
            cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(estResul.getCostoVentas().toString()))));
            agregarCel_1(cel);
            tabla.addCell(setNombreCuenta("\t\t\t\t(=) COMPRAS: "));
            cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(estResul.getCompras().toString()))));
            agregarCell(cel);
            tabla.addCell(setNombreCuenta("\t\t\t\t(+) GASTOS SOBRE COMPRAS: "));
            cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(estResul.getGastoCompra().toString()))));
            agregarCell(cel);
            tabla.addCell(setNombreCuenta("\t\t\t\t(=) COMPRAS TOTALES: "));
            cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(estResul.getComprasTotal().toString()))));
            agregarCell(cel);
            tabla.addCell(setNombreCuenta("\t\t\t\t(-) REBAJAS SOBRE COMPRAS: "));
            cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(estResul.getRebCompra().toString()))));
            cel.setHorizontalAlignment(Element.ALIGN_RIGHT);
            agregarCell(cel);
            tabla.addCell(setNombreCuenta("\t\t\t\t(-) DEVOLUCIONES SOBRE COMPRAS: "));
            cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(estResul.getDevCompra().toString()))));
            agregarCell(cel);
            tabla.addCell(setNombreCuenta("\t\t\t\t(=) COMPRAS NETAS: "));
            cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(estResul.getComprasNetas().toString()))));
            agregarCell(cel);
            tabla.addCell(setNombreCuenta("\t\t\t\t(+) INVENTARIO INICIAL: "));
            cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(estResul.getInventInicial().toString()))));
            agregarCell(cel);
            tabla.addCell(setNombreCuenta("\t\t\t\t(=) MERCADERIA DISPONIBLE: "));
            cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(estResul.getMercDisponible().toString()))));
            agregarCell(cel);
            tabla.addCell(setNombreCuenta("\t\t\t\t(-) INVENTARIO FINAL: "));
            cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(estResul.getInventFinal().toString()))));
            agregarCell(cel);
            tabla.addCell(setNombreCuenta("(=) UTILIDAD BRUTA: "));
            cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(estResul.getUtilidadBruta().toString()))));
            agregarCel_1(cel);
            tabla.addCell(setNombreCuenta("(-) GASTOS DE OPERACION: "));
            cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(estResul.getGastoOperacion().toString()))));
            agregarCel_1(cel);
            tabla.addCell(setNombreCuenta("\t\t\t\t(+) GASTOS DE VENTAS: "));
            cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(estResul.getGastoVenta().toString()))));
            agregarCel_1(cel);
            tabla.addCell(setNombreCuenta("\t\t\t\t(+) GASTOS DE ADMINISTRACIÓN: "));
            cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(estResul.getGastoAdmon().toString()))));
            agregarCel_1(cel);
            tabla.addCell(setNombreCuenta("\t\t\t\t(+) GASTOS FINANCIEROS: "));
            cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(estResul.getGastoFinanciero().toString()))));
            agregarCel_1(cel);
            tabla.addCell(setNombreCuenta("(=) UTILIDAD DE OPERACION: "));
            cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(estResul.getUtilOperacion().toString()))));
            agregarCel_1(cel);
            tabla.addCell(setNombreCuenta("(+) OTROS INGRESOS: "));
            cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(estResul.getOtrosIngresos().toString()))));
            agregarCel_1(cel);
            tabla.addCell(setNombreCuenta("(-) OTROS GASTOS: "));
            cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(estResul.getOtrosGastos().toString()))));
            agregarCel_1(cel);
            tabla.addCell(setNombreCuenta("(=) UTILIDAD ANTES DEL IMPUESTO Y RESERVA: "));
            cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(estResul.getUtilAntImpReserv().toString()))));
            agregarCel_1(cel);
            tabla.addCell(setNombreCuenta("(-) RESERVA LEGAL 7%: "));
            cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(estResul.getReservaLegal().toString()))));
            agregarCel_1(cel);
            tabla.addCell(setNombreCuenta("(=) UTILIDAD ANTES DEL IMPUESTO: "));
            cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(estResul.getUtilAntImpuest().toString()))));
            agregarCel_1(cel);
            if (BigDecimal.valueOf(150000).compareTo(estResul.getVentas()) < 1) {
                tabla.addCell(setNombreCuenta("(-) IMPUESTO SOBRE LA RENTA 30%: "));
            } else {
                tabla.addCell(setNombreCuenta("(-) IMPUESTO SOBRE LA RENTA 25%: "));
            }

            cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(estResul.getImpRenta().toString()))));
            agregarCel_1(cel);
            tabla.addCell(setNombreCuenta("(=) UTILIDAD DEL EJERCICIO: "));
            cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(estResul.getUtilEjerc().toString()))));
            agregarCel_1(cel);
            tabla.addCell(cel);//agregando la clda a la tabla
            
            //pie de pagina
            ColumnText.showTextAligned(writer.getDirectContent(), Element.ALIGN_CENTER, new Phrase(setNombreCuenta(fecha())), 110, 30, 0);
            ColumnText.showTextAligned(writer.getDirectContent(), Element.ALIGN_CENTER, new Phrase(setNombreCuenta("Pag. " + document.getPageNumber()+1)), 520, 30, 0);
    
            document.add(tabla);//agregando la tabla al documento
            
            document.close();
        } catch (Exception e) {
        }
    }

    public void generarPDF_BalanceGeneral(String rutaImagen, String salida) {
        DecimalFormatSymbols simbolo = new DecimalFormatSymbols();
        simbolo.setDecimalSeparator('.');
        simbolo.setGroupingSeparator(',');
        DecimalFormat f = new DecimalFormat("###,##0.00", simbolo);
        try {
            tabla = new PdfPTable(3);//tabla con el numero de columnas
            float[] medidaCeldas = {80.5f, 30.5f, 30.5f}; //medidas de celda
            tabla.setWidths(medidaCeldas);
            tabla.getDefaultCell().setBorderColor(BaseColor.RED);
            tabla.getDefaultCell().setBorderColorTop(BaseColor.BLUE);
            tabla.getDefaultCell().setBorder(Integer.MIN_VALUE);//7
            tabla.getDefaultCell().setVerticalAlignment(0);
            tabla.setWidthPercentage(90f);//porcentaje de ancho que usara la tabla en la pag
            PdfPCell cel = new PdfPCell();

            BigDecimal actiCorr = new BigDecimal(BigInteger.ZERO);
            BigDecimal actiNoCorr = new BigDecimal(BigInteger.ZERO);
            BigDecimal acti = new BigDecimal(BigInteger.ZERO);
            BigDecimal pasiCorr = new BigDecimal(BigInteger.ZERO);
            BigDecimal pasiNoCorr = new BigDecimal(BigInteger.ZERO);
            BigDecimal pasi = new BigDecimal(BigInteger.ZERO);
            BigDecimal patri = new BigDecimal(BigInteger.ZERO);

            Document document = new Document(PageSize.A4, 40, 40, 30, 30);//TAMAÑO DE PAG,MARGENES: IZQ,DER,ARRIBA,ABAJO
            PdfWriter writer =  PdfWriter.getInstance(document, new FileOutputStream(salida));
            document.open();

            DaoBalanceGeneral dBG = new DaoBalanceGeneral();
            Calendar fecha = Calendar.getInstance();//obtener fecha actual
            Image imagen = Image.getInstance(rutaImagen);//creando el objeto imagen con su ruta
            imagen.scaleAbsolute(70, 70);//tamaño imagen
//            imagen.setAlignment(Element.ALIGN_JUSTIFIED_ALL);
            imagen.setAlignment(Element.ALIGN_TOP);//alineacion de la imagen 
            imagen.setBorder(0);//borde de la imagen
            imagen.setSpacingAfter(0);//espacios antes de la imagen
            imagen.setSpacingBefore(10);//espacios despues de la imagen

            document.add(imagen);//agregando la imagen al documento
            document.add(setTitulo("\tCONTABILIDAD SISTEMATIZADA  SA DE CV  "));//agregado TITULO
            document.add(setNombreCuenta(" "));//agregado parrafo
            document.add(setTitulo("\t\tBALANCE GENERAL "));//agregado ENCABEZADO
            document.add(getTitulo(" EXPRESADO EN DÓLARES DE LOS ESTADOS UNIDOS DE AMERICA "));
            document.add(getTitulo(" \t\t\t\t AL 31 DE DICIEMBRE DE " + fecha.get(Calendar.YEAR) + ""));//agregado ENCABEZADO

            /* CALCULOS */
            //FOR ACTIVO CORRIENTE
            ArrayList<Cuentas> listActiCorr = dBG.obteCuenActiCorr();//lista de activo corriente
            for (Cuentas c : listActiCorr) {
                actiCorr = actiCorr.add(dBG.obtCuentDeudor(c.getCuenta()));
            }
            //FOR CUENTAS R ACTIVO CORRIENTE
            ArrayList<Cuentas> list_R_ActiCorr = dBG.obteCuenRActiCorr();//lista cuente R activo corriente
            for (Cuentas c : list_R_ActiCorr) {
                actiCorr = actiCorr.subtract(dBG.obtCuentAcreedor(c.getCuenta()));
            }

            //FOR ACTIVO NO CORRIENTE
            ArrayList<Cuentas> listActiNoCorr = dBG.obteCuenActiNoCorr();//lista de activo no corriente
            for (Cuentas c : listActiNoCorr) {
                actiNoCorr = actiNoCorr.add(dBG.obtCuentDeudor(c.getCuenta()));
            }
            //FOR CUENTAS R ACTIVO NO CORRIENTE
            ArrayList<Cuentas> list_R_ActiNoCorr = dBG.obteCuenRActiNoCorr();//lista de cuenta R activo no corriente
            for (Cuentas c : list_R_ActiNoCorr) {
                actiNoCorr = actiNoCorr.subtract(dBG.obtCuentAcreedor(c.getCuenta()));//se le resta a los activos no corr
            }

            acti = actiCorr.add(actiNoCorr);

            
            //FOR PASIVO CORRIENTE
            ArrayList<Cuentas> listPasiCorr = dBG.obteCuentPasivoCorr();//lista de pasivo corriente
            for (Cuentas pC : listPasiCorr) {
                pasiCorr = pasiCorr.add(dBG.obtCuentAcreedor(pC.getCuenta()));
            }
            //FOR CUENTAS R PASIVO CORRIENTE
            ArrayList<Cuentas> list_R_PasiCorr = dBG.obteCuenRPasiCorr();//lista de cuenta R pasivo corriente
            for (Cuentas c : list_R_PasiCorr) {
                pasiCorr = pasiCorr.subtract(dBG.obtCuentDeudor(c.getCuenta()));//se le resta a los pasivos corr
            }

            //FOR PASIVO NO CORREINTE
            ArrayList<Cuentas> listPasiNoCorr = dBG.obteCuentPasivoNoCorr();//lista de pasivo no corriente
            for (Cuentas pNC : listPasiNoCorr) {
                pasiNoCorr = pasiNoCorr.add(dBG.obtCuentAcreedor(pNC.getCuenta()));
            }
            //FOR CUENTAS R PASIVO NO CORRIENTE
            ArrayList<Cuentas> list_R_PasiNoCorr = dBG.obteCuenRPasiNoCorr();//lista de cuenta R pasivo no corriente
            for (Cuentas c : list_R_PasiNoCorr) {
                pasiCorr = pasiCorr.subtract(dBG.obtCuentDeudor(c.getCuenta()));//se le resta a los pasivos no corr
            }

            pasi = pasiCorr.add(pasiNoCorr);

            //FOR CUENTAS DE PATRIMONIO
            ArrayList<Cuentas> listPatr = dBG.obteCuentPatrimonio();//lista de patrimonio
            for (Cuentas c : listPatr) {
                patri = patri.add(dBG.obtCuentAcreedor(c.getCuenta()));
            }

            document.add(setNombreCuenta(" "));//agregado parrafo
            document.add(setNombreCuenta(" "));//agregado parrafo
            tabla.addCell(setNombreCuenta(" ACTIVO: "));
            cel = new PdfPCell(cuentPrinc(f.format(Double.valueOf(acti.toString()))));
            agregarCel_1(cel);
            tabla.addCell(setNombreCuenta("\t ACTIVO CORRIENTE: "));
            cel = new PdfPCell(cuentPrinc(f.format(Double.valueOf(actiCorr.toString())) + "\t"));
            agregarCell(cel);
            //FOR PARA LOS ACTIVOS CORRIENTES
            for (Cuentas c : listActiCorr) {
                if (BigDecimal.ZERO.compareTo(dBG.obtCuentDeudor(c.getCuenta())) < 0) {
                    tabla.addCell(setNombreCuenta("\t \t \t " + c.getNombre() + ": "));
                    cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(dBG.obtCuentDeudor(c.getCuenta()).toString()))));
                    agregarCell(cel);
                }
            }
            //FOR CUENTAS R ACTIVO CORRIENTE
            for (Cuentas c : list_R_ActiCorr) {
                if (BigDecimal.ZERO.compareTo(dBG.obtCuentAcreedor(c.getCuenta())) < 0) {
                    tabla.addCell(setNombreCuenta("\t \t \t " + c.getNombre() + ": "));
                    cel = new PdfPCell(setCantidadCuenta("(-)" + f.format(Double.valueOf(dBG.obtCuentAcreedor(c.getCuenta()).toString()))));
                    agregarCell(cel);
                }
            }

            tabla.addCell(setNombreCuenta("\t ACTIVO NO CORRIENTE: "));
            cel = new PdfPCell(cuentPrinc(f.format(Double.valueOf(actiNoCorr.toString()))));
            agregarCell(cel);
            //FOR PARA LOS ACTIVOS NO CORRIENTES
            for (Cuentas c : listActiNoCorr) {
                if (BigDecimal.ZERO.compareTo(dBG.obtCuentDeudor(c.getCuenta())) < 0) {
                    tabla.addCell(setNombreCuenta("\t \t \t " + c.getNombre() + ": "));
                    cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(dBG.obtCuentDeudor(c.getCuenta()).toString()))));
                    agregarCell(cel);
                }
            }
            //FOR CUENTAS R ACTIVO NO CORRIENTE
            for (Cuentas c : list_R_ActiNoCorr) {
                if (BigDecimal.ZERO.compareTo(dBG.obtCuentAcreedor(c.getCuenta())) < 0) {
                    tabla.addCell(setNombreCuenta("\t \t \t " + c.getNombre() + ": "));
                    cel = new PdfPCell(setCantidadCuenta("(-)" + f.format(Double.valueOf(dBG.obtCuentAcreedor(c.getCuenta()).toString()))));
                    agregarCell(cel);
                }
            }

            tabla.addCell(setNombreCuenta(" PASIVO: "));
            cel = new PdfPCell(cuentPrinc(f.format(Double.valueOf(pasi.toString()))));
            agregarCel_1(cel);
            tabla.addCell(setNombreCuenta("\t PASIVO CORRIENTE: "));
            cel = new PdfPCell(cuentPrinc(f.format(Double.valueOf(pasiCorr.toString()))));
            agregarCell(cel);
            //FOR PASIVO CORRIENTE
            for (Cuentas pC : listPasiCorr) {
                if (BigDecimal.ZERO.compareTo(dBG.obtCuentAcreedor(pC.getCuenta())) < 0) {
                    tabla.addCell(setNombreCuenta("\t \t \t " + pC.getNombre() + ": "));
                    cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(dBG.obtCuentAcreedor(pC.getCuenta()).toString()))));
                    agregarCell(cel);
                }
            }
            //FOR CUENTAS R PASIVO CORRIENTE
            for (Cuentas c : list_R_PasiCorr) {
                if (BigDecimal.ZERO.compareTo(dBG.obtCuentDeudor(c.getCuenta())) < 0) {
                    tabla.addCell(setNombreCuenta("\t \t \t " + c.getNombre() + ": "));
                    cel = new PdfPCell(setCantidadCuenta("(-)" + f.format(Double.valueOf(dBG.obtCuentDeudor(c.getCuenta()).toString()))));
                    agregarCell(cel);
                }
            }

            tabla.addCell(setNombreCuenta("\t PASIVO NO CORRIENTE: "));
            cel = new PdfPCell(cuentPrinc(f.format(Double.valueOf(pasiNoCorr.toString()))));
            agregarCell(cel);
            //FOR PASIVO NO CORREINTE
            for (Cuentas c : listPasiNoCorr) {
                if (BigDecimal.ZERO.compareTo(dBG.obtCuentAcreedor(c.getCuenta())) < 0) {
                    tabla.addCell(setNombreCuenta("\t \t \t " + c.getNombre() + ": "));
                    cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(dBG.obtCuentAcreedor(c.getCuenta()).toString()))));
                    agregarCell(cel);
                }
            }
            //FOR CUENTAS R PASIVO NO CORRIENTE
            for (Cuentas c : list_R_PasiNoCorr) {
                if (BigDecimal.ZERO.compareTo(dBG.obtCuentDeudor(c.getCuenta())) < 0) {
                    tabla.addCell(setNombreCuenta("\t \t \t " + c.getNombre() + ": "));
                    cel = new PdfPCell(setCantidadCuenta("(-)" + f.format(Double.valueOf(dBG.obtCuentDeudor(c.getCuenta()).toString()))));
                    agregarCell(cel);
                }
            }

            tabla.addCell(setNombreCuenta("PATRIMONIO: "));
            cel = new PdfPCell(cuentPrinc(f.format(Double.valueOf(patri.toString()))));
            agregarCel_1(cel);
            //FOR CUENTAS DE PATRIMONIO
            for (Cuentas c : listPatr) {
                if (BigDecimal.ZERO.compareTo(dBG.obtCuentAcreedor(c.getCuenta())) < 0) {
                    tabla.addCell(setNombreCuenta("\t \t \t " + c.getNombre() + ": "));
                    cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(dBG.obtCuentAcreedor(c.getCuenta()).toString()))));
                    agregarCell(cel);
                }
            }
            
            tabla.addCell(cel);//agregando la clda a la tabla
            
            //pie de pagina
            ColumnText.showTextAligned(writer.getDirectContent(), Element.ALIGN_CENTER, new Phrase(setNombreCuenta(fecha())), 110, 30, 0);
            ColumnText.showTextAligned(writer.getDirectContent(), Element.ALIGN_CENTER, new Phrase(setNombreCuenta("Pag. " + document.getPageNumber()+1)), 520, 30, 0);
    
            System.out.println(tabla.getFooterRows());
            document.add(tabla);//agregando la tabla al documento

            acti = actiCorr.add(actiNoCorr);
            pasi = pasiCorr.add(pasiNoCorr);
            document.add(setNombreCuenta(" "));//agregado parrafo
            document.add(setNombreCuenta(" "));//agregado parrafo
            document.add(setNombreCuenta(" "));//agregado parrafo
            if (acti.equals(pasi.add(patri))) {
                document.add(setNombreCuenta(" \t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t ACTIVOS = PASIVOS + PATRIMONIO "));
            }
//            document.newPage();//salto de linea
            document.close();
        } catch (Exception e) {
        }
    }
    
    public void generarPDF_Balanza(String rutaImagen, String salida) {
        DecimalFormatSymbols simbolo = new DecimalFormatSymbols();
        simbolo.setDecimalSeparator('.');
        simbolo.setGroupingSeparator(',');
        DecimalFormat f = new DecimalFormat("###,##0.00", simbolo);
        try {
            tabla = new PdfPTable(3);//tabla con el numero de columnas
            float[] medidaCeldas = {80.5f, 40.5f, 40.5f}; //medidas de celda
            tabla.setWidths(medidaCeldas);
            tabla.getDefaultCell().setBorderColor(BaseColor.RED);
            tabla.getDefaultCell().setBorderColorTop(BaseColor.BLUE);
            tabla.getDefaultCell().setBorder(Integer.MIN_VALUE);//7
            tabla.getDefaultCell().setVerticalAlignment(0);
            tabla.setWidthPercentage(95f);//porcentaje de ancho que usara la tabla en la pag
            PdfPCell cel = new PdfPCell();

            DaoDettransacciones daoDet = new DaoDettransacciones();
            List<Cuentas> lstDeud = daoDet.lstaCuenDeud();
            List<Cuentas> lstRDeud = daoDet.lstaCuenRDeud();
            List<Cuentas> lstAcre = daoDet.lstaCuentAcreed();
            List<Cuentas> lstRAcre = daoDet.lstaCuentRAcreed();
            BigDecimal totalD = BigDecimal.ZERO;
            BigDecimal totalA = BigDecimal.ZERO;
        

            Document document = new Document(PageSize.A4, 40, 40, 30, 30);//TAMAÑO DE PAG,MARGENES: IZQ,DER,ARRIBA,ABAJO
            PdfWriter writer =  PdfWriter.getInstance(document, new FileOutputStream(salida));
            document.open();

            DaoBalanceGeneral dBG = new DaoBalanceGeneral();
            Calendar fecha = Calendar.getInstance();//obtener fecha actual
            Image imagen = Image.getInstance(rutaImagen);//creando el objeto imagen con su ruta
            imagen.scaleAbsolute(70, 70);//tamaño imagen
//            imagen.setAlignment(Element.ALIGN_JUSTIFIED_ALL);
            imagen.setAlignment(Element.ALIGN_TOP);//alineacion de la imagen 
            imagen.setBorder(0);//borde de la imagen
            imagen.setSpacingAfter(0);//espacios antes de la imagen
            imagen.setSpacingBefore(10);//espacios despues de la imagen

            document.add(imagen);//agregando la imagen al documento
            document.add(setTitulo("\t CONTABILIDAD SISTEMATIZADA SA DE CV  "));//agregado TITULO
            document.add(setNombreCuenta(" "));//agregado parrafo
            document.add(setTitulo("\t\tBALANZA DE COMPROBACION DE SALDOS "));//agregado ENCABEZADO
            document.add(getTitulo(" EXPRESADO EN DÓLARES DE LOS ESTADOS UNIDOS DE AMERICA "));
//            document.add(getTitulo(" \t\t\t\t AL 31 DE DICIEMBRE DE " + fecha.get(Calendar.YEAR) + ""));//agregado ENCABEZADO

            document.add(setNombreCuenta(" "));//agregado parrafo
            document.add(setNombreCuenta(" "));//agregado parrafo
            
            //FOR PARA LAS CUENTAS DEUDORAS -> SALDO DEUDOR
            for (Cuentas d : lstDeud) {
                if (BigDecimal.ZERO.compareTo(dBG.obtCuentDeudor(d.getCuenta())) < 0) {
                    totalD = totalD.add(dBG.obtCuentDeudor(d.getCuenta()));
                    tabla.addCell(setNombreCuenta(d.getNombre() + ": "));
                    cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(dBG.obtCuentDeudor(d.getCuenta()).toString()))));
                    agregarCell(cel);
                }
            }
            //FOR CUENTAS R ACREEDORAS -> SALDO DEUDOR
            for (Cuentas aR : lstRAcre) {
                if (BigDecimal.ZERO.compareTo(dBG.obtCuentDeudor(aR.getCuenta())) < 0) {
                    totalD = totalD.add(dBG.obtCuentDeudor(aR.getCuenta()));
                    tabla.addCell(setNombreCuenta(aR.getNombre() + ": "));
                    cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(dBG.obtCuentDeudor(aR.getCuenta()).toString()))));
                    agregarCell(cel);
                }
            }
            
            //FOR CUENTAS ACREEDORAS -> SALDO ACREEDOR
            for (Cuentas a : lstAcre) {
                if (BigDecimal.ZERO.compareTo(dBG.obtCuentAcreedor(a.getCuenta())) < 0) {
                    totalA = totalA.add(dBG.obtCuentAcreedor(a.getCuenta()));
                    tabla.addCell(setNombreCuenta("\t" + a.getNombre() + ": "));
                    cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(dBG.obtCuentAcreedor(a.getCuenta()).toString()))));
                    agregarCel_1(cel);
                }
            }
            //FOR CUENTAS R DEUDOR -> SALDO ACREEDOR
            for (Cuentas dR : lstRDeud) {
                if (BigDecimal.ZERO.compareTo(dBG.obtCuentAcreedor(dR.getCuenta())) < 0) {
                    totalA = totalA.add(dBG.obtCuentAcreedor(dR.getCuenta()));
                    tabla.addCell(setNombreCuenta("\t" + dR.getNombre() + ": "));
                    cel = new PdfPCell(setCantidadCuenta(f.format(Double.valueOf(dBG.obtCuentAcreedor(dR.getCuenta()).toString()))));
                    agregarCel_1(cel);
                }
            }
            
            tabla.addCell(setNombreCuenta(""));
            cel = new PdfPCell();
            agregarCell(cel);
            tabla.addCell(setNombreCuenta(""));
            cel = new PdfPCell();
            agregarCell(cel);tabla.addCell(setNombreCuenta(""));
            cel = new PdfPCell();
            agregarCell(cel);
            tabla.addCell(setNombreCuenta(""));
            cel = new PdfPCell();
            agregarCell(cel);
            
            tabla.addCell(setNombreCuenta("\t\t\t\t TOTAL: "));
            cel = new PdfPCell(setNombreCuenta(f.format(Double.valueOf(totalD.toString()))));
            cel.setBorder(Rectangle.NO_BORDER);
            cel.setHorizontalAlignment(Element.ALIGN_RIGHT);
            tabla.addCell(cel);
            
            cel = new PdfPCell(setNombreCuenta(f.format(Double.valueOf(totalA.toString()))));
            cel.setBorder(Rectangle.NO_BORDER);
            cel.setHorizontalAlignment(Element.ALIGN_RIGHT);
            tabla.addCell(cel);
            
            document.add(tabla);//agregando la tabla al documento            

            document.add(setNombreCuenta(" "));
            document.add(setNombreCuenta(" "));
            if (totalD.equals(totalA)) {
                document.add(setNombreCuenta("\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t\t   DEUDORAS   =   ACREEDORAS "));
            }
            
            //pie de pagina
            ColumnText.showTextAligned(writer.getDirectContent(), Element.ALIGN_CENTER, new Phrase(setNombreCuenta(fecha())), 110, 30, 0);
            ColumnText.showTextAligned(writer.getDirectContent(), Element.ALIGN_CENTER, new Phrase(setNombreCuenta("Pag. " + document.getPageNumber()+1)), 520, 30, 0);

//            document.newPage();//salto de linea
            document.close();
        } catch (Exception e) {
        }
    }
    
        

    public static String fecha() {
        Date fecha = new Date();
        SimpleDateFormat formatoF = new SimpleDateFormat("dd/MM/YYYY");
        return formatoF.format(fecha);
    }

    //paragraph retorna un parrafo con el texto ingresado
    private Paragraph getTitulo(String texto) {
        Paragraph p = new Paragraph(20);
        Chunk c = new Chunk();
        p.setAlignment(Element.ALIGN_CENTER);
        p.setSpacingAfter(0);//antes del parrafo
        p.setSpacingBefore(0);//despues del parrafo
        c.append(texto);
        c.setFont(fuenteItalic);
        p.add(c);
        return p;
    }

    //paragraph retorna un parrafo con el texto ingresado
    private Paragraph setTitulo(String texto) {
        Paragraph p = new Paragraph(20);
        Chunk c = new Chunk();
        p.setAlignment(Element.ALIGN_CENTER);
        c.append(texto);
        c.setFont(fuenteBold);
        p.add(c);
        return p;
    }

    private Paragraph cuentPrinc(String texto) {
        Paragraph p = new Paragraph(20);
        Chunk c = new Chunk();
        p.setAlignment(Element.ALIGN_CENTER);
        c.append(texto);
        Font fuentBold = new Font(Font.FontFamily.COURIER, 12, Font.BOLDITALIC);//tipo de letra
        c.setFont(fuentBold);
        p.add(c);
        return p;
    }

    private Paragraph setNombreCuenta(String texto) {
        Paragraph p = new Paragraph(16);
        Chunk c = new Chunk();
        p.setAlignment(Element.ALIGN_LEFT);
        c.append(texto);
        c.setFont(fuenteNormal);
        p.add(c);
        return p;
    }

    private Paragraph setCantidadCuenta(String texto) {
        Paragraph p = new Paragraph(0);//espacio entre parrafos CERO
        Chunk c = new Chunk();
        p.setAlignment(Element.ALIGN_RIGHT);
        c.append(texto);
        c.setFont(fuenteNormal);
        p.add(c);
        return p;
    }
    private Paragraph getAbajo(String texto) {
        Paragraph p = new Paragraph();
        Chunk c = new Chunk();
        p.setAlignment(Element.ALIGN_JUSTIFIED);
        c.append(texto);
        c.setFont(fuenteItalic);
        p.add(c);
        return p;
    }

    private void agregarCell(PdfPCell cel) {
        PdfPCell tempCel = new PdfPCell();
        tempCel = cel;
        tempCel.setBorder(Rectangle.NO_BORDER);
        tempCel.setHorizontalAlignment(Element.ALIGN_RIGHT);
        tabla.addCell(tempCel);
        tabla.addCell("");
//        return tempCel;
    }

    private void agregarCel_1(PdfPCell cel) {
        PdfPCell tempCel = new PdfPCell();
        tempCel = cel;
        tempCel.setBorder(Rectangle.NO_BORDER);
        cel.setHorizontalAlignment(Element.ALIGN_RIGHT);
        tabla.addCell("");
        tabla.addCell(cel);
    }

   
}