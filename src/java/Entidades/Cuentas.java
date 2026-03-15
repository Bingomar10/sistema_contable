package Entidades;
// Generated 01-05-2020 01:19:16 AM by Hibernate Tools 4.3.1


import java.util.HashSet;
import java.util.Set;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;


@Entity
@Table(name="cuentas"
    ,schema="public"
)
public class Cuentas  implements java.io.Serializable {


     private String cuenta;
     private String nombre;
     private int nivel;
     private String saldo;
     private String rcuenta;
     private String cpadre;
     private Set<Dettransacciones> dettransaccioneses = new HashSet<Dettransacciones>(0);
     private Set<Dettransaccion> dettransaccions = new HashSet<Dettransaccion>(0);

    public Cuentas() {
    }

	
    public Cuentas(String cuenta, String nombre, int nivel, String saldo, String cpadre) {
        this.cuenta = cuenta;
        this.nombre = nombre;
        this.nivel = nivel;
        this.saldo = saldo;
        this.cpadre = cpadre;
    }
    public Cuentas(String cuenta, String nombre, int nivel, String saldo, String rcuenta, String cpadre, Set<Dettransacciones> dettransaccioneses, Set<Dettransaccion> dettransaccions) {
       this.cuenta = cuenta;
       this.nombre = nombre;
       this.nivel = nivel;
       this.saldo = saldo;
       this.rcuenta = rcuenta;
       this.cpadre = cpadre;
       this.dettransaccioneses = dettransaccioneses;
       this.dettransaccions = dettransaccions;
    }
   
     @Id 

    
    @Column(name="cuenta", unique=true, nullable=false, length=50)
    public String getCuenta() {
        return this.cuenta;
    }
    
    public void setCuenta(String cuenta) {
        this.cuenta = cuenta;
    }

    
    @Column(name="nombre", nullable=false, length=200)
    public String getNombre() {
        return this.nombre;
    }
    
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    
    @Column(name="nivel", nullable=false)
    public int getNivel() {
        return this.nivel;
    }
    
    public void setNivel(int nivel) {
        this.nivel = nivel;
    }

    
    @Column(name="saldo", nullable=false, length=20)
    public String getSaldo() {
        return this.saldo;
    }
    
    public void setSaldo(String saldo) {
        this.saldo = saldo;
    }

    
    @Column(name="rcuenta", length=2)
    public String getRcuenta() {
        return this.rcuenta;
    }
    
    public void setRcuenta(String rcuenta) {
        this.rcuenta = rcuenta;
    }

    
    @Column(name="cpadre", nullable=false, length=50)
    public String getCpadre() {
        return this.cpadre;
    }
    
    public void setCpadre(String cpadre) {
        this.cpadre = cpadre;
    }

@OneToMany(fetch=FetchType.EAGER, mappedBy="cuentas")
    public Set<Dettransacciones> getDettransaccioneses() {
        return this.dettransaccioneses;
    }
    
    public void setDettransaccioneses(Set<Dettransacciones> dettransaccioneses) {
        this.dettransaccioneses = dettransaccioneses;
    }

@OneToMany(fetch=FetchType.EAGER, mappedBy="cuentas")
    public Set<Dettransaccion> getDettransaccions() {
        return this.dettransaccions;
    }
    
    public void setDettransaccions(Set<Dettransaccion> dettransaccions) {
        this.dettransaccions = dettransaccions;
    }




}


