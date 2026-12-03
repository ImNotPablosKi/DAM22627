package Ejercicio2Ej1TCP;

import java.io.Serializable;

public class Imagen implements Serializable {
    private String nombre;
    private byte[]  bytes;

    public Imagen(String nombre, byte[] bytes) {
        this.nombre = nombre;
        this.bytes = bytes;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public byte[] getBytes() {
        return bytes;
    }

    public void setBytes(byte[] bytes) {
        this.bytes = bytes;
    }
}
