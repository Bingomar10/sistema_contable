/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ModeloDao;

import Entidades.Cuentas;
import Entidades.Dettransaccion;
import Entidades.Dettransacciones;
import Entidades.EstadoDeResultados;
import Entidades.Transaccion;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;

public class DaoCierreContable2 {

    private Transaccion tran; //variable que controla las partidas 
    private DaoTransaccion daoTran;//variable que obtiene los datos de las partidas
    private DaoDettransaccion daoDet;//variable para guardar las partidas en dettransaccion
    private Dettransaccion detTran;//variable donde se guardan las cuentas y su monto
    private DaoDettransacciones daoDetTranes;//variable para guardar las partidas  en dettransacciones
    private Dettransacciones detTranes;
    private DaoCuenta daoCuen;
    private EstadoDeResultados estResul;
    private BigDecimal inveFina;//inventario final

    public DaoCierreContable2(BigDecimal inventFin, EstadoDeResultados eResult) {
        this.estResul = eResult;
        tran = new Transaccion();
        detTranes = new Dettransacciones();
        this.inveFina = inventFin;
        daoTran = new DaoTransaccion();
        daoDet = new DaoDettransaccion();
        detTran = new Dettransaccion();
        daoCuen = new DaoCuenta();
        daoDetTranes = new DaoDettransacciones();

        DaoCiclos daoCiclo = new DaoCiclos();
        tran.setCiclos(daoCiclo.obteCicloActual());//seteando el ultimo ciclo
        Date fecha = new Date();
        tran.setFecha(fecha);//fecha actual
    }

    /*PARTIDA 1*/
    
    //12090
    //12309.73 
    //
    
    /*
    LIQUIDACION DE IVA
    CARGO       ABONO
    12090
                12090
                219.73      
    
    */
    public void liquidacionIva_P1() {
        boolean debitoP = false;
        boolean credP = false;
        BigDecimal debito = daoDet.obtCuentAcreedor("21 07 01");
        if (BigDecimal.ZERO.compareTo(debito) == 0) {//si su saldo es menor o igual a cero buscar en la cuenta padre
            debito = daoDet.obtCuentAcreedor("21 07");
            //capturando valor = 12309.73
            debitoP = true;
        }
        BigDecimal credito = daoDetTranes.obtCuentDeudor("11 08 01");
        if (BigDecimal.ZERO.compareTo(credito) == 0) {//si su saldo es menor o igual a cero buscar en la cuenta padre
            credito = daoDetTranes.obtCuentDeudor("11 08");
            credP = true;
        }
        BigDecimal impPag = new BigDecimal(0.00);

        if (BigDecimal.ZERO.compareTo(debito) < 0 || BigDecimal.ZERO.compareTo(credito) < 0) {
            tran.setDescripcion("Liquidación de IVA");
            tran.setPartida(daoTran.obteUltimPart() + 1);
            tran.setId(daoTran.obteUltimID() + 1);
            daoTran.GuardarDettransaccion(tran);//guardando la transaccion

            impPag = debito.subtract(credito);
            for (int i = 0; i < 3; i++) {
                if (i == 0 && BigDecimal.ZERO.compareTo(debito) < 0) {//PARTE DEL CARGO
                    detTran.setId(daoDet.obteUltimID() + 1);
                    //detTran.setCargo(debito);//cargando IVA Debito

                    if (debito.compareTo(credito) < 0) {
                        detTran.setCargo(debito);//cargando IVA Debito
                    } else if (debito.compareTo(credito) == 0) {
                        detTran.setCargo(debito);//cargando IVA Debito
                    } else if (debito.compareTo(credito) > 0) {
                        detTran.setCargo(debito);//cargando IVA Debito corregir a debito
                    }

                    detTran.setAbono(BigDecimal.ZERO);//abonando CERO
                    detTran.setTransaccion(tran);//Seteando transaccion
                    if (debitoP) {

                        detTran.setCuentas(daoCuen.obtenerCuenta("21 07"));//seteando cuenta padre

                    } else {
                        detTran.setCuentas(daoCuen.obtenerCuenta("21 07 01"));//seteando cuenta hija
                    }
                    daoDet.GuardarDettransaccion(detTran);//guardando dettransaccion
                    //guardar en la otra tabla dettransacciones
                    detTranes = llenarObjDettransacciones(detTran);//seteando atributos 
                    daoDetTranes.llenarTablaDettransacciones(detTranes);//llenado de dettransacciones
                } else if (i == 1 && BigDecimal.ZERO.compareTo(credito) < 0) { //PARTE DEL ABONO
                    detTran.setId(daoDet.obteUltimID() + 1);
                    detTran.setCargo(BigDecimal.ZERO);//cargando CERO
                    //detTran.setAbono(credito);//abonando IVA credito
                    
                    if (credito.compareTo(debito) < 0) {
                            detTran.setAbono(credito);//abonando IVA credito
                        } else if (credito.compareTo(debito) == 0) {
                            detTran.setAbono(credito);//abonando IVA credito
                        } else if (credito.compareTo(debito) > 0) {
                            detTran.setAbono(credito);//abonando IVA credito
                        }
                    
                    detTran.setTransaccion(tran);//Seteando transaccion
                    if (credP) {                        
                        detTran.setCuentas(daoCuen.obtenerCuenta("11 08"));//seteando cuenta padre
                    } else {
                        detTran.setCuentas(daoCuen.obtenerCuenta("11 08 01"));//seteando cuenta hija
                    }
                    daoDet.GuardarDettransaccion(detTran);//guardando dettransaccion
                    //guardar en la otra tabla dettransacciones
                    detTranes = llenarObjDettransacciones(detTran);//seteando atributos 
                    daoDetTranes.llenarTablaDettransacciones(detTranes);//llenado de dettransacciones
                } else if (i == 2 && BigDecimal.ZERO.compareTo(impPag) < 0) {//si hay impuestos que pagar
                    detTran.setId(daoDet.obteUltimID() + 1);
                    detTran.setCargo(BigDecimal.ZERO);//cargando CERO
                    detTran.setAbono(impPag);//abonando IVA por pagar
                    detTran.setTransaccion(tran);//Seteando transaccion
                    detTran.setCuentas(daoCuen.obtenerCuenta("21 04 01"));//seteando cuenta
                    daoDet.GuardarDettransaccion(detTran);//guardando dettransaccion
                    //guardar en la otra tabla dettransacciones
                    detTranes = llenarObjDettransacciones(detTran);//seteando atributos 
                    daoDetTranes.llenarTablaDettransacciones(detTranes);//llenado de dettransacciones
                }
            }
        }
    }

    /*PARTIDA 2*/
    public void liqu_RebaYDevSVent_P2() {
        BigDecimal ventas = BigDecimal.ZERO;
        BigDecimal devSobrVent = estResul.getDevVentas();
        BigDecimal rebSobrVent = estResul.getRebVentas();
        ventas = devSobrVent.add(rebSobrVent);//ventas  = (rebSvent+devSvent)

        if (BigDecimal.ZERO.compareTo(devSobrVent) < 0 || BigDecimal.ZERO.compareTo(rebSobrVent) < 0) {
            tran.setDescripcion("Liquidación de Rebajas y Devoluciones sobre Venta");
            tran.setPartida(daoTran.obteUltimPart() + 1);
            tran.setId(daoTran.obteUltimID() + 1);
            daoTran.GuardarDettransaccion(tran);//guardando la transaccion

            for (int i = 0; i < 3; i++) {
                if (i == 0 && BigDecimal.ZERO.compareTo(ventas) < 0) {
                    detTran.setId(daoDet.obteUltimID() + 1);
                    detTran.setCargo(ventas);//cargando Ventas
                    detTran.setAbono(BigDecimal.ZERO);//abonando CERO
                    detTran.setTransaccion(tran);//Seteando transaccion
                    detTran.setCuentas(daoCuen.obtenerCuenta("51 01"));//seteando cuenta
                    daoDet.GuardarDettransaccion(detTran);//guardando dettransaccion
                    //guardar en la otra tabla dettransacciones
                    detTranes = llenarObjDettransacciones(detTran);//seteando atributos 
                    daoDetTranes.llenarTablaDettransacciones(detTranes);//llenado de dettransacciones
                } else if (i == 1 && BigDecimal.ZERO.compareTo(devSobrVent) < 0) {
                    detTran.setId(daoDet.obteUltimID() + 1);
                    detTran.setCargo(BigDecimal.ZERO);//cargando CERO
                    detTran.setAbono(devSobrVent);//abonando Dev sobre Ventas
                    detTran.setTransaccion(tran);//Seteando transaccion
                    detTran.setCuentas(daoCuen.obtenerCuenta("41 03 01"));//seteando cuenta
                    daoDet.GuardarDettransaccion(detTran);//guardando dettransaccion
                    //guardar en la otra tabla dettransacciones
                    detTranes = llenarObjDettransacciones(detTran);//seteando atributos 
                    daoDetTranes.llenarTablaDettransacciones(detTranes);//llenado de dettransacciones
                } else if (i == 2 && BigDecimal.ZERO.compareTo(rebSobrVent) < 0) {
                    detTran.setId(daoDet.obteUltimID() + 1);
                    detTran.setCargo(BigDecimal.ZERO);//cargando CERO
                    detTran.setAbono(rebSobrVent);//abonando rebajas sobre ventas
                    detTran.setTransaccion(tran);//Seteando transaccion
                    detTran.setCuentas(daoCuen.obtenerCuenta("41 04 01"));//seteando cuenta
                    daoDet.GuardarDettransaccion(detTran);//guardando dettransaccion
                    //guardar en la otra tabla dettransacciones
                    detTranes = llenarObjDettransacciones(detTran);//seteando atributos 
                    daoDetTranes.llenarTablaDettransacciones(detTranes);//llenado de dettransacciones
                }
            }
        }
    }

    /*PARTIDA 3*/
    public void liqu_GastSComp_P3() {
        BigDecimal compras = BigDecimal.ZERO;
        BigDecimal gastSComp = estResul.getGastoCompra();
        compras = compras.add(gastSComp);//compras  += gastSComp

        if (BigDecimal.ZERO.compareTo(gastSComp) < 0) {
            tran.setDescripcion("Liquidación de Gastos sobre Compras");
            tran.setPartida(daoTran.obteUltimPart() + 1);
            tran.setId(daoTran.obteUltimID() + 1);
            daoTran.GuardarDettransaccion(tran);//guardando la transaccion

            for (int i = 0; i < 2; i++) {
                if (i == 0 && BigDecimal.ZERO.compareTo(compras) < 0) {
                    detTran.setId(daoDet.obteUltimID() + 1);
                    detTran.setCargo(compras);//cargando Compras
                    detTran.setAbono(BigDecimal.ZERO);//abonando CERO
                    detTran.setTransaccion(tran);//Seteando transaccion
                    detTran.setCuentas(daoCuen.obtenerCuenta("41 01"));//seteando cuenta
                    daoDet.GuardarDettransaccion(detTran);//guardando dettransaccion
                    //guardar en la otra tabla dettransacciones
                    detTranes = llenarObjDettransacciones(detTran);//seteando atributos 
                    daoDetTranes.llenarTablaDettransacciones(detTranes);//llenado de dettransacciones
                } else if (i == 1 && BigDecimal.ZERO.compareTo(gastSComp) < 0) {
                    detTran.setId(daoDet.obteUltimID() + 1);
                    detTran.setCargo(BigDecimal.ZERO);//cargando CERO
                    detTran.setAbono(gastSComp);//abonando GastSCompras
                    detTran.setTransaccion(tran);//Seteando transaccion
                    detTran.setCuentas(daoCuen.obtenerCuenta("41 02"));//seteando cuenta
                    daoDet.GuardarDettransaccion(detTran);//guardando dettransaccion
                    //guardar en la otra tabla dettransacciones
                    detTranes = llenarObjDettransacciones(detTran);//seteando atributos 
                    daoDetTranes.llenarTablaDettransacciones(detTranes);//llenado de dettransacciones
                }
            }
        }
    }

    /*PARTIDA 4*/
    public void liqu_RebaYDevSComp_P4() {
        BigDecimal rebaSComp = estResul.getRebCompra();
        BigDecimal devoSComp = estResul.getDevCompra();
        BigDecimal comp = BigDecimal.ZERO;
        comp = rebaSComp.add(devoSComp);//Compras  = (rebSComp+devSComp)

        if (BigDecimal.ZERO.compareTo(rebaSComp) < 0 || BigDecimal.ZERO.compareTo(devoSComp) < 0) {
            tran.setDescripcion("Liquidación de Rebajas y Devoluciones sobre Compras");
            tran.setPartida(daoTran.obteUltimPart() + 1);
            tran.setId(daoTran.obteUltimID() + 1);
            daoTran.GuardarDettransaccion(tran);//guardando la transaccion

            for (int i = 0; i < 3; i++) {
                if (i == 0 && BigDecimal.ZERO.compareTo(rebaSComp) < 0) {
                    detTran.setId(daoDet.obteUltimID() + 1);
                    detTran.setCargo(rebaSComp);//cargando rebaSCompras
                    detTran.setAbono(BigDecimal.ZERO);//abonando CERO
                    detTran.setTransaccion(tran);//Seteando transaccion
                    detTran.setCuentas(daoCuen.obtenerCuenta("51 03 01"));//seteando cuenta
                    daoDet.GuardarDettransaccion(detTran);//guardando dettransaccion
                    //guardar en la otra tabla dettransacciones
                    detTranes = llenarObjDettransacciones(detTran);//seteando atributos 
                    daoDetTranes.llenarTablaDettransacciones(detTranes);//llenado de dettransacciones
                } else if (i == 1 && BigDecimal.ZERO.compareTo(devoSComp) < 0) {
                    detTran.setId(daoDet.obteUltimID() + 1);
                    detTran.setCargo(devoSComp);//cargando devoSCompras
                    detTran.setAbono(BigDecimal.ZERO);//abonando CERO
                    detTran.setTransaccion(tran);//Seteando transaccion
                    detTran.setCuentas(daoCuen.obtenerCuenta("51 02 01"));//seteando cuenta
                    daoDet.GuardarDettransaccion(detTran);//guardando dettransaccion
                    //guardar en la otra tabla dettransacciones
                    detTranes = llenarObjDettransacciones(detTran);//seteando atributos 
                    daoDetTranes.llenarTablaDettransacciones(detTranes);//llenado de dettransacciones
                } else if (i == 2 && BigDecimal.ZERO.compareTo(comp) < 0) {
                    detTran.setId(daoDet.obteUltimID() + 1);
                    detTran.setCargo(BigDecimal.ZERO);//cargando CERO
                    detTran.setAbono(comp);//abonando compras
                    detTran.setTransaccion(tran);//Seteando transaccion
                    detTran.setCuentas(daoCuen.obtenerCuenta("41 01"));//seteando cuenta
                    daoDet.GuardarDettransaccion(detTran);//guardando dettransaccion
                    //guardar en la otra tabla dettransacciones
                    detTranes = llenarObjDettransacciones(detTran);//seteando atributos 
                    daoDetTranes.llenarTablaDettransacciones(detTranes);//llenado de dettransacciones
                }
            }
        }
    }

    /*PARTIDA 5*/
    public void liqu_InveInic_P5() {
        BigDecimal comp = BigDecimal.ZERO;
        BigDecimal inveMerc = daoDet.obtCuentDeudor("11 06 01");
        comp = inveMerc;//Compras  += inventMercaderia

        if (BigDecimal.ZERO.compareTo(inveMerc) < 0) {
            tran.setDescripcion("Liquidación de Inventario Inicial");
            tran.setPartida(daoTran.obteUltimPart() + 1);
            tran.setId(daoTran.obteUltimID() + 1);
            daoTran.GuardarDettransaccion(tran);//guardando la transaccion

            for (int i = 0; i < 2; i++) {
                if (i == 0 && BigDecimal.ZERO.compareTo(comp) < 0) {
                    detTran.setId(daoDet.obteUltimID() + 1);
                    detTran.setCargo(comp);//cargando Compras
                    detTran.setAbono(BigDecimal.ZERO);//abonando CERO
                    detTran.setTransaccion(tran);//Seteando transaccion
                    detTran.setCuentas(daoCuen.obtenerCuenta("41 01"));//seteando cuenta
                    daoDet.GuardarDettransaccion(detTran);//guardando dettransaccion
                    //guardar en la otra tabla dettransacciones
                    detTranes = llenarObjDettransacciones(detTran);//seteando atributos 
                    daoDetTranes.llenarTablaDettransacciones(detTranes);//llenado de dettransacciones
                } else if (i == 1 && BigDecimal.ZERO.compareTo(inveMerc) < 0) {
                    detTran.setId(daoDet.obteUltimID() + 1);
                    detTran.setCargo(BigDecimal.ZERO);//cargando CERO
                    detTran.setAbono(inveMerc);//abonando inventMerca
                    detTran.setTransaccion(tran);//Seteando transaccion
                    detTran.setCuentas(daoCuen.obtenerCuenta("11 06 01"));//seteando cuenta
                    daoDet.GuardarDettransaccion(detTran);//guardando dettransaccion
                    //guardar en la otra tabla dettransacciones
                    detTranes = llenarObjDettransacciones(detTran);//seteando atributos 
                    daoDetTranes.llenarTablaDettransacciones(detTranes);//llenado de dettransacciones
                }
            }
        }
    }

    /*PARTIDA 6*/
    public void aperNuevInve_P6() {
        tran.setDescripcion("Apertura del nuevo Inventario");
        tran.setPartida(daoTran.obteUltimPart() + 1);
        tran.setId(daoTran.obteUltimID() + 1);
        daoTran.GuardarDettransaccion(tran);//guardando la transaccion

        BigDecimal comp = BigDecimal.ZERO;
        BigDecimal invetFin = this.inveFina;
        comp = invetFin;//Compras  = invent Final
        for (int i = 0; i < 2; i++) {
            if (i == 0 && BigDecimal.ZERO.compareTo(invetFin) < 0) {
                detTran.setId(daoDet.obteUltimID() + 1);
                detTran.setCargo(invetFin);//cargando inventario 
                detTran.setAbono(BigDecimal.ZERO);//abonando CERO
                detTran.setTransaccion(tran);//Seteando transaccion
                detTran.setCuentas(daoCuen.obtenerCuenta("11 06 01"));//seteando cuenta
                daoDet.GuardarDettransaccion(detTran);//guardando dettransaccion
                //guardar en la otra tabla dettransacciones
                detTranes = llenarObjDettransacciones(detTran);//seteando atributos 
                daoDetTranes.llenarTablaDettransacciones(detTranes);//llenado de dettransacciones
            } else if (i == 1 && BigDecimal.ZERO.compareTo(comp) < 0) {
                detTran.setId(daoDet.obteUltimID() + 1);
                detTran.setCargo(BigDecimal.ZERO);//cargando CERO
                detTran.setAbono(comp);//abonando compras
                detTran.setTransaccion(tran);//Seteando transaccion
                detTran.setCuentas(daoCuen.obtenerCuenta("41 01"));//seteando cuenta
                daoDet.GuardarDettransaccion(detTran);//guardando dettransaccion
                //guardar en la otra tabla dettransacciones
                detTranes = llenarObjDettransacciones(detTran);//seteando atributos 
                daoDetTranes.llenarTablaDettransacciones(detTranes);//llenado de dettransacciones
            }
        }
    }

    /*PARTIDA 7*/
    public void liqu_Compras_P7() {
        BigDecimal vent = BigDecimal.ZERO;
        BigDecimal comp = daoDet.obtCuentDeudor("41 01");
        vent = comp;//ventas  = compras

        if (BigDecimal.ZERO.compareTo(comp) < 0) {
            tran.setDescripcion("Liquidación de Compras");//determinando utilidad bruta
            tran.setPartida(daoTran.obteUltimPart() + 1);
            tran.setId(daoTran.obteUltimID() + 1);
            daoTran.GuardarDettransaccion(tran);//guardando la transaccion

            for (int i = 0; i < 2; i++) {
                if (i == 0 && BigDecimal.ZERO.compareTo(vent) < 0) {
                    detTran.setId(daoDet.obteUltimID() + 1);
                    detTran.setCargo(vent);//cargando ventas 
                    detTran.setAbono(BigDecimal.ZERO);//abonando CERO
                    detTran.setTransaccion(tran);//Seteando transaccion
                    detTran.setCuentas(daoCuen.obtenerCuenta("51 01"));//seteando cuenta
                    daoDet.GuardarDettransaccion(detTran);//guardando dettransaccion
                    //guardar en la otra tabla dettransacciones
                    detTranes = llenarObjDettransacciones(detTran);//seteando atributos 
                    daoDetTranes.llenarTablaDettransacciones(detTranes);//llenado de dettransacciones
                } else if (i == 1 && BigDecimal.ZERO.compareTo(comp) < 0) {
                    detTran.setId(daoDet.obteUltimID() + 1);
                    detTran.setCargo(BigDecimal.ZERO);//cargando CERO
                    detTran.setAbono(comp);//abonando compras
                    detTran.setTransaccion(tran);//Seteando transaccion
                    detTran.setCuentas(daoCuen.obtenerCuenta("41 01"));//seteando cuenta
                    daoDet.GuardarDettransaccion(detTran);//guardando dettransaccion
                    //guardar en la otra tabla dettransacciones
                    detTranes = llenarObjDettransacciones(detTran);//seteando atributos 
                    daoDetTranes.llenarTablaDettransacciones(detTranes);//llenado de dettransacciones
                }
            }
        }
    }

    /*PARTIDA 8*/
    public void det_ImpPorPaga_P8() {
        tran.setDescripcion("Calculando el Impuesto x pag");
        tran.setPartida(daoTran.obteUltimPart() + 1);
        tran.setId(daoTran.obteUltimID() + 1);
        daoTran.GuardarDettransaccion(tran);//guardando la transaccion

        BigDecimal vent = estResul.getUtilidadBruta();
        BigDecimal impPagar = estResul.getImpRenta();
        BigDecimal perdYGana = BigDecimal.ZERO;
        perdYGana = vent.subtract(impPagar);//perYGanan  = (impPorPagar - ventas)
        for (int i = 0; i < 3; i++) {
            if (i == 0 && BigDecimal.ZERO.compareTo(vent) < 0) {
                detTran.setId(daoDet.obteUltimID() + 1);
                detTran.setCargo(vent);//cargando ventas 
                detTran.setAbono(BigDecimal.ZERO);//abonando CERO
                detTran.setTransaccion(tran);//Seteando transaccion
                detTran.setCuentas(daoCuen.obtenerCuenta("51 01"));//seteando cuenta
                daoDet.GuardarDettransaccion(detTran);//guardando dettransaccion
                //guardar en la otra tabla dettransacciones
                detTranes = llenarObjDettransacciones(detTran);//seteando atributos 
                daoDetTranes.llenarTablaDettransacciones(detTranes);//llenado de dettransacciones
            } else if (i == 1 && BigDecimal.ZERO.compareTo(impPagar) < 0) {
                detTran.setId(daoDet.obteUltimID() + 1);
                detTran.setCargo(BigDecimal.ZERO);//cargando CERO
                detTran.setAbono(impPagar);//abonando impPagar
                detTran.setTransaccion(tran);//Seteando transaccion
                detTran.setCuentas(daoCuen.obtenerCuenta("21 04"));//seteando cuenta
                daoDet.GuardarDettransaccion(detTran);//guardando dettransaccion
                //guardar en la otra tabla dettransacciones
                detTranes = llenarObjDettransacciones(detTran);//seteando atributos 
                daoDetTranes.llenarTablaDettransacciones(detTranes);//llenado de dettransacciones
            } else if (i == 2 && BigDecimal.ZERO.compareTo(perdYGana) < 0) {
                detTran.setId(daoDet.obteUltimID() + 1);
                detTran.setCargo(BigDecimal.ZERO);//cargando CERO
                detTran.setAbono(perdYGana);//abonando perdYGana
                detTran.setTransaccion(tran);//Seteando transaccion
                detTran.setCuentas(daoCuen.obtenerCuenta("61 01"));//seteando cuenta
                daoDet.GuardarDettransaccion(detTran);//guardando dettransaccion
                //guardar en la otra tabla dettransacciones
                detTranes = llenarObjDettransacciones(detTran);//seteando atributos 
                daoDetTranes.llenarTablaDettransacciones(detTranes);//llenado de dettransacciones
            }
        }
    }

    /*PARTIDA 9*/
    public void liqu_Compras_P9() {
        tran.setDescripcion("Calculo de Reserva Legal y liquidación de gastos");
        tran.setPartida(daoTran.obteUltimPart() + 1);
        tran.setId(daoTran.obteUltimID() + 1);
        daoTran.GuardarDettransaccion(tran);//guardando la transaccion

        BigDecimal perdYGana = BigDecimal.ZERO;
        BigDecimal gastVent = estResul.getGastoVenta();
        BigDecimal gastAdmon = estResul.getGastoAdmon();
        BigDecimal gastFinan = estResul.getGastoFinanciero();
        BigDecimal reseLegal = estResul.getReservaLegal();
        perdYGana = gastVent.add(gastAdmon).add(gastFinan).add(reseLegal);//perdYganan  = (gastoOpera + reserLegal)
        for (int i = 0; i < 5; i++) {
            if (i == 0 && BigDecimal.ZERO.compareTo(perdYGana) < 0) {
                detTran.setId(daoDet.obteUltimID() + 1);
                detTran.setCargo(perdYGana);//cargando perdidas y ganancias 
                detTran.setAbono(BigDecimal.ZERO);//abonando CERO
                detTran.setTransaccion(tran);//Seteando transaccion
                detTran.setCuentas(daoCuen.obtenerCuenta("61 01"));//seteando cuenta
                daoDet.GuardarDettransaccion(detTran);//guardando dettransaccion
                //guardar en la otra tabla dettransacciones
                detTranes = llenarObjDettransacciones(detTran);//seteando atributos 
                daoDetTranes.llenarTablaDettransacciones(detTranes);//llenado de dettransacciones
            } else if (i == 1 && BigDecimal.ZERO.compareTo(gastVent) < 0) {
                detTran.setId(daoDet.obteUltimID() + 1);
                detTran.setCargo(BigDecimal.ZERO);//cargando CERO
                detTran.setAbono(gastVent);//abonando gastVent
                detTran.setTransaccion(tran);//Seteando transaccion
                detTran.setCuentas(daoCuen.obtenerCuenta("43 01"));//seteando cuenta
                daoDet.GuardarDettransaccion(detTran);//guardando dettransaccion
                //guardar en la otra tabla dettransacciones
                detTranes = llenarObjDettransacciones(detTran);//seteando atributos 
                daoDetTranes.llenarTablaDettransacciones(detTranes);//llenado de dettransacciones
            } else if (i == 2 && BigDecimal.ZERO.compareTo(gastAdmon) < 0) {
                detTran.setId(daoDet.obteUltimID() + 1);
                detTran.setCargo(BigDecimal.ZERO);//cargando CERO
                detTran.setAbono(gastAdmon);//abonando gastAdmon
                detTran.setTransaccion(tran);//Seteando transaccion
                detTran.setCuentas(daoCuen.obtenerCuenta("43 02"));//seteando cuenta
                daoDet.GuardarDettransaccion(detTran);//guardando dettransaccion
                //guardar en la otra tabla dettransacciones
                detTranes = llenarObjDettransacciones(detTran);//seteando atributos 
                daoDetTranes.llenarTablaDettransacciones(detTranes);//llenado de dettransacciones
            } else if (i == 3 && BigDecimal.ZERO.compareTo(gastFinan) < 0) {
                detTran.setId(daoDet.obteUltimID() + 1);
                detTran.setCargo(BigDecimal.ZERO);//cargando CERO
                detTran.setAbono(gastFinan);//abonando gastFinan
                detTran.setTransaccion(tran);//Seteando transaccion
                detTran.setCuentas(daoCuen.obtenerCuenta("43 03"));//seteando cuenta
                daoDet.GuardarDettransaccion(detTran);//guardando dettransaccion
                //guardar en la otra tabla dettransacciones
                detTranes = llenarObjDettransacciones(detTran);//seteando atributos 
                daoDetTranes.llenarTablaDettransacciones(detTranes);//llenado de dettransacciones
            } else if (i == 4 && BigDecimal.ZERO.compareTo(reseLegal) < 0) {
                detTran.setId(daoDet.obteUltimID() + 1);
                detTran.setCargo(BigDecimal.ZERO);//cargando CERO
                detTran.setAbono(reseLegal);//abonando reseLegal
                detTran.setTransaccion(tran);//Seteando transaccion
                detTran.setCuentas(daoCuen.obtenerCuenta("31 02"));//seteando cuenta
                daoDet.GuardarDettransaccion(detTran);//guardando dettransaccion
                //guardar en la otra tabla dettransacciones
                detTranes = llenarObjDettransacciones(detTran);//seteando atributos 
                daoDetTranes.llenarTablaDettransacciones(detTranes);//llenado de dettransacciones
            }
        }
    }

    /*PARTIDA 10*/
    public void calc_UtilEjer_P10() {
        tran.setDescripcion("Calculo de Utilidad del Ejercicio");
        tran.setPartida(daoTran.obteUltimPart() + 1);
        tran.setId(daoTran.obteUltimID() + 1);
        daoTran.GuardarDettransaccion(tran);//guardando la transaccion

//        double pYG = Math.abs(Double.parseDouble(daoDet.obtCuentAcreedor("perdYGana").toString()));
        BigDecimal perdYGana = BigDecimal.ZERO;
        BigDecimal utilEJerc = estResul.getUtilEjerc();
        perdYGana = utilEJerc;//perdYganan  = (gastoOpera + reserLegal)
        for (int i = 0; i < 2; i++) {
            if (i == 0 && BigDecimal.ZERO.compareTo(perdYGana) < 0) {
                detTran.setId(daoDet.obteUltimID() + 1);
                detTran.setCargo(perdYGana);//cargando perdidas y ganancias 
                detTran.setAbono(BigDecimal.ZERO);//abonando CERO
                detTran.setTransaccion(tran);//Seteando transaccion
                detTran.setCuentas(daoCuen.obtenerCuenta("61 01"));//seteando cuenta
                daoDet.GuardarDettransaccion(detTran);//guardando dettransaccion
                //guardar en la otra tabla dettransacciones
                detTranes = llenarObjDettransacciones(detTran);//seteando atributos 
                daoDetTranes.llenarTablaDettransacciones(detTranes);//llenado de dettransacciones
            } else if (i == 1 && BigDecimal.ZERO.compareTo(utilEJerc) < 0) {
                detTran.setId(daoDet.obteUltimID() + 1);
                detTran.setCargo(BigDecimal.ZERO);//cargando CERO
                detTran.setAbono(utilEJerc);//abonando utilEJerc
                detTran.setTransaccion(tran);//Seteando transaccion
                detTran.setCuentas(daoCuen.obtenerCuenta("31 03 02"));//seteando cuenta
                daoDet.GuardarDettransaccion(detTran);//guardando dettransaccion
                //guardar en la otra tabla dettransacciones
                detTranes = llenarObjDettransacciones(detTran);//seteando atributos 
                daoDetTranes.llenarTablaDettransacciones(detTranes);//llenado de dettransacciones
            }
        }
    }

    /*PARTIDA 11*/
    public void cierrEjercicio_P11() {
        tran.setDescripcion("Partida de cierre");
        tran.setPartida(daoTran.obteUltimPart() + 1);
        tran.setId(daoTran.obteUltimID() + 1);
        daoTran.GuardarDettransaccion(tran);//guardando la transaccion

        BigDecimal cargo = BigDecimal.ZERO;
        BigDecimal abono = BigDecimal.ZERO;

        ArrayList<Cuentas> lstCuenTemp = new ArrayList();
        ArrayList<Cuentas> lstCuentas = new ArrayList();
        lstCuenTemp = daoDet.obtLstaCuentCierre();
        for (Cuentas cta : lstCuenTemp) {
            if (cta.getSaldo().equals("DEUDORA")) {
                if (BigDecimal.ZERO.compareTo(daoDet.obtCuentDeudor(cta.getCuenta())) < 0) {// si tot cargo-abono > 0
                    lstCuentas.add(cta);
                }
            } else {
                if (BigDecimal.ZERO.compareTo(daoDet.obtCuentAcreedor(cta.getCuenta())) < 0) {// si tot abono-cargo > 0
                    lstCuentas.add(cta);
                }
            }
        }
        for (Cuentas c : lstCuentas) {
            if (c.getSaldo().equals("DEUDORA")) {
                cargo = daoDet.obtCuentDeudor(c.getCuenta());//obteniendo total de la cuenta
                detTran.setId(daoDet.obteUltimID() + 1);
                detTran.setCargo(BigDecimal.ZERO);//cargando CERO
                detTran.setAbono(cargo);//abonando Cuenta Deudora para liquidarla
                detTran.setTransaccion(tran);//Seteando transaccion
                detTran.setCuentas(daoCuen.obtenerCuenta(c.getCuenta()));//seteando cuenta
                daoDet.GuardarDettransaccion(detTran);//guardando dettransaccion
                //guardar en la otra tabla dettransacciones
                detTranes = llenarObjDettransacciones(detTran);//seteando atributos 
                daoDetTranes.llenarTablaDettransacciones(detTranes);//llenado de dettransacciones
            } else if (c.getSaldo().equals("ACREEDORA")) {
                abono = daoDet.obtCuentAcreedor(c.getCuenta());//obteniendo total de la cuenta
                detTran.setId(daoDet.obteUltimID() + 1);
                detTran.setCargo(abono);//cargando Cuenta Acreedora para liquidarla
                detTran.setAbono(BigDecimal.ZERO);//abonando CERO
                detTran.setTransaccion(tran);//Seteando transaccion
                detTran.setCuentas(daoCuen.obtenerCuenta(c.getCuenta()));//seteando cuenta
                daoDet.GuardarDettransaccion(detTran);//guardando dettransaccion
                //guardar en la otra tabla dettransacciones
                detTranes = llenarObjDettransacciones(detTran);//seteando atributos 
                daoDetTranes.llenarTablaDettransacciones(detTranes);//llenado de dettransacciones
            }
        }
    }
//private Dettransacciones llenarDettransacciones (BigDecimal cargo,BigDecimal abono,String cuenta,Transaccion trann){

    /*PARTIDA 12 INICIO DE CICLO*/
    public void partApertura_12() {
        tran.setDescripcion("Partida de apertura");
        tran.setPartida(1);
        tran.setId(daoTran.obteUltimID() + 1);
        daoTran.GuardarDettransaccion(tran);//guardando la transaccion

        BigDecimal cargo = BigDecimal.ZERO;
        BigDecimal abono = BigDecimal.ZERO;

        ArrayList<Cuentas> lstCuentas = new ArrayList();

        lstCuentas = daoDet.obtLstaCuentApert();

        for (Cuentas c : lstCuentas) {
            if (c.getSaldo().equals("ACREEDORA")) {
                cargo = daoDet.obtCuentDeudorApert(c.getCuenta());//invirtiendo la partida de cierre
                detTran.setId(daoDet.obteUltimID() + 1);
                detTran.setCargo(BigDecimal.ZERO);//cargando CERO
                detTran.setAbono(cargo);//abonando Cuenta Deudora para liquidarla
                detTran.setTransaccion(tran);//Seteando transaccion
                detTran.setCuentas(daoCuen.obtenerCuenta(c.getCuenta()));//seteando cuenta
                daoDet.GuardarDettransaccion(detTran);//guardando dettransaccion
                //guardar en la otra tabla dettransacciones
                detTranes = llenarObjDettransacciones(detTran);//seteando atributos 
                daoDetTranes.llenarTablaDettransacciones(detTranes);//llenado de dettransacciones
            } else if (c.getSaldo().equals("DEUDORA")) {
                abono = daoDet.obtCuentAcreedorApert(c.getCuenta());//invirtiendo la partida de cierre
                detTran.setId(daoDet.obteUltimID() + 1);
                detTran.setCargo(abono);//cargando Cuenta Acreedora para liquidarla
                detTran.setAbono(BigDecimal.ZERO);//abonando CERO
                detTran.setTransaccion(tran);//Seteando transaccion
                detTran.setCuentas(daoCuen.obtenerCuenta(c.getCuenta()));//seteando cuenta
                daoDet.GuardarDettransaccion(detTran);//guardando dettransaccion
                //guardar en la otra tabla dettransacciones
                detTranes = llenarObjDettransacciones(detTran);//seteando atributos 
                daoDetTranes.llenarTablaDettransacciones(detTranes);//llenado de dettransacciones
            }
        }
    }

    private Dettransacciones llenarObjDettransacciones(Dettransaccion det) {
        detTranes.setId(daoDetTranes.obteUltimID() + 1);
        detTranes.setCargo(det.getCargo());
        detTranes.setAbono(det.getAbono());
        detTranes.setCuentas(det.getCuentas());
        detTranes.setTransaccion(det.getTransaccion());
        return detTranes;
    }

    public Transaccion getTran() {
        return tran;
    }

    public void setTran(Transaccion tran) {
        this.tran = tran;
    }

}
