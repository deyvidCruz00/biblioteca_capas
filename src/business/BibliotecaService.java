package business;

import data.BibliotecaDAO;
import models.Libro;
import models.Usuario;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

public class BibliotecaService {
    private BibliotecaDAO dao;

    public BibliotecaService() {
        this.dao = new BibliotecaDAO();
    }

    // Lógica de negocio para registrar libros
    public String registrarLibro(String titulo, String autor, int anoPublicacion) {
        // Validaciones
        if (titulo == null || titulo.trim().isEmpty()) {
            return "Error: El título no puede estar vacío";
        }

        if (autor == null || autor.trim().isEmpty()) {
            return "Error: El autor no puede estar vacío";
        }

        if (anoPublicacion < 1000 || anoPublicacion > Calendar.getInstance().get(Calendar.YEAR)) {
            return "Error: Año de publicación inválido";
        }

        // Verificar si ya existe un libro con el mismo título y autor
        for (Libro libroExistente : dao.obtenerTodosLosLibros()) {
            if (libroExistente.getTitulo().equalsIgnoreCase(titulo.trim()) &&
                    libroExistente.getAutor().equalsIgnoreCase(autor.trim()) &&
                    libroExistente.getAnoPublicacion() == anoPublicacion) {
                return "Error: Ya existe un libro con los mismos datos";
            }
        }

        // Crear y guardar el libro
        Libro nuevoLibro = new Libro(dao.getSiguienteIdLibro(), titulo.trim(), autor.trim(), anoPublicacion);

        if (dao.agregarLibro(nuevoLibro)) {
            return "Libro registrado exitosamente con ID: " + nuevoLibro.getId();
        } else {
            return "Error: No se pudo registrar el libro";
        }
    }

    // Lógica de negocio para registrar usuarios
    public String registrarUsuario(String codigo, String nombre) {
        // Validaciones
        if (codigo == null || codigo.trim().isEmpty()) {
            return "Error: El código de estudiante no puede estar vacío";
        }

        if (nombre == null || nombre.trim().isEmpty()) {
            return "Error: El nombre no puede estar vacío";
        }

        // Validar formato del código (ejemplo: solo números y letras)
        if (!codigo.trim().matches("^[A-Za-z0-9]+$")) {
            return "Error: El código solo puede contener letras y números";
        }

        // Crear y guardar el usuario
        Usuario nuevoUsuario = new Usuario(codigo.trim().toUpperCase(), nombre.trim());

        if (dao.agregarUsuario(nuevoUsuario)) {
            return "Usuario registrado exitosamente";
        } else {
            return "Error: Ya existe un usuario con ese código";
        }
    }

    // Lógica de negocio para prestar libros
    public String prestarLibro(int idLibro, String codigoUsuario) {
        // Validar que el libro existe
        Libro libro = dao.buscarLibroPorId(idLibro);
        if (libro == null) {
            return "Error: No existe un libro con ID " + idLibro;
        }

        // Validar que el libro no esté prestado
        if (libro.isPrestado()) {
            return "Error: El libro ya está prestado al usuario " + libro.getCodigoUsuarioPrestado();
        }

        // Validar que el usuario existe
        Usuario usuario = dao.buscarUsuarioPorCodigo(codigoUsuario.trim().toUpperCase());
        if (usuario == null) {
            return "Error: No existe un usuario con código " + codigoUsuario;
        }

        // Verificar si el usuario ya tiene libros prestados (límite de 3)
        long librosPrestadosUsuario = dao.obtenerTodosLosLibros().stream()
                .filter(l -> l.isPrestado() && codigoUsuario.trim().toUpperCase().equals(l.getCodigoUsuarioPrestado()))
                .count();

        if (librosPrestadosUsuario >= 3) {
            return "Error: El usuario ya tiene el máximo de libros prestados (3)";
        }

        // Realizar el préstamo
        libro.setPrestado(true);
        libro.setCodigoUsuarioPrestado(codigoUsuario.trim().toUpperCase());

        if (dao.actualizarLibro(libro)) {
            return String.format("Libro '%s' prestado exitosamente a %s",
                    libro.getTitulo(), usuario.getNombre());
        } else {
            return "Error: No se pudo realizar el préstamo";
        }
    }

    // Lógica para devolver libros
    public String devolverLibro(int idLibro) {
        Libro libro = dao.buscarLibroPorId(idLibro);
        if (libro == null) {
            return "Error: No existe un libro con ID " + idLibro;
        }

        if (!libro.isPrestado()) {
            return "Error: El libro no está prestado";
        }

        libro.setPrestado(false);
        libro.setCodigoUsuarioPrestado(null);

        if (dao.actualizarLibro(libro)) {
            return "Libro devuelto exitosamente";
        } else {
            return "Error: No se pudo devolver el libro";
        }
    }

    // Métodos para consultar información
    public List<Libro> obtenerTodosLosLibros() {
        return dao.obtenerTodosLosLibros();
    }

    public List<Usuario> obtenerTodosLosUsuarios() {
        return dao.obtenerTodosLosUsuarios();
    }

    public List<Libro> obtenerLibrosPrestados() {
        return dao.obtenerTodosLosLibros().stream()
                .filter(Libro::isPrestado)
                .collect(ArrayList::new, ArrayList::add, ArrayList::addAll);
    }
}
