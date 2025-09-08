package models;

public class Usuario {
    private String codigo;
    private String nombre;

    public Usuario(String codigo, String nombre) {
        this.codigo = codigo;
        this.nombre = nombre;
    }

    // Getters
    public String getCodigo() { return codigo; }
    public String getNombre() { return nombre; }

    @Override
    public String toString() {
        return String.format("Código: %s | Nombre: %s", codigo, nombre);
    }

}
