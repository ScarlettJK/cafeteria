package fca.cafeteria.data;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name= "tBebidaIngrediente")
public class BebidaIngrediente {

    @Id
    @Column(name= "id")
    private int idBebidaIngrediente;

    @Column(name= "idBebida")
    private int idBebida;

    @Column(name= "idIngrediente")
    private int idIngrediente;

    @Column(name= "cantidad")
    private int cantidad;

    public int getIdBebidaIngrediente() {
        return idBebidaIngrediente;
    }

    public void setIdBebidaIngrediente(int idBebidaIngrediente) {
        this.idBebidaIngrediente = idBebidaIngrediente;
    }

    public int getIdBebida() {
        return idBebida;
    }

    public void setIdBebida(int idBebida) {
        this.idBebida = idBebida;
    }

    public int getIdIngrediente() {
        return idIngrediente;
    }

    public void setIdIngrediente(int idIngrediente) {
        this.idIngrediente = idIngrediente;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

}
