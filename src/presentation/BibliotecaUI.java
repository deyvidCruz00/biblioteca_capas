package presentation;

import business.BibliotecaService;

import java.util.*;

public class BibliotecaUI {
    private BibliotecaService service;
    private Scanner scanner;

    public BibliotecaUI() {
        this.service = new BibliotecaService();
        this.scanner = new Scanner(System.in);
    }

    public void iniciar() {
        System.out.println("=== SISTEMA DE BIBLIOTECA UNIVERSITARIA ===\n");

        while (true) {
            mostrarMenu();
            int opcion = leerOpcion();

            switch (opcion) {
                case 1:
                    registrarLibro();
                    break;
                case 2:
                    registrarUsuario();
                    break;
                case 3:
                    prestarLibro();
                    break;
                case 4:
                    devolverLibro();
                    break;
                case 5:
                    consultarLibros();
                    break;
                case 6:
                    consultarUsuarios();
                    break;
                case 7:
                    consultarLibrosPrestados();
                    break;
                case 8:
                    System.out.println("¡Gracias por usar el sistema!");
                    return;
                default:
                    System.out.println("Opción inválida. Intente nuevamente.\n");
            }
        }
    }

    private void mostrarMenu() {
        System.out.println("=== MENÚ PRINCIPAL ===");
        System.out.println("1. Registrar libro");
        System.out.println("2. Registrar usuario");
        System.out.println("3. Prestar libro");
        System.out.println("4. Devolver libro");
        System.out.println("5. Consultar libros");
        System.out.println("6. Consultar usuarios");
        System.out.println("7. Consultar libros prestados");
        System.out.println("8. Salir");
        System.out.print("Seleccione una opción: ");
    }

    private int leerOpcion() {
        try {
            return Integer.parseInt(scanner.nextLine());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    private void registrarLibro() {
        System.out.println("\n=== REGISTRAR LIBRO ===");

        System.out.print("Título: ");
        String titulo = scanner.nextLine();

        System.out.print("Autor: ");
        String autor = scanner.nextLine();

        System.out.print("Año de publicación: ");
        try {
            int ano = Integer.parseInt(scanner.nextLine());
            String resultado = service.registrarLibro(titulo, autor, ano);
            System.out.println(resultado + "\n");
        } catch (NumberFormatException e) {
            System.out.println("Error: Año inválido\n");
        }
    }

    private void registrarUsuario() {
        System.out.println("\n=== REGISTRAR USUARIO ===");

        System.out.print("Código de estudiante: ");
        String codigo = scanner.nextLine();

        System.out.print("Nombre completo: ");
        String nombre = scanner.nextLine();

        String resultado = service.registrarUsuario(codigo, nombre);
        System.out.println(resultado + "\n");
    }

    private void prestarLibro() {
        System.out.println("\n=== PRESTAR LIBRO ===");

        // Mostrar libros disponibles
        System.out.println("Libros disponibles:");
        service.obtenerTodosLosLibros().stream()
                .filter(libro -> !libro.isPrestado())
                .forEach(System.out::println);

        System.out.print("\nID del libro a prestar: ");
        try {
            int idLibro = Integer.parseInt(scanner.nextLine());

            System.out.print("Código del usuario: ");
            String codigoUsuario = scanner.nextLine();

            String resultado = service.prestarLibro(idLibro, codigoUsuario);
            System.out.println(resultado + "\n");
        } catch (NumberFormatException e) {
            System.out.println("Error: ID inválido\n");
        }
    }

    private void devolverLibro() {
        System.out.println("\n=== DEVOLVER LIBRO ===");

        // Mostrar libros prestados
        System.out.println("Libros prestados:");
        service.obtenerLibrosPrestados().forEach(System.out::println);

        System.out.print("\nID del libro a devolver: ");
        try {
            int idLibro = Integer.parseInt(scanner.nextLine());
            String resultado = service.devolverLibro(idLibro);
            System.out.println(resultado + "\n");
        } catch (NumberFormatException e) {
            System.out.println("Error: ID inválido\n");
        }
    }

    private void consultarLibros() {
        System.out.println("\n=== TODOS LOS LIBROS ===");
        service.obtenerTodosLosLibros().forEach(System.out::println);
        System.out.println();
    }

    private void consultarUsuarios() {
        System.out.println("\n=== TODOS LOS USUARIOS ===");
        service.obtenerTodosLosUsuarios().forEach(System.out::println);
        System.out.println();
    }

    private void consultarLibrosPrestados() {
        System.out.println("\n=== LIBROS PRESTADOS ===");
        service.obtenerLibrosPrestados().forEach(System.out::println);
        System.out.println();
    }
}
