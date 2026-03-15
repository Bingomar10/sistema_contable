/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ModeloDao;

import Entidades.Dettransaccion;
import Entidades.Dettransacciones;
import Entidades.Transaccion;
import HibernateUtil.HibernateUtil;
import java.util.Date;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;


public class DaoDetalleTransacciones {

    private SessionFactory sesFact;
    private Session ses;
    private Transaction tra;

    public DaoDetalleTransacciones() {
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

    public void GuardarDetalleTransacciones(Dettransacciones detras) throws HibernateException {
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

    
    

   

    public List<Dettransacciones> obtenerlistaDetalleTransacciones(String codigo) throws HibernateException {
        List<Dettransacciones> listatras = null;
        try {
            iniciaOperacion();
            listatras = ses.createQuery("select detalle from Dettransacciones  detalle  join detalle.transaccion tra join tra.ciclos  ci  join detalle.cuentas cuenta   where ci.cierre='f'  and cuenta.cuenta='"+codigo+"' order by detalle.id ").list();

        } catch (HibernateException he) {
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
        return listatras;
    }


    public List<Dettransacciones> obtenerlista() throws HibernateException {
        List<Dettransacciones> listatras = null;
        try {
            iniciaOperacion();
            listatras = ses.createQuery("from Dettransacciones order by id desc").list();

        } catch (HibernateException he) {
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
        return listatras;
    }
}
