/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Entidades;

import java.math.BigDecimal;
import java.math.RoundingMode;


public class EstadoDeResultados {
            private BigDecimal ventas;// (=)
            private BigDecimal rebVentas;//(-)
            private BigDecimal devVentas;//(-)
            private BigDecimal ventasNetas;//(=)
            private BigDecimal costoVenta;//(-)
    private BigDecimal compras;//( )
    private BigDecimal gastoCompra;//(+)
    private BigDecimal comprasTotal;//(=)
    private BigDecimal rebCompra;//(-)
    private BigDecimal devCompra;//(-)
    private BigDecimal comprasNetas;//(=)
    private BigDecimal inventInicial;//(+)
    private BigDecimal mercDisponible;//(=)
    private BigDecimal inventFinal;//(-)
            private BigDecimal utilidadBruta;//(=)
            private BigDecimal gastoOperacion;//(-)
    private BigDecimal gastoVenta;//(+)
    private BigDecimal gastoAdmon;//(+)
    private BigDecimal gastoFinanciero;//(+)
            private BigDecimal utilOperacion;//(=)
            private BigDecimal otrosIngresos;//(+)
            private BigDecimal otrosGastos;//(-)
            private BigDecimal utilAntImpReserv;//(=)
            private BigDecimal reservaLegal;//(-)
            private BigDecimal utilAntImpuest;//(=)
            private BigDecimal impRenta;//(-)
            private BigDecimal utilEjerc;//(=)

    public EstadoDeResultados() {
    }

    public EstadoDeResultados(BigDecimal ventas, BigDecimal rebVentas, BigDecimal devVentas, BigDecimal ventasNetas, BigDecimal costoVentas, BigDecimal compras, BigDecimal gastoCompra, BigDecimal comprasTotal, BigDecimal rebCompra, BigDecimal devCompra, BigDecimal comprasNetas, BigDecimal inventInicial, BigDecimal mercDisponible, BigDecimal inventFinal, BigDecimal utilidadBruta, BigDecimal gastoOperacion, BigDecimal gastoVenta, BigDecimal gastoAdmon, BigDecimal gastoFinanciero, BigDecimal utilOperacion, BigDecimal otrosIngresos, BigDecimal otrosGastos, BigDecimal utilAntImpReserv, BigDecimal reservaLegal, BigDecimal utilAntImpuest, BigDecimal impRenta, BigDecimal utilEjerc) {
        this.ventas = ventas;
        this.rebVentas = rebVentas;
        this.devVentas = devVentas;
        this.ventasNetas = ventasNetas;
        this.costoVenta = costoVentas;
        this.compras = compras;
        this.gastoCompra = gastoCompra;
        this.comprasTotal = comprasTotal;
        this.rebCompra = rebCompra;
        this.devCompra = devCompra;
        this.comprasNetas = comprasNetas;
        this.inventInicial = inventInicial;
        this.mercDisponible = mercDisponible;
        this.inventFinal = inventFinal;
        this.utilidadBruta = utilidadBruta;
        this.gastoOperacion = gastoOperacion;
        this.gastoVenta = gastoVenta;
        this.gastoAdmon = gastoAdmon;
        this.gastoFinanciero = gastoFinanciero;
        this.utilOperacion = utilOperacion;
        this.otrosIngresos = otrosIngresos;
        this.otrosGastos = otrosGastos;
        this.utilAntImpReserv = utilAntImpReserv;
        this.reservaLegal = reservaLegal;
        this.utilAntImpuest = utilAntImpuest;
        this.impRenta = impRenta;
        this.utilEjerc = utilEjerc;
    }

    public BigDecimal getVentas() {
        return ventas;
    }

    public void setVentas(BigDecimal ventas) {
        this.ventas = ventas.setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
        setVentasNetas();
    }

    public BigDecimal getRebVentas() {
        return rebVentas;
    }

    public void setRebVentas(BigDecimal rebVentas) {
        this.rebVentas = rebVentas.setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
        setVentasNetas();
    }

    public BigDecimal getDevVentas() {
        return devVentas;
    }

    public void setDevVentas(BigDecimal devVentas) {
        this.devVentas = devVentas.setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
        setVentasNetas();
    }

    public BigDecimal getVentasNetas() {
        return ventasNetas;
    }

    //ventas netas = ventas- rebVentas-devVentas
    public void setVentasNetas() {
        this.ventasNetas = ventas.subtract(rebVentas).subtract(devVentas).setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales 
    }

    
    public BigDecimal getCompras() {
        return compras;
    }

    public void setCompras(BigDecimal compras) {
        this.compras = compras.setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
        setComprasTotal();
    }

    public BigDecimal getGastoCompra() {
        return gastoCompra;
    }

    public void setGastoCompra(BigDecimal gastoCompra) {
        this.gastoCompra = gastoCompra.setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
        setComprasTotal();
    }

    public BigDecimal getComprasTotal() {
        return comprasTotal;
    }

    //compra total = compras + gasto Compra
    public void setComprasTotal() {
        this.comprasTotal = compras.add(gastoCompra).setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
    }

    public BigDecimal getRebCompra() {
        return rebCompra;
    }

    public void setRebCompra(BigDecimal rebCompra) {
        this.rebCompra = rebCompra.setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
        setComprasNetas();
    }

    public BigDecimal getDevCompra() {
        return devCompra;
    }

    public void setDevCompra(BigDecimal devCompra) {
        this.devCompra = devCompra.setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
        setComprasNetas();
    }

    public BigDecimal getComprasNetas() {
        return comprasNetas;
    }

    // compras netas = compras total - reb compra - dev compra
    public void setComprasNetas() {
        this.comprasNetas = comprasTotal.subtract(rebCompra).subtract(devCompra).setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
    }

    public BigDecimal getInventInicial() {
        return inventInicial;
    }

    public void setInventInicial(BigDecimal inventInicial) {
        this.inventInicial = inventInicial.setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
        setMercDisponible();
    }

    public BigDecimal getMercDisponible() {
        return mercDisponible;
    }

    //merc dispo = compra neta + invent inicial
    public void setMercDisponible() {
        this.mercDisponible = comprasNetas.add(inventInicial).setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
    }

    public BigDecimal getInventFinal() {
        return inventFinal;
    }

    public void setInventFinal(BigDecimal inventFinal) {
        this.inventFinal = inventFinal.setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
        setCostoVentas();
    }

    public BigDecimal getCostoVentas() {
        return costoVenta;
    }
/********************************************************/
    //costo de ventas = mercaderia disponible - inventario final
    public void setCostoVentas() {
        this.costoVenta = mercDisponible.subtract(inventFinal).setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
        setUtilidadBruta();
    }
/********************************************************/
    
    
    
    
    public BigDecimal getUtilidadBruta() {
        return utilidadBruta;
    }

    //utilidad bruta = ventas netas - costo ventas
    public void setUtilidadBruta() {
        this.utilidadBruta = ventasNetas.subtract(costoVenta).setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
    }

    public BigDecimal getGastoOperacion() {
        return gastoOperacion;
    }

    //gasto op = gasto (Gventa + Gadmon + Gfinanciero)
    public void setGastoOperacion() {
        this.gastoOperacion = gastoVenta.add(gastoAdmon).add(gastoFinanciero).setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
        setUtilOperacion();
    }

    public BigDecimal getGastoVenta() {
        return gastoVenta;
    }

    public void setGastoVenta(BigDecimal gastoVenta) {
        this.gastoVenta = gastoVenta.setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
    }

    public BigDecimal getGastoAdmon() {
        return gastoAdmon;
    }

    public void setGastoAdmon(BigDecimal gastoAdmon) {
        this.gastoAdmon = gastoAdmon.setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
    }

    public BigDecimal getGastoFinanciero() {
        return gastoFinanciero;
    }

    public void setGastoFinanciero(BigDecimal gastoFinanciero) {
        this.gastoFinanciero = gastoFinanciero.setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
        setGastoOperacion();
    }

    public BigDecimal getUtilOperacion() {
        return utilOperacion;
    }

    // utilidad op =  utilidad bruta - gasto op
    public void setUtilOperacion() {
        this.utilOperacion = utilidadBruta.subtract(gastoOperacion).setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
    }

    public BigDecimal getOtrosIngresos() {
        return otrosIngresos;
    }

    public void setOtrosIngresos(BigDecimal otrosIngresos) {
        this.otrosIngresos = otrosIngresos.setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
    }

    public BigDecimal getOtrosGastos() {
        return otrosGastos;
    }

    public void setOtrosGastos(BigDecimal otrosGastos) {
        this.otrosGastos = otrosGastos.setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
        setUtilAntImpReserv();
    }

    public BigDecimal getUtilAntImpReserv() {
        return utilAntImpReserv;
    }

    //Utilidad antes de imp y reserva = util op + otros ingresos - otros gastos
    public void setUtilAntImpReserv() {
        this.utilAntImpReserv = utilOperacion.add(otrosIngresos).subtract(otrosGastos).setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
        setReservaLegal();
    }

    public BigDecimal getReservaLegal() {
        return reservaLegal;
    }

    //reserva legarl = util ant de imp y reserv * 0.07
    public void setReservaLegal() {
        this.reservaLegal = utilAntImpReserv.multiply(BigDecimal.valueOf(0.07)).setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
        setUtilAntImpuest();
    }

    public BigDecimal getUtilAntImpuest() {
        return utilAntImpuest;
    }

    //util ant imp = util ant de imp y reserv - reserv legal
    public void setUtilAntImpuest() {
        this.utilAntImpuest = utilAntImpReserv.subtract(reservaLegal).setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
        setImpRenta();
    }

    public BigDecimal getImpRenta() {
        return impRenta;
    }

    //imp renta = util ant del impuesto * 0.30 ó 0.25
    public void setImpRenta() {
//        if(ventas.compareTo(BigDecimal.valueOf(150000.00)) < 1){
        if(BigDecimal.valueOf(150000).compareTo(ventas) < 1){
            this.impRenta = utilAntImpuest.multiply(BigDecimal.valueOf(0.3)).setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
        }else{
            this.impRenta = utilAntImpuest.multiply(BigDecimal.valueOf(0.25)).setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
        }
        setUtilEjerc();
    }

    public BigDecimal getUtilEjerc() {
        return utilEjerc;
    }

    //util ejercicio = util ant impuesto - imp renta
    public void setUtilEjerc() {
        this.utilEjerc = utilAntImpuest.subtract(impRenta).setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
    }
    
    
}
