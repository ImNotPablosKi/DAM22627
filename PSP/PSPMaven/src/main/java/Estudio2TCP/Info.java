package Estudio2TCP;

import java.io.Serializable;

public class Info implements Serializable {
    enum Tipo{DESCONEXION, MENSAJE, FIN_MENSAJE}

    String mensaje;
    Tipo tipo;

    public Info(String mensaje, Tipo tipo) {
        this.mensaje = mensaje;
        this.tipo = tipo;
    }

    public Info(Tipo tipo) {
        this.tipo = tipo;
    }

    public String getMensaje() {
        return mensaje;
    }

    public void setMensaje(String mensaje) {
        this.mensaje = mensaje;
    }

    public Tipo getTipo() {
        return tipo;
    }

    public void setTipo(Tipo tipo) {
        this.tipo = tipo;
    }

    @Override
    public String toString() {
        return "Info{" +
                "mensaje='" + mensaje + '\'' +
                ", tipo=" + tipo +
                '}';
    }
}
