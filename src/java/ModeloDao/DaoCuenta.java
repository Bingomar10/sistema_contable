/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ModeloDao;

import Entidades.Cuentas;
import HibernateUtil.HibernateUtil;
import java.util.ArrayList;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;


public class DaoCuenta {

    private SessionFactory sesFact;
    private Session ses;
    private Transaction tra;
 
    private int codigo;
    private int filasAfectadas = 0;

    Cuentas cuenta = new Cuentas();

    public DaoCuenta(Cuentas cuenta) {
        this.cuenta = cuenta;
    }

    public DaoCuenta(int codigo) {
        this.codigo = codigo;
    }

    public DaoCuenta() {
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

    public void GuardarCuentas(Cuentas c) throws HibernateException {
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

    public void eliminarCuentas(Cuentas c) throws HibernateException {
        try {
            iniciaOperacion();
            ses.delete(c);
            tra.commit();
        } catch (HibernateException he) {
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
    }

    public Cuentas obtenerCuenta(String codigo) throws HibernateException {
        try {
            iniciaOperacion();
            cuenta = (Cuentas) ses.get(Cuentas.class, codigo);

        } catch (HibernateException he) {
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
        return cuenta;
    }
      public List<Cuentas> Cantidadhijos(String padre) throws HibernateException {
        List<Cuentas> listaDeC = null;
        try {
            iniciaOperacion();
            listaDeC = (List<Cuentas>) ses.createQuery("from Cuentas  c  where c.cpadre='"+padre+"'").list();

        } catch (HibernateException he) {
            System.out.println("Error en :" + he.getMessage());
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
        return listaDeC;
    }
      public List<Cuentas> ultimohijo(String padre) throws HibernateException {
        List<Cuentas> listaDeC = null;
        try {
            iniciaOperacion();
            listaDeC = (List<Cuentas>) ses.createQuery("from Cuentas  c  where c.cpadre='"+padre+"' order by c.cuenta asc").list();

        } catch (HibernateException he) {
            System.out.println("Error en :" + he.getMessage());
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
        return listaDeC;
    }
    public List<Cuentas> obtenerlistaCuentas() throws HibernateException {
        List<Cuentas> listaDeObra = null;
        try {
            iniciaOperacion();
            listaDeObra = (List<Cuentas>) ses.createQuery("from Cuentas").list();

        } catch (HibernateException he) {
            System.out.println("Error en :" + he.getMessage());
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
        return listaDeObra;
    }
    public List<Cuentas> obtenerlistaCuentasmayor(String menor,String mayor) throws HibernateException {
        List<Cuentas> listaDeObra = null;
        try {
            iniciaOperacion();
            listaDeObra = (List<Cuentas>) ses.createQuery(" from Cuentas cuenta where  nivel>="+menor+" and nivel<="+mayor+"").list();

        } catch (HibernateException he) {
            System.out.println("Error en :" + he.getMessage());
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
        return listaDeObra;
    }
    public List<Cuentas> obtenerlistaCuenta(int id) throws HibernateException {
        List<Cuentas> listaDeObra = null;
        try {
            iniciaOperacion();
            listaDeObra = (List<Cuentas>) ses.createQuery("from Cuentas c where str(cuenta) like'"+id+"%' order by c.cuenta").list();
        } catch (HibernateException he) {
            System.out.println("Error en :" + he.getMessage());
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
        return listaDeObra;
    }
 
    
    public void actualizarCuentas(Cuentas cuentas) throws HibernateException {
        try {
            iniciaOperacion();
            ses.update(cuentas);
            tra.commit();
        } catch (HibernateException he) {
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
    }

   

}
