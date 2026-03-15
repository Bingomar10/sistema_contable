package Entidades;
// Generated 01-05-2020 01:19:16 AM by Hibernate Tools 4.3.1


import java.math.BigDecimal;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;


@Entity
@Table(name="ciclos"
    ,schema="public"
)
public class Ciclos  implements java.io.Serializable {


     private int idciclo;
     private Boolean cierre;
     private Date inicio;
     private Date fin;
     private BigDecimal inventariofinal;
     private Set<Transaccion> transaccions = new HashSet<Transaccion>(0);

    public Ciclos() {
    }

	
    public Ciclos(int idciclo) {
        this.idciclo = idciclo;
    }
    public Ciclos(int idciclo, Boolean cierre, Date inicio, Date fin, BigDecimal inventariofinal, Set<Transaccion> transaccions) {
       this.idciclo = idciclo;
       this.cierre = cierre;
       this.inicio = inicio;
       this.fin = fin;
       this.inventariofinal = inventariofinal;
       this.transaccions = transaccions;
    }
   
     @Id 

    
    @Column(name="idciclo", unique=true, nullable=false)
    public int getIdciclo() {
        return this.idciclo;
    }
    
    public void setIdciclo(int idciclo) {
        this.idciclo = idciclo;
    }

    
    @Column(name="cierre")
    public Boolean getCierre() {
        return this.cierre;
    }
    
    public void setCierre(Boolean cierre) {
        this.cierre = cierre;
    }

    @Temporal(TemporalType.DATE)
    @Column(name="inicio", length=13)
    public Date getInicio() {
        return this.inicio;
    }
    
    public void setInicio(Date inicio) {
        this.inicio = inicio;
    }

    @Temporal(TemporalType.DATE)
    @Column(name="fin", length=13)
    public Date getFin() {
        return this.fin;
    }
    
    public void setFin(Date fin) {
        this.fin = fin;
    }

    
    @Column(name="inventariofinal", precision=5)
    public BigDecimal getInventariofinal() {
        return this.inventariofinal;
    }
    
    public void setInventariofinal(BigDecimal inventariofinal) {
        this.inventariofinal = inventariofinal;
    }

@OneToMany(fetch=FetchType.EAGER, mappedBy="ciclos")
    public Set<Transaccion> getTransaccions() {
        return this.transaccions;
    }
    
    public void setTransaccions(Set<Transaccion> transaccions) {
        this.transaccions = transaccions;
    }




}


