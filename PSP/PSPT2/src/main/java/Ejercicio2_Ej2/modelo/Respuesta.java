package Ejercicio2_Ej2.modelo;

import java.io.Serializable;
import java.util.List;

public class Respuesta implements Serializable {

    private boolean exito;
    private String mensaje;
    List<Contacto> contactos;

    public boolean isExito() {
        return exito;
    }

    public void setExito(boolean exito) {
        this.exito = exito;
    }

    @Override
    public String toString() {
        return "Respuesta{" +
                "exito=" + exito +
                ", mensaje='" + mensaje + '\'' +
                ", contactos=" + contactos +
                '}';
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public List<Contacto> getContactos() {
        return contactos;
    }

    public void setContactos(List<Contacto> contactos) {
        this.contactos = contactos;
    }

    public Respuesta(boolean exito, String mensaje, List<Contacto> contactos) {
        this.exito = exito;
        this.mensaje = mensaje;
        this.contactos = contactos;
    }
}
