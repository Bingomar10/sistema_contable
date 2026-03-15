package Entidades;
// Generated 01-05-2020 01:19:16 AM by Hibernate Tools 4.3.1


import java.math.BigDecimal;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;


@Entity
@Table(name="dettransacciones"
    ,schema="public"
)
public class Dettransacciones  implements java.io.Serializable {


     private int id;
     private Cuentas cuentas;
     private Transaccion transaccion;
     private BigDecimal cargo;
     private BigDecimal abono;

    public Dettransacciones() {
    }

	
    public Dettransacciones(int id) {
        this.id = id;
    }
    public Dettransacciones(int id, Cuentas cuentas, Transaccion transaccion, BigDecimal cargo, BigDecimal abono) {
       this.id = id;
       this.cuentas = cuentas;
       this.transaccion = transaccion;
       this.cargo = cargo;
       this.abono = abono;
    }
   
     @Id 

    
    @Column(name="id", unique=true, nullable=false)
    public int getId() {
        return this.id;
    }
    
    public void setId(int id) {
        this.id = id;
    }

@ManyToOne(fetch=FetchType.EAGER)
    @JoinColumn(name="idcuentas")
    public Cuentas getCuentas() {
        return this.cuentas;
    }
    
    public void setCuentas(Cuentas cuentas) {
        this.cuentas = cuentas;
    }

@ManyToOne(fetch=FetchType.EAGER)
    @JoinColumn(name="idtransacciones")
    public Transaccion getTransaccion() {
        return this.transaccion;
    }
    
    public void setTransaccion(Transaccion transaccion) {
        this.transaccion = transaccion;
    }

    
    @Column(name="cargo", precision=16)
    public BigDecimal getCargo() {
        return this.cargo;
    }
    
    public void setCargo(BigDecimal cargo) {
        this.cargo = cargo;
    }

    
    @Column(name="abono", precision=16)
    public BigDecimal getAbono() {
        return this.abono;
    }
    
    public void setAbono(BigDecimal abono) {
        this.abono = abono;
    }




}


