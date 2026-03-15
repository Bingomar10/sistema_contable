/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package Entidades;

import java.math.BigDecimal;


public class BalanceGeneral {
    private BigDecimal activo;
    private BigDecimal activoC;
    private BigDecimal activoNC;
    private BigDecimal pasivo;
    private BigDecimal pasivoC;
    private BigDecimal pasivoNC;
    private BigDecimal patrimonio;

    public BalanceGeneral() {
    }

    public BalanceGeneral(BigDecimal activo, BigDecimal activoC, BigDecimal activoNC, BigDecimal pasivo, BigDecimal pasivoC, BigDecimal pasivoNC, BigDecimal patrimonio) {
        this.activo = activo;
        this.activoC = activoC;
        this.activoNC = activoNC;
        this.pasivo = pasivo;
        this.pasivoC = pasivoC;
        this.pasivoNC = pasivoNC;
        this.patrimonio = patrimonio;
    }

    public BigDecimal getActivo() {
        return activo;
    }

    public void setActivo(BigDecimal activo) {
        this.activo = activo;
    }

    public BigDecimal getActivoC() {
        return activoC;
    }

    public void setActivoC(BigDecimal activoC) {
        this.activoC = activoC;
    }

    public BigDecimal getActivoNC() {
        return activoNC;
    }

    public void setActivoNC(BigDecimal activoNC) {
        this.activoNC = activoNC;
    }

    public BigDecimal getPasivo() {
        return pasivo;
    }

    public void setPasivo(BigDecimal pasivo) {
        this.pasivo = pasivo;
    }

    public BigDecimal getPasivoC() {
        return pasivoC;
    }

    public void setPasivoC(BigDecimal pasivoC) {
        this.pasivoC = pasivoC;
    }

    public BigDecimal getPasivoNC() {
        return pasivoNC;
    }

    public void setPasivoNC(BigDecimal pasivoNC) {
        this.pasivoNC = pasivoNC;
    }

    public BigDecimal getPatrimonio() {
        return patrimonio;
    }

    public void setPatrimonio(BigDecimal patrimonio) {
        this.patrimonio = patrimonio;
    }
    
    
    
}
