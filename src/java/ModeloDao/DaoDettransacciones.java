/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ModeloDao;

import Entidades.Cuentas;
import Entidades.Dettransacciones;
import HibernateUtil.HibernateUtil;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;


public class DaoDettransacciones {
    private SessionFactory sesFact;
    private Session ses;
    private Transaction tra;
    private int idCiclo;

    public DaoDettransacciones() {
        DaoCiclos dC = new DaoCiclos();
        idCiclo =  dC.obteCicloActual().getIdciclo();
//        balanceGeneral = new BalanceGeneral();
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
    
    public void guardarDettransacciones(Dettransacciones tranSacns) throws HibernateException {
        try {
            iniciaOperacion();
            ses.save(tranSacns);
            tra.commit();
        } catch (HibernateException he) {
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
    }
    
    public BigDecimal obtCuentDeudor(String codigo) throws HibernateException {
        BigDecimal total = BigDecimal.ZERO;
        String resultado ;
        try {
            iniciaOperacion();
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
    
    public BigDecimal obteTotaCarg(String codigo) throws HibernateException {
        BigDecimal total = BigDecimal.ZERO;
        String resultado ;
        try {
            iniciaOperacion();
            resultado = (String) ses.createQuery("SELECT str(sum(det.cargo)) FROM Dettransacciones as det join det.cuentas as c join det.transaccion as tran join tran.ciclos as cic where c.cuenta = '"+codigo+"' and cic.id = '"+idCiclo+"' ").list().get(0);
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
    
    public BigDecimal obteTotaAbon(String codigo) throws HibernateException {
        BigDecimal total = BigDecimal.ZERO;
        String resultado ;
        try {
            iniciaOperacion();
            resultado = (String) ses.createQuery("SELECT str(sum(det.abono)) FROM Dettransacciones as det join det.cuentas as c join det.transaccion as tran join tran.ciclos as cic where c.cuenta = '"+codigo+"' and cic.id = '"+idCiclo+"' ").list().get(0);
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
    
    public int obteUltimID(){
        ArrayList<Integer> ids = new ArrayList();
        int id =0;
        try {
            iniciaOperacion();
            ids = (ArrayList<Integer>) ses.createQuery(" select trans.id from Dettransacciones trans order by trans.id desc ").list();
           id = ids.get(0);
        } catch (HibernateException e) {
            manejaException(e);
            throw  e;
        } finally {
            ses.close();
        }
        return id;
    }
    
    public  void llenarTablaDettransacciones (Dettransacciones dtrans ){
        Dettransacciones dtra = dtrans;
        DaoCuenta daoC = new DaoCuenta();
        DaoDettransacciones daoDetallesTras = new DaoDettransacciones();
        
//        if(hija){
//            dtra.setCuentas(daoC.obtenerCuenta(dtra.getCuentas().getCpadre()));
//        }else{
//            dtra.setCuentas(dtra.getCuentas());
//        }
        
        while (dtra.getCuentas().getNivel() >= 2) {//GENERAR CUENTAS EXTRAS PARA MAYOR Y BALANCE Y ESTADO DE RESULTADO
            dtra.setId(daoDetallesTras.obteUltimID()+1);
            daoDetallesTras.guardarDettransacciones(dtra);
            if (dtra.getCuentas().getNivel() > 2) {
                dtra.setCuentas(daoC.obtenerCuenta(dtra.getCuentas().getCpadre()));
            } else {
                dtra.getCuentas().setNivel(1);
                System.out.println(dtra.getCuentas().getNivel());
            }
        }
        
    }
    
    
    public List<Cuentas> lstaCuenDeud (){
        List<Cuentas> lstCuentD = new ArrayList();
        try {
            iniciaOperacion();
            lstCuentD = (ArrayList<Cuentas>) ses.createQuery(" select c from Dettransacciones as det join det.transaccion as t join t.ciclos as cic join det.cuentas as c where c.saldo = 'DEUDORA' and nivel = '3' and c.rcuenta = 'f' and cic.idciclo = '"+idCiclo+"' group by c.cuenta  ").list();
        } catch (HibernateException e) {
            manejaException(e);
            throw  e;
        } finally {
            ses.close();
        }
        return lstCuentD;
    }
    
    public List<Cuentas> lstaCuenRDeud (){//SALDO ACREEDOR
        List<Cuentas> lstCuentD = new ArrayList();
        try {
            iniciaOperacion();
            lstCuentD = (ArrayList<Cuentas>) ses.createQuery(" select c from Dettransacciones as det join det.transaccion as t join t.ciclos as cic join det.cuentas as c where c.saldo = 'ACREEDORA' and nivel = '3' and c.rcuenta = 't' and cic.idciclo = '"+idCiclo+"' group by c.cuenta  ").list();
        } catch (HibernateException e) {
            manejaException(e);
            throw  e;
        } finally {
            ses.close();
        }
        return lstCuentD;
    }
    
    public List<Cuentas> lstaCuentAcreed (){
        List<Cuentas> lstCuentA = new ArrayList();
        try {
            iniciaOperacion();
            lstCuentA = (ArrayList<Cuentas>) ses.createQuery(" select c from Dettransacciones as det join det.transaccion as t join t.ciclos as cic join det.cuentas as c where c.saldo = 'ACREEDORA' and nivel = '3' and c.rcuenta = 'f' and cic.idciclo = '"+idCiclo+"' group by c.cuenta  ").list();
        } catch (HibernateException e) {
            manejaException(e);
            throw  e;
        } finally {
            ses.close();
        }
        return lstCuentA;
    }
    
    public List<Cuentas> lstaCuentRAcreed (){//SALDO DEUDOR
        List<Cuentas> lstCuentA = new ArrayList();
        try {
            iniciaOperacion();
            lstCuentA = (ArrayList<Cuentas>) ses.createQuery(" select c from Dettransacciones as det join det.transaccion as t join t.ciclos as cic join det.cuentas as c where c.saldo = 'DEUDORA' and nivel = '3' and c.rcuenta = 't' and cic.idciclo = '"+idCiclo+"' group by c.cuenta  ").list();
        } catch (HibernateException e) {
            manejaException(e);
            throw  e;
        } finally {
            ses.close();
        }
        return lstCuentA;
    }
    
}