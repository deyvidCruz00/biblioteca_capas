package data;
import java.io.*;
import java.util.*;
import models.Libro;
import models.Usuario;

public class BibliotecaDAO {
    private Map<Integer, Libro> libros;
    private Map<String, Usuario> usuarios;
    private int siguienteIdLibro;
    private final String ARCHIVO_LIBROS = "libros.txt";
    private final String ARCHIVO_USUARIOS = "usuarios.txt";

    public BibliotecaDAO() {
        this.libros = new HashMap<>();
        this.usuarios = new HashMap<>();
        this.siguienteIdLibro = 1;
        cargarDatos();
    }

    // Métodos para libros
    public boolean agregarLibro(Libro libro) {
        try {
            libros.put(libro.getId(), libro);
            guardarLibros();
            siguienteIdLibro++;
            return true;
        } catch (Exception e) {
            System.err.println("Error al agregar libro: " + e.getMessage());
            return false;
        }
    }

    public Libro buscarLibroPorId(int id) {
        return libros.get(id);
    }

    public List<Libro> obtenerTodosLosLibros() {
        return new ArrayList<>(libros.values());
    }

    public boolean actualizarLibro(Libro libro) {
        try {
            if (libros.containsKey(libro.getId())) {
                libros.put(libro.getId(), libro);
                guardarLibros();
                return true;
            }
            return false;
        } catch (Exception e) {
            System.err.println("Error al actualizar libro: " + e.getMessage());
            return false;
        }
    }

    // Métodos para usuarios
    public boolean agregarUsuario(Usuario usuario) {
        try {
            if (usuarios.containsKey(usuario.getCodigo())) {
                return false; // Usuario ya existe
            }
            usuarios.put(usuario.getCodigo(), usuario);
            guardarUsuarios();
            return true;
        } catch (Exception e) {
            System.err.println("Error al agregar usuario: " + e.getMessage());
            return false;
        }
    }

    public Usuario buscarUsuarioPorCodigo(String codigo) {
        return usuarios.get(codigo);
    }

    public List<Usuario> obtenerTodosLosUsuarios() {
        return new ArrayList<>(usuarios.values());
    }

    public int getSiguienteIdLibro() {
        return siguienteIdLibro;
    }

    // Métodos de persistencia
    private void guardarLibros() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(ARCHIVO_LIBROS))) {
            for (Libro libro : libros.values()) {
                writer.println(libro.getId() + ";" + libro.getTitulo() + ";" +
                        libro.getAutor() + ";" + libro.getAnoPublicacion() + ";" +
                        libro.isPrestado() + ";" +
                        (libro.getCodigoUsuarioPrestado() != null ? libro.getCodigoUsuarioPrestado() : ""));
            }
        } catch (IOException e) {
            System.err.println("Error al guardar libros: " + e.getMessage());
        }
    }

    private void guardarUsuarios() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(ARCHIVO_USUARIOS))) {
            for (Usuario usuario : usuarios.values()) {
                writer.println(usuario.getCodigo() + ";" + usuario.getNombre());
            }
        } catch (IOException e) {
            System.err.println("Error al guardar usuarios: " + e.getMessage());
        }
    }

    private void cargarDatos() {
        cargarLibros();
        cargarUsuarios();
    }

    private void cargarLibros() {
        try (BufferedReader reader = new BufferedReader(new FileReader(ARCHIVO_LIBROS))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] datos = linea.split(";");
                if (datos.length >= 5) {
                    int id = Integer.parseInt(datos[0]);
                    Libro libro = new Libro(id, datos[1], datos[2], Integer.parseInt(datos[3]));
                    libro.setPrestado(Boolean.parseBoolean(datos[4]));
                    if (datos.length > 5 && !datos[5].isEmpty()) {
                        libro.setCodigoUsuarioPrestado(datos[5]);
                    }
                    libros.put(id, libro);
                    if (id >= siguienteIdLibro) {
                        siguienteIdLibro = id + 1;
                    }
                }
            }
        } catch (FileNotFoundException e) {
            // Archivo no existe, es normal en la primera ejecución
        } catch (IOException e) {
            System.err.println("Error al cargar libros: " + e.getMessage());
        }
    }

    private void cargarUsuarios() {
        try (BufferedReader reader = new BufferedReader(new FileReader(ARCHIVO_USUARIOS))) {
            String linea;
            while ((linea = reader.readLine()) != null) {
                String[] datos = linea.split(";");
                if (datos.length >= 2) {
                    usuarios.put(datos[0], new Usuario(datos[0], datos[1]));
                }
            }
        } catch (FileNotFoundException e) {
            // Archivo no existe, es normal en la primera ejecución
        } catch (IOException e) {
            System.err.println("Error al cargar usuarios: " + e.getMessage());
        }
    }
}
