/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ModeloDao;

import Entidades.Login;
import HibernateUtil.HibernateUtil;
import java.util.List;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;


public final class DaoLogin {

    private SessionFactory sesFact;
    private Session ses;
    private Transaction tra;
    List<Login> usuarios = null;
    Login user;
    int codigo;

    public DaoLogin() {
        usuarios=obtenerlistaUsuario();
        user=new Login();
    }

    public DaoLogin(int codigo) {
        this.codigo = codigo;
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

    public List<Login> obtenerlistaUsuario() throws HibernateException {
        List<Login> listaDeUsuario = null;
        try {
            iniciaOperacion();
            listaDeUsuario = ses.createQuery("from Login").list();

        } catch (HibernateException he) {
            System.out.println("eroooorr." + he.getMessage());
            manejaException(he);
            throw he;
        } finally {
            ses.close();
        }
        return listaDeUsuario;
    }

    public boolean Usuario(String user) {
        
        for (Login s : usuarios) {

            if (s.getUsuario().equals(user)) {
                return true;
            }
        }
        return false;
    }

    public boolean Password(String password) {
        
        for (Login s : usuarios) {

            if (s.getPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }
    
    
       public Login obtenerUsuario()throws HibernateException
    {
        try {
            iniciaOperacion();
            user=(Login)ses.get(Login.class,codigo);

        } catch (HibernateException he) {
            manejaException(he);
            throw he;
        }finally{
            ses.close();
        }
        return user;
    }
}
