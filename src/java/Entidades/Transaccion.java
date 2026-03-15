package Entidades;
// Generated 01-05-2020 01:19:16 AM by Hibernate Tools 4.3.1


import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;


@Entity
@Table(name="transaccion"
    ,schema="public"
)
public class Transaccion  implements java.io.Serializable {


     private long id;
     private Ciclos ciclos;
     private String descripcion;
     private int partida;
     private Date fecha;
     private Set<Dettransaccion> dettransaccions = new HashSet<Dettransaccion>(0);
     private Set<Dettransacciones> dettransaccioneses = new HashSet<Dettransacciones>(0);

    public Transaccion() {
    }

	
    public Transaccion(long id, String descripcion, int partida) {
        this.id = id;
        this.descripcion = descripcion;
        this.partida = partida;
    }
    public Transaccion(long id, Ciclos ciclos, String descripcion, int partida, Date fecha, Set<Dettransaccion> dettransaccions, Set<Dettransacciones> dettransaccioneses) {
       this.id = id;
       this.ciclos = ciclos;
       this.descripcion = descripcion;
       this.partida = partida;
       this.fecha = fecha;
       this.dettransaccions = dettransaccions;
       this.dettransaccioneses = dettransaccioneses;
    }
   
     @Id 

    
    @Column(name="id", unique=true, nullable=false)
    public long getId() {
        return this.id;
    }
    
    public void setId(long id) {
        this.id = id;
    }

@ManyToOne(fetch=FetchType.LAZY)
    @JoinColumn(name="ciclo")
    public Ciclos getCiclos() {
        return this.ciclos;
    }
    
    public void setCiclos(Ciclos ciclos) {
        this.ciclos = ciclos;
    }

    
    @Column(name="descripcion", nullable=false, length=500)
    public String getDescripcion() {
        return this.descripcion;
    }
    
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    
    @Column(name="partida", nullable=false)
    public int getPartida() {
        return this.partida;
    }
    
    public void setPartida(int partida) {
        this.partida = partida;
    }

    @Temporal(TemporalType.DATE)
    @Column(name="fecha", length=13)
    public Date getFecha() {
        return this.fecha;
    }
    
    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

@OneToMany(fetch=FetchType.EAGER, mappedBy="transaccion")
    public Set<Dettransaccion> getDettransaccions() {
        return this.dettransaccions;
    }
    
    public void setDettransaccions(Set<Dettransaccion> dettransaccions) {
        this.dettransaccions = dettransaccions;
    }

@OneToMany(fetch=FetchType.EAGER, mappedBy="transaccion")
    public Set<Dettransacciones> getDettransaccioneses() {
        return this.dettransaccioneses;
    }
    
    public void setDettransaccioneses(Set<Dettransacciones> dettransaccioneses) {
        this.dettransaccioneses = dettransaccioneses;
    }




}


