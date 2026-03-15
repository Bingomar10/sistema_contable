/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ModeloDao;

import Entidades.Dettransaccion;
import Entidades.Transaccion;
import HibernateUtil.HibernateUtil;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;


public class DaoTrasaccion {

    private SessionFactory sesFact;
    private Session ses;
    private Transaction tra;

    private int codigo;
    private int filasAfectadas = 0;

    public DaoTrasaccion(Transaccion tras) {

    }

    public DaoTrasaccion() {
    }

    private void iniciaOperacion() throws HibernateException {
        sesFact = HibernateUtil.getSessionFactory();
        ses = sesFact.openSession();
        tra = ses.beginTransaction();
    }

    private void manejaException(HibernateException he) throws HibernateException {
        tra.rollback();
        throw new HibernateException("Ocrurrio un error en la capa de acceso a datos", he);
    }

    public void GuardarTransacciones(Transaccion tras) throws HibernateException {
        try {
            iniciaOperacion();
            ses.save(tras);
            tra.commit();
        } catch (HibernateException he) {
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
    }

    public Transaccion obtenerTransacciones(Transaccion tras) throws HibernateException {
        try {
            iniciaOperacion();
            tras = (Transaccion) ses.get(Transaccion.class, codigo);

        } catch (HibernateException he) {
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
        return tras;
    }

    public List<Transaccion> obtenerlistaTransacciones() throws HibernateException {
        List<Transaccion> listatras = null;
        try {
            iniciaOperacion();
            listatras = ses.createQuery("from Transaccion a  join a.ciclos where  cierre= 'f'").list();

        } catch (HibernateException he) {
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
        return listatras;
    }
     public List<Transaccion> listaTransacciones() throws HibernateException {
        List<Transaccion> listatras = null;
        try {
            iniciaOperacion();
            listatras = ses.createQuery("select tra from Transaccion tra  join tra.ciclos ci where  ci.cierre='f'").list();

        } catch (HibernateException he) {
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
        return listatras;
    }
     public List<Transaccion> listaTransaccionesTodas() throws HibernateException {
        List<Transaccion> listatras = null;
        try {
            iniciaOperacion();
            listatras = ses.createQuery("select tra from Transaccion tra  order by tra.id desc").list();            

        } catch (HibernateException he) {
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
        return listatras;
    }
    public List<Transaccion> obtenerlistaTransaccionesDelDia(String fecha) throws HibernateException {
        List<Transaccion> listatras = null;
        try {
            iniciaOperacion();
            listatras = ses.createQuery("select a from Transaccion a  join a.ciclos where  cierre= 'f' and  fecha='"+fecha+"'").list();

        } catch (HibernateException he) {
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
        return listatras;
    }
     public List<Transaccion> listaTrasCuentaMayor() throws HibernateException {
        List<Transaccion> listatras = null;
        try {
            iniciaOperacion();
            listatras = ses.createQuery("select detalle from Cuentas cuen  join cuen.dettransaccions detalle   join detalle.transaccion tra  join tra.ciclos ci  where ci.cierre  = 'f' order by cuen.nivel").list();

        } catch (HibernateException he) {
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
        return listatras;
    }

}
