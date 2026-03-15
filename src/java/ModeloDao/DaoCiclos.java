/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ModeloDao;

import Entidades.Ciclos;
import Entidades.Cuentas;
import Entidades.Dettransaccion;
import HibernateUtil.HibernateUtil;
import java.math.BigDecimal;
import java.util.ArrayList;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;


public class DaoCiclos {

    private SessionFactory sesFact;
    private Session ses;
    private Transaction tra;

    public DaoCiclos() {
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

    public Ciclos obteCicloActual() {
        ArrayList<Ciclos> lstCiclo = new ArrayList<>();
        try {
            iniciaOperacion();
            lstCiclo = (ArrayList<Ciclos>) ses.createQuery(" from Ciclos c order by c.idciclo desc ").list();
        } catch (HibernateException e) {
            manejaException(e);
            throw e;
        } finally {
            ses.close();
        }
        return lstCiclo.get(0);
    }

    public void EliminarTablas() {
        try {
            iniciaOperacion();
            ses.createQuery(" SELECT pg_terminate_backend(pg_stat_activity.pid)\n"
                    + "FROM pg_stat_activity\n"
                    + "WHERE pg_stat_activity.datname = 'sic1'\n"
                    + "AND pid <> pg_backend_pid();\n"
                    + "\n"
                    + "DROP TABLE \"ciclos\" ").list();
        } catch (HibernateException e) {
            manejaException(e);
            throw e;
        } finally {
            ses.close();
        }
    }

    public void modificarEstadoCierre() throws HibernateException {
        Ciclos ciclo = obteCicloActual();
        ciclo.setCierre(Boolean.TRUE);
        try {
            iniciaOperacion();
            ses.update(ciclo);
            tra.commit();
        } catch (HibernateException he) {
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
    }

    public void modificarInventFin(BigDecimal inveFin) throws HibernateException {
        Ciclos ciclo = obteCicloActual();
        ciclo.setInventariofinal(inveFin);
        try {
            iniciaOperacion();
            ses.update(ciclo);
            tra.commit();
        } catch (HibernateException he) {
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
    }

    public BigDecimal obteInventFin() {
        ArrayList<Ciclos> lstCiclo = new ArrayList<>();
        try {
            iniciaOperacion();
            lstCiclo = (ArrayList<Ciclos>) ses.createQuery(" from Ciclos c order by c.idciclo desc ").list();
        } catch (HibernateException e) {
            manejaException(e);
            throw e;
        } finally {
            ses.close();
        }
        return lstCiclo.get(0).getInventariofinal();
    }
}
