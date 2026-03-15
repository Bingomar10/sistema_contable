/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ModeloDao;

import Entidades.Cuentas;
import Entidades.Dettransaccion;
import Entidades.Transaccion;
import HibernateUtil.HibernateUtil;
import java.util.Date;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;


public class DaoDetalleTransaccion {

    private SessionFactory sesFact;
    private Session ses;
    private Transaction tra;

    public DaoDetalleTransaccion() {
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

    public void GuardarDetalleTransacciones(Dettransaccion detras) throws HibernateException {
        try {
            iniciaOperacion();
            ses.save(detras);
            tra.commit();
        } catch (HibernateException he) {
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
    }

    public List<Dettransaccion> obtenerlistaDetalleTrasCuenta(String codigo) throws HibernateException {
        List<Dettransaccion> listatras = null;
        try {
            iniciaOperacion();
            listatras = ses.createQuery("select  detalle  from Cuentas cuen  left join cuen.dettransaccions   detalle  left join detalle.transaccion tra left join tra.ciclos  ci  where ci.cierre='f' and cuen.cuenta='" + codigo + "' order by detalle.id").list();

        } catch (HibernateException he) {
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
        return listatras;
    }
    

   

    public List<Dettransaccion> obtenerlistaDetalleTransacciones() throws HibernateException {
        List<Dettransaccion> listatras = null;
        try {
            iniciaOperacion();
            listatras = ses.createQuery("from Dettransaccion  detalle  join detalle.transaccion tra join tra.ciclos  ci  where ci.cierre='f'").list();

        } catch (HibernateException he) {
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
        return listatras;
    }

    public List<Dettransaccion> obtenerlistaDetalleTransaccionesDelDia(String fecha) throws HibernateException {
        List<Dettransaccion> listatras = null;
        try {
            iniciaOperacion();
            listatras = ses.createQuery("select detalle from Dettransaccion  detalle  join detalle.transaccion tra join tra.ciclos  ci  where ci.cierre='f' and tra.fecha='" + fecha + "' order by detalle.cargo desc").list();

        } catch (HibernateException he) {
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
        return listatras;
    }
    public List<Cuentas> obtenerlistaDetalleNiveles() throws HibernateException {
        List<Cuentas> listatras = null;
        try {
            iniciaOperacion();
            listatras = ses.createQuery("select cuen  from Dettransaccion  detalle  join detalle.cuentas cuen  join detalle.transaccion tra join tra.ciclos  ci  where ci.cierre='f'  order by  cuen.nivel desc").list();

        } catch (HibernateException he) {
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
        return listatras;
    }

    public List<Dettransaccion> obtenerlista() throws HibernateException {
        List<Dettransaccion> listatras = null;
        try {
            iniciaOperacion();
            listatras = ses.createQuery("select de from Dettransaccion  de join de.transaccion tra  join tra.ciclos ci where  ci.cierre='f'").list();

        } catch (HibernateException he) {
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
        return listatras;
    }
        public List<Dettransaccion> obtenerlistaCompleta() throws HibernateException {
        List<Dettransaccion> listatras = null;
        try {
            iniciaOperacion();
            listatras = ses.createQuery("select de from Dettransaccion  de  order by id desc").list();

        } catch (HibernateException he) {
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
        return listatras;
    }
}
