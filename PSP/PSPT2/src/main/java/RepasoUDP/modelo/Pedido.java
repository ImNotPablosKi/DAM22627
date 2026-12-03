package RepasoUDP.modelo;

import java.io.Serializable;

public class Pedido implements Serializable {

    private int idPedido;
    private String prdoucto;
    private double precio;

    public Pedido(int idPedido, String prdoucto, double precio) {
        this.idPedido = idPedido;
        this.prdoucto = prdoucto;
        this.precio = precio;
    }

    @Override
    public String toString() {
        return "Pedido{" +
                "idPedido=" + idPedido +
                ", prdoucto='" + prdoucto + '\'' +
                ", precio=" + precio +
                '}';
    }

    public int getIdPedido() {
        return idPedido;
    }

    public String getPrdoucto() {
        return prdoucto;
    }

    public double getPrecio() {
        return precio;
    }
}
