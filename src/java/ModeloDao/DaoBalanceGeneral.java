/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ModeloDao;

import Entidades.BalanceGeneral;
import Entidades.Cuentas;
import Entidades.Dettransacciones;
import HibernateUtil.HibernateUtil;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;


public class DaoBalanceGeneral {
    private SessionFactory sesFact;
    private Session ses;
    private Transaction tra;
    private BigDecimal total;
    private BalanceGeneral balanceGeneral;
    private int idCiclo;
    
    public DaoBalanceGeneral() {
        balanceGeneral = new BalanceGeneral();
        DaoCiclos dC = new DaoCiclos();
        idCiclo =  dC.obteCicloActual().getIdciclo();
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
    
    public ArrayList<Cuentas> obteCuenActiCorr(){
        ArrayList<Cuentas> listaCuentasAct = new ArrayList<>();
        try {
            iniciaOperacion();
            listaCuentasAct = (ArrayList<Cuentas>) ses.createQuery(" select c from Dettransacciones as det join det.transaccion as t join t.ciclos as cic join det.cuentas as c where lower(c.cuenta) like '11%' and nivel = 3 and c.rcuenta = 'f' and cic.idciclo = '"+idCiclo+"' group by c.cuenta ").list();
        } catch (HibernateException e) {
            manejaException(e);
            throw  e;
        } finally {
            ses.close();
        }
        return listaCuentasAct;
    }
    public ArrayList<Cuentas> obteCuenRPasiCorr(){//se resta a los activo en el balance 
        ArrayList<Cuentas> listaCuentasAct = new ArrayList<>();
        try {
            iniciaOperacion();
            listaCuentasAct = (ArrayList<Cuentas>) ses.createQuery(" select c from Dettransacciones as det join det.transaccion as t join t.ciclos as cic join det.cuentas as c where lower(c.cuenta) like '21%' and nivel = 3 and c.rcuenta = 't' and cic.idciclo = '"+idCiclo+"' group by c.cuenta ").list();
        } catch (HibernateException e) {
            manejaException(e);
            throw  e;
        } finally {
            ses.close();
        }
        return listaCuentasAct;
    }
    
    public ArrayList<Cuentas> obteCuenActiNoCorr(){
        ArrayList<Cuentas> listaCuentasAct = new ArrayList<>();
        try {
            iniciaOperacion();
            listaCuentasAct = (ArrayList<Cuentas>) ses.createQuery(" select c from Dettransacciones as det join det.transaccion as t join t.ciclos as cic join det.cuentas as c where lower(c.cuenta) like '12%' and nivel = 3 and c.rcuenta = 'f' and cic.idciclo = '"+idCiclo+"' group by c.cuenta ").list();
        } catch (HibernateException e) {
            manejaException(e);
            throw  e;
        } finally {
            ses.close();
        }
        return listaCuentasAct;
    }
    public ArrayList<Cuentas> obteCuenRPasiNoCorr(){//se resta a los activo en el balance 
        ArrayList<Cuentas> listaCuentasAct = new ArrayList<>();
        try {
            iniciaOperacion();
            listaCuentasAct = (ArrayList<Cuentas>) ses.createQuery(" select c from Dettransacciones as det join det.transaccion as t join t.ciclos as cic join det.cuentas as c where lower(c.cuenta) like '22%' and nivel = 3 and c.rcuenta = 't' and cic.idciclo = '"+idCiclo+"' group by c.cuenta ").list();
        } catch (HibernateException e) {
            manejaException(e);
            throw  e;
        } finally {
            ses.close();
        }
        return listaCuentasAct;
    }
    
    
    public ArrayList<Cuentas> obteCuentPasivoCorr(){
        ArrayList<Cuentas> listaCuentaPasivo = new ArrayList<>();
        try {
            iniciaOperacion();
            listaCuentaPasivo = (ArrayList<Cuentas>) ses.createQuery(" select c from Dettransacciones as det join det.transaccion as t join t.ciclos as cic join det.cuentas as c where lower(c.cuenta) like '21%' and nivel = 3 and c.rcuenta = 'f' and cic.idciclo = '"+idCiclo+"' group by c.cuenta ").list();
        } catch (HibernateException e) {
            manejaException(e);
            throw  e;
        } finally {
            ses.close();
        }
        return listaCuentaPasivo;
    }
    public ArrayList<Cuentas> obteCuenRActiCorr(){//se resta a los activo en el balance 
        ArrayList<Cuentas> listaCuentasAct = new ArrayList<>();
        try {
            iniciaOperacion();
            listaCuentasAct = (ArrayList<Cuentas>) ses.createQuery(" select c from Dettransacciones as det join det.transaccion as t join t.ciclos as cic join det.cuentas as c where lower(c.cuenta) like '11%' and nivel = 3 and c.rcuenta = 't' and cic.idciclo = '"+idCiclo+"' group by c.cuenta ").list();
        } catch (HibernateException e) {
            manejaException(e);
            throw  e;
        } finally {
            ses.close();
        }
        return listaCuentasAct;
    }
    
    public ArrayList<Cuentas> obteCuentPasivoNoCorr(){
        ArrayList<Cuentas> listaCuentaPasivo = new ArrayList<>();
        try {
            iniciaOperacion();
            listaCuentaPasivo = (ArrayList<Cuentas>) ses.createQuery(" select c from Dettransacciones as det join det.transaccion as t join t.ciclos as cic join det.cuentas as c where lower(c.cuenta) like '22%' and nivel = 3 and c.rcuenta = 'f' and cic.idciclo = '"+idCiclo+"' group by c.cuenta ").list();
        } catch (HibernateException e) {
            manejaException(e);
            throw  e;
        } finally {
            ses.close();
        }
        return listaCuentaPasivo;
    }
    public ArrayList<Cuentas> obteCuenRActiNoCorr(){//se resta a los activo en el balance 
        ArrayList<Cuentas> listaCuentasAct = new ArrayList<>();
        try {
            iniciaOperacion();
            listaCuentasAct = (ArrayList<Cuentas>) ses.createQuery(" select c from Dettransacciones as det join det.transaccion as t join t.ciclos as cic join det.cuentas as c where lower(c.cuenta) like '12%' and nivel = 3 and c.rcuenta = 't' and cic.idciclo = '"+idCiclo+"' group by c.cuenta ").list();
        } catch (HibernateException e) {
            manejaException(e);
            throw  e;
        } finally {
            ses.close();
        }
        return listaCuentasAct;
    }
    
    public ArrayList<Cuentas> obteCuentPatrimonio(){
        ArrayList<Cuentas> listaCuentaPatrimonio = new ArrayList<>();
        try {
            iniciaOperacion();
            listaCuentaPatrimonio = (ArrayList<Cuentas>) ses.createQuery(" select c from Dettransacciones as det join det.transaccion as t join t.ciclos as cic join det.cuentas as c where lower(c.cuenta) like '3%' and nivel = 3 and c.rcuenta = 'f' and cic.idciclo = '"+idCiclo+"' group by c.cuenta ").list();
        } catch (HibernateException e) {
            manejaException(e);
            throw  e;
        } finally {
            ses.close();
        }
        return listaCuentaPatrimonio;
    }
      
    public BigDecimal obtCuentDeudor(String codigo) throws HibernateException {
        ArrayList<String> listaD = new ArrayList();
        BigDecimal total = BigDecimal.ZERO;
        try {
            iniciaOperacion();
            listaD =  (ArrayList<String>) ses.createQuery(" select str(sum(det.cargo - det.abono)) from Dettransacciones as det join det.cuentas as c join det.transaccion as tran join tran.ciclos as cic where c.cuenta = '"+codigo+"' and cic.id = '"+idCiclo+"' ").list();
            if(listaD.size() > 0 ){
                total = BigDecimal.valueOf(Double.parseDouble(listaD.get(0)));
            }
            total = total.setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
//            if(!listaD.isEmpty())total = BigDecimal.valueOf(Double.parseDouble(listaD.get(0)));
        } catch (HibernateException he) {
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
        return total;
    }
    
    public BigDecimal obtCuentAcreedor(String codigo) throws HibernateException {
        ArrayList<String> listaA = new ArrayList();
        BigDecimal total = BigDecimal.ZERO;
        try {
            iniciaOperacion();
            listaA =  (ArrayList<String>) ses.createQuery(" select str(sum(det.abono - det.cargo)) from Dettransacciones as det join det.cuentas as c join det.transaccion as tran join tran.ciclos as cic where c.cuenta = '"+codigo+"' and cic.id = '"+idCiclo+"' ").list();
            if(listaA.size() > 0 ){
                total = BigDecimal.valueOf(Double.parseDouble(listaA.get(0)));
            }
            total = total.setScale(2, RoundingMode.HALF_UP);//aproxima a dos decimales
//            if(!listaA.isEmpty())total = BigDecimal.valueOf(Double.parseDouble(listaA.get(0)));
        } catch (HibernateException he) {
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
        return total;
    }
    
    
    
    private BigDecimal convert(Double num){
        return new BigDecimal(num);
    }
}
