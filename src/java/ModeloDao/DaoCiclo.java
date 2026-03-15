/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ModeloDao;

import Entidades.Ciclos;
import Entidades.Cuentas;
import HibernateUtil.HibernateUtil;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;


public class DaoCiclo {
    
    private SessionFactory sesFact;
    private Session ses;
    private Transaction tra;
 
   
    public DaoCiclo() {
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

    public void GuardarCiclos(Ciclos c) throws HibernateException {
        try {
            iniciaOperacion();
            ses.save(c);
            tra.commit();
        } catch (HibernateException he) {
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
    }
   
    public List<Ciclos> ListaCiclos() throws HibernateException {
        List<Ciclos> listaDeCiclo = null;
        try {
            iniciaOperacion();
            listaDeCiclo = (List<Ciclos>) ses.createQuery("from Ciclos  where cierre='f'").list();

        } catch (HibernateException he) {
            System.out.println("Error en :" + he.getMessage());
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
        return listaDeCiclo;
    }       
    
    public List<Ciclos> ListaCiclosTodos() throws HibernateException {
        List<Ciclos> listaDeCiclo = null;
        try {
            iniciaOperacion();
            listaDeCiclo = (List<Ciclos>) ses.createQuery("from Ciclos order by idciclo asc").list();

        } catch (HibernateException he) {
            System.out.println("Error en :" + he.getMessage());
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
        return listaDeCiclo;
    }
     public List<Ciclos> ListaCiclosTodosFecha() throws HibernateException {
        List<Ciclos> listaDeCiclo = null;
        try {
            iniciaOperacion();
            listaDeCiclo = (List<Ciclos>) ses.createQuery("from Ciclos  where cierre='t' order by inicio desc").list();

        } catch (HibernateException he) {
            System.out.println("Error en :" + he.getMessage());
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
        return listaDeCiclo;
    }
     public List<Ciclos> ListaCiclos1() throws HibernateException {
        List<Ciclos> listaDeCiclo = null;
        try {
            iniciaOperacion();
            listaDeCiclo = (List<Ciclos>) ses.createQuery("from Ciclos order by idciclo desc").list();

        } catch (HibernateException he) {
            System.out.println("Error en :" + he.getMessage());
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
        return listaDeCiclo;
    }
}
