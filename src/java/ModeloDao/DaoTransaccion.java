/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ModeloDao;

import Entidades.Transaccion;
import HibernateUtil.HibernateUtil;
import java.util.ArrayList;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;


public class DaoTransaccion {
    private SessionFactory sesFact;
    private Session ses;
    private Transaction tra;
    private int idCiclo;
    
    public DaoTransaccion() {
        DaoCiclos c = new DaoCiclos();
        this.idCiclo = c.obteCicloActual().getIdciclo();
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
    
     public void GuardarDettransaccion(Transaccion tran) throws HibernateException {
        try {
            iniciaOperacion();
            ses.save(tran);
            tra.commit();
        } catch (HibernateException he) {
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
    }
     
     public int obteUltimPart(){
        ArrayList<Integer> part = new ArrayList();
         int partida=0;
        try {
            iniciaOperacion();
            part = (ArrayList<Integer>) ses.createQuery(" select tra.partida from Transaccion tra join tra.ciclos c  where c.idciclo = '"+idCiclo+"' order by tra.partida desc ").list();
           partida = part.get(0);
            
        } catch (HibernateException e) {
            manejaException(e);
            throw  e;
        } finally {
            ses.close();
        }
        return partida;
    }
     
     public int obteUltimPartCicloAnt(){
        ArrayList<Integer> part = new ArrayList();
         int partida=0;
         int cicl = idCiclo -1;
        try {
            iniciaOperacion();
            part = (ArrayList<Integer>) ses.createQuery(" select tra.partida from Transaccion tra join tra.ciclos c  where c.idciclo = '"+cicl+"' order by tra.partida desc ").list();
           partida = part.get(0);
            
        } catch (HibernateException e) {
            manejaException(e);
            throw  e;
        } finally {
            ses.close();
        }
        return partida;
    }
     
    public Long obteUltimID(){
        ArrayList<Long> ids = new ArrayList();
        long id =0;
        try {
            iniciaOperacion();
            ids = (ArrayList<Long>) ses.createQuery(" select tra.id from Transaccion tra order by tra.id desc ").list();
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
