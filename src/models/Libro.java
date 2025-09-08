package models;

public class Libro {
    private int id;
    private String titulo;
    private String autor;
    private int anoPublicacion;
    private boolean prestado;
    private String codigoUsuarioPrestado;
    
    public Libro(int id, String titulo, String autor, int anoPublicacion) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacion = anoPublicacion;
        this.prestado = false;
        this.codigoUsuarioPrestado = null;
    }
    
    // Getters y Setters
    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public int getAnoPublicacion() { return anoPublicacion; }
    public boolean isPrestado() { return prestado; }
    public void setPrestado(boolean prestado) { this.prestado = prestado; }
    public String getCodigoUsuarioPrestado() { return codigoUsuarioPrestado; }
    public void setCodigoUsuarioPrestado(String codigo) { this.codigoUsuarioPrestado = codigo; }
    
    @Override
    public String toString() {
        return String.format("ID: %d | %s - %s (%d) | Prestado: %s", 
                           id, titulo, autor, anoPublicacion, 
                           prestado ? "Sí - Usuario: " + codigoUsuarioPrestado : "No");
    }
}
