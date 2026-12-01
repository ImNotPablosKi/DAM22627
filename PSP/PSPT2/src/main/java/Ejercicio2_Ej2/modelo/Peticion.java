package Ejercicio2_Ej2.modelo;

import java.io.Serializable;

public class Peticion implements Serializable {

    public enum Accion { LISTAR, BUSCAR, SALIR }

    private Accion accion;
    private String nombreABuscar;

    // Constructor para LISTAR o SALIR (no necesitan nombre)
    public Peticion(Accion accion) {
        this.accion = accion;
        this.nombreABuscar = null;
    }

    // Constructor completo (para BUSCAR)
    public Peticion(Accion accion, String nombreABuscar) {
        this.accion = accion;
        this.nombreABuscar = nombreABuscar;
    }

    public Accion getAccion() {
        return accion;
    }

    public void setAccion(Accion accion) {
        this.accion = accion;
    }

    public String getNombreABuscar() {
        return nombreABuscar;
    }

    public void setNombreABuscar(String nombreABuscar) {
        this.nombreABuscar = nombreABuscar;
    }

    @Override
    public String toString() {
        return "Peticion{" +
                "accion=" + accion +
                ", nombreABuscar='" + nombreABuscar + '\'' +
                '}';
    }
}
