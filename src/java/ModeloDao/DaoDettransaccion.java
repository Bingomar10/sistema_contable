/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ModeloDao;

import Entidades.Cuentas;
import Entidades.Dettransaccion;
import HibernateUtil.HibernateUtil;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;


public class DaoDettransaccion {
    private SessionFactory sesFact;
    private Session ses;
    private Transaction tra;
    private Dettransaccion detT;
    private int idCiclo;
    private DaoTransaccion daoTran;
    
    public DaoDettransaccion() {
        daoTran = new DaoTransaccion();
        DaoCiclos dC = new DaoCiclos();
        idCiclo =  dC.obteCicloActual().getIdciclo();
        detT = new Dettransaccion();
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
    
    public void GuardarDettransaccion(Dettransaccion detT) throws HibernateException {
        try {
            iniciaOperacion();
            ses.save(detT);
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
            iniciaOperacion();//SELECT str(sum(det.cargo - det.abono)) FROM Dettransacciones as det join det.cuentas as c join det.transaccion as tran join tran.ciclos as cic where c.cuenta = '"+codigo+"' and cic.id = '"+idCiclo+"'
            resultado = (String) ses.createQuery("SELECT str(sum(det.cargo - det.abono)) FROM Dettransaccion as det join det.cuentas as c join det.transaccion as tran join tran.ciclos as cic where c.cuenta = '"+codigo+"' and cic.id = '"+idCiclo+"' ").list().get(0);
            if(resultado!=null ){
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
            iniciaOperacion();//SELECT str(sum(det.cargo - det.abono)) FROM Dettransacciones as det join det.cuentas as c join det.transaccion as tran join tran.ciclos as cic where c.cuenta = '"+codigo+"' and cic.id = '"+idCiclo+"'
            resultado = (String) ses.createQuery("SELECT str(sum(det.abono - det.cargo)) FROM Dettransaccion as det join det.cuentas as c join det.transaccion as tran join tran.ciclos as cic where c.cuenta = '"+codigo+"' and cic.id = '"+idCiclo+"' ").list().get(0);
            if(resultado!=null ){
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
    
    public ArrayList<Cuentas> obtLstaCuentCierre() throws HibernateException {
        ArrayList<Cuentas> lstCuents = new ArrayList();
        try {
            iniciaOperacion();
            lstCuents = (ArrayList<Cuentas>) ses.createQuery(" SELECT c FROM Dettransaccion as det join det.cuentas as c join det.transaccion as tran join tran.ciclos as cic where cic.id = '"+idCiclo+"' and c.cuenta like '1%' or c.cuenta like '2%' or c.cuenta like '3%' group by c.cuenta ").list();
        } catch (HibernateException he) {
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
        return lstCuents;
    }
    
    public ArrayList<Cuentas> obtLstaCuentApert() throws HibernateException {
        ArrayList<Cuentas> lstCuents = new ArrayList();
        try {
            iniciaOperacion();
            int ciclo = idCiclo-1;
            lstCuents = (ArrayList<Cuentas>) ses.createQuery(" SELECT c FROM Dettransaccion as det join det.cuentas as c join det.transaccion as tran join tran.ciclos as cic where cic.id = '"+ciclo+"' and tran.partida='"+daoTran.obteUltimPartCicloAnt()+"' group by c.cuenta ").list();
        } catch (HibernateException he) {
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
        return lstCuents;
    }
    //
    public BigDecimal obtCuentDeudorApert(String codigo) throws HibernateException {
        BigDecimal total = BigDecimal.ZERO;
        String resultado ;
        int ciclo = idCiclo-1;
        try {
            iniciaOperacion();//SELECT str(sum(det.cargo - det.abono)) FROM Dettransacciones as det join det.cuentas as c join det.transaccion as tran join tran.ciclos as cic where c.cuenta = '"+codigo+"' and cic.id = '"+idCiclo+"'
            resultado = (String) ses.createQuery(" SELECT str(sum(det.cargo)) FROM Dettransaccion as det join det.cuentas as c join det.transaccion as tran join tran.ciclos as cic where c.cuenta = '"+codigo+"' and cic.id = '"+ciclo+"' and tran.partida = '"+daoTran.obteUltimPartCicloAnt()+"' ").list().get(0);
            if(resultado!=null ){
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
    
    public BigDecimal obtCuentAcreedorApert(String codigo) throws HibernateException {
        BigDecimal total = BigDecimal.ZERO;
        String resultado ;
        int ciclo = idCiclo-1;
        try {
            iniciaOperacion();//SELECT str(sum(det.cargo - det.abono)) FROM Dettransacciones as det join det.cuentas as c join det.transaccion as tran join tran.ciclos as cic where c.cuenta = '"+codigo+"' and cic.id = '"+idCiclo+"'
            resultado = (String) ses.createQuery("SELECT str(sum(det.abono)) FROM Dettransaccion as det join det.cuentas as c join det.transaccion as tran join tran.ciclos as cic where c.cuenta = '"+codigo+"' and cic.id = '"+ciclo+"' and tran.partida = '"+daoTran.obteUltimPartCicloAnt()+"'  ").list().get(0);
            if(resultado!=null ){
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
    
    public Long obteUltimID(){
        ArrayList<Long> ids = new ArrayList();
        long id =0;
        try {
            iniciaOperacion();
            ids = (ArrayList<Long>) ses.createQuery(" select tra.id from Dettransaccion tra order by tra.id desc ").list();
           id = ids.get(0);
        } catch (HibernateException e) {
            manejaException(e);
            throw  e;
        } finally {
            ses.close();
        }
        return id;
    }
}
