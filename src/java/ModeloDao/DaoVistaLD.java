/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ModeloDao;


import Entidades.Cuentas;
import Entidades.Dettransaccion;
import Entidades.Dettransacciones;
import Entidades.Transaccion;
import HibernateUtil.HibernateUtil;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;


/**
 *
 * @author Admin
 */
public class DaoVistaLD {
     private SessionFactory sesFact;
    private Session ses;
    private Transaction tra;
    private List<Transaccion> trans;
    private List<Dettransaccion> detra;
    
    public DaoVistaLD() {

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
 
     
     public  List<Transaccion> obtenerTrans(int idCiclos) throws HibernateException{
         iniciaOperacion() ;
        trans = new ArrayList();
        try {
            trans = (ArrayList<Transaccion>)  ses.createQuery("select tra from Transaccion tra join tra.ciclos c  where c.idciclo= "+idCiclos+"").list();
 
            
        } catch (HibernateException e) {
            manejaException(e);
            throw  e;
        } finally {
            System.out.println(trans);
            ses.close();
        }
        return trans;
    }
     
      public  List<Dettransaccion> obtnerDetra(long  idTran) throws HibernateException{
         iniciaOperacion() ;
         detra = new ArrayList();
        try {
            detra = (ArrayList<Dettransaccion>)  ses.createQuery("select tra from Dettransaccion  tra join tra.transaccion de  where de.id= "+idTran+"").list();
 
            
        } catch (HibernateException e) {
            manejaException(e);
            throw  e;
        } finally {
            //System.out.println(trans);
            ses.close();
        }
        return detra;
    }
      
       public List<Cuentas> obtenerlistaCuentasmayor(int idCiclos) throws HibernateException {
        List<Cuentas> listaDeObra = null;
        try {
            iniciaOperacion();
            listaDeObra = (List<Cuentas>) ses.createQuery("from Cuentas order by cuenta").list();

        } catch (HibernateException he) {
            System.out.println("Error en :" + he.getMessage());
            manejaException(he);
            throw he;
        } finally {
            System.out.println(listaDeObra);
            ses.close();
        }
        return listaDeObra;
    }
       
        public List<Dettransacciones> obtenerlistaDetalleTransacciones(String codigo,int idCiclos) throws HibernateException {
        List<Dettransacciones> listatras = null;
        try {
            iniciaOperacion();
            listatras = ses.createQuery("select detalle from Dettransacciones  detalle  join detalle.transaccion tra join tra.ciclos  ci  join detalle.cuentas cuenta  where cuenta.cuenta='"+codigo+"' and ci.idciclo="+idCiclos+" order by detalle.id ").list();

        } catch (HibernateException he) {
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
        return listatras;
    }
        
     

}