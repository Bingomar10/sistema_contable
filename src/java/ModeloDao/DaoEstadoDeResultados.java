/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ModeloDao;

import Entidades.EstadoDeResultados;
import HibernateUtil.HibernateUtil;
import java.math.BigDecimal;
import java.math.BigInteger;
import java.math.RoundingMode;
import java.util.ArrayList;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;


public class DaoEstadoDeResultados {
    private SessionFactory sesFact;
    private Session ses;
    private Transaction tra;
    private BigDecimal total;
    private EstadoDeResultados estadoResultados;
    public BigDecimal inveFinal ;
    private int idCiclo;

    public DaoEstadoDeResultados() {
        DaoCiclos dC = new DaoCiclos();
        idCiclo =  dC.obteCicloActual().getIdciclo();
        inveFinal = new BigDecimal(BigInteger.ZERO);
    }

    private void iniciaOperacion() throws HibernateException {
        sesFact = HibernateUtil.getSessionFactory();
        ses = sesFact.openSession();
        tra = ses.beginTransaction();
    }

    private void manejaException(HibernateException he) throws HibernateException {
        tra.rollback();
        throw new HibernateException("Ocrurrio un error en la capa de acceso a datos" + he.getMessage(), he);
    }
    
    public BigDecimal obtCuentDeudor(String codigo) throws HibernateException {
        BigDecimal total = BigDecimal.ZERO;
        String resultado ;
        try {
            iniciaOperacion();//SELECT str(sum(det.abono - det.cargo)) FROM Dettransacciones as det join det.cuentas as c join det.transaccion as tran join tran.ciclos as cic where c.cuenta = '21 01' and cic.id = '3'
            resultado = (String) ses.createQuery(" SELECT str(sum(det.cargo - det.abono)) FROM Dettransacciones as det join det.cuentas as c join det.transaccion as tran join tran.ciclos as cic where c.cuenta = '"+codigo+"' and cic.id = '"+idCiclo+"' ").list().get(0);
            System.out.println(resultado);
            if(resultado != null){
                total = BigDecimal.valueOf(Double.parseDouble(resultado));
            }
            total = total.setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
        } catch (HibernateException he) {
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
        return total;
    }
    
    public BigDecimal obtCuentAcreedor(String codigo) throws HibernateException {
        BigDecimal total = BigDecimal.ZERO;
        String resultado ;
        try {
            iniciaOperacion();
            resultado = (String) ses.createQuery("SELECT str(sum(det.abono - det.cargo)) FROM Dettransacciones as det join det.cuentas as c join det.transaccion as tran join tran.ciclos as cic where c.cuenta = '"+codigo+"' and cic.id = '"+idCiclo+"' ").list().get(0);
            if(resultado!=null){
                total = BigDecimal.valueOf(Double.parseDouble(resultado));
            }
            total = total.setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
        } catch (HibernateException he) {
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
        return total;
    }
    
    public EstadoDeResultados llenarEstadoResult (EstadoDeResultados estResul,BigDecimal inveFin){
        estadoResultados = estResul;
//        estadoResultados.setVentas(obtCuentAcreedor("ventas"));//ventas
        estadoResultados.setVentas(obtCuentAcreedor("51 01"));//ventas
        estadoResultados.setRebVentas(obtCuentDeudor("41 04"));
        estadoResultados.setDevVentas(obtCuentDeudor("41 03"));
        //ventas netas
        //costo ventas -
        
        estadoResultados.setCompras(obtCuentDeudor("41 01"));
        estadoResultados.setGastoCompra(obtCuentDeudor("41 02"));
        //compras totales
        estadoResultados.setRebCompra(obtCuentAcreedor("51 03"));
        estadoResultados.setDevCompra(obtCuentAcreedor("51 02"));
        //compras netas
        estadoResultados.setInventInicial(obtCuentDeudor("11 06"));
        //mercaderia disponible
        estadoResultados.setInventFinal(inveFin);
        
        //utilidad bruta
        //gasto de operacion
        estadoResultados.setGastoAdmon(obtCuentDeudor("43 02"));
        estadoResultados.setGastoVenta(obtCuentDeudor("43 01"));
        estadoResultados.setGastoFinanciero(obtCuentDeudor("43 03"));
        //utilidad de operacion =
        estadoResultados.setOtrosIngresos(obtCuentAcreedor("52 03"));
        estadoResultados.setOtrosGastos(obtCuentDeudor("43 04"));
//        estadoResultados.setUtilAntImpReserv(utilAntImpReserv);
//        estadoResultados.setReservaLegal(reservaLegal);
//        estadoResultados.setUtilAntImpuest(utilAntImpuest);
//        estadoResultados.setImpRenta(0.30);
//        estadoResultados.setImpRenta(impRenta);
//        estadoResultados.setUtilEjerc(utilEjerc);
        return estadoResultados;
    }
    
    private BigDecimal convert(Double num){
        return new BigDecimal(num);
    }

    public BigDecimal getInveFinal() {
        return inveFinal;
    }

    public void setInveFinal(BigDecimal inveFinal) {
        this.inveFinal = inveFinal;
    }
    
}
