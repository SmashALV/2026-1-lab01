package pe.edu.ulima.is2.Ejercicio1;
import pe.edu.ulima.is2.Ejercicio1.ClaseAutor;
import pe.edu.ulima.is2.Ejercicio1.ClaseBiblioteca;
import pe.edu.ulima.is2.Ejercicio1.ClaseLibro;
import pe.edu.ulima.is2.Ejercicio1.ClasePrestamo;
import pe.edu.ulima.is2.Ejercicio1.ClaseUsuario;
import pe.edu.ulima.is2.Ejercicio1.Estudiante;
import pe.edu.ulima.is2.Ejercicio1.Profesor;
import pe.edu.ulima.is2.Ejercicio1.Novela;
import pe.edu.ulima.is2.Ejercicio1.Ensayo;

public class Main {
    public static void main(String[] args) {
        // Crear autores
        ClaseAutor autor1 = new ClaseAutor("Gabriel García Márquez", "Colombiano");
        ClaseAutor autor2 = new ClaseAutor("Albert Einstein", "Alemán");

        // Crear libros (usando herencia)
        Novela novela1 = new Novela("Cien años de soledad", "978-3-16-148410-0", autor1, "Realismo mágico", "Ficción");
        Ensayo ensayo1 = new Ensayo("Teoría de la Relatividad", "978-0-12-345678-9", autor2, "Física", "Ciencia");

        // Crear usuarios (usando polimorfismo)
        Estudiante estudiante1 = new Estudiante("Juan Pérez", "juan.perez@example.com", "555-5678", "20240001");
        Profesor profesor1 = new Profesor("María López", "maria.lopez@example.com", "555-8765", "Matemáticas");

        // Crear biblioteca
        ClaseBiblioteca biblioteca1 = new ClaseBiblioteca("Biblioteca Central", "Av. Principal 123", "555-1234");

        // Agregar libros y usuarios a la biblioteca (genericidad)
        biblioteca1.agregarLibro(novela1);
        biblioteca1.agregarLibro(ensayo1);
        biblioteca1.agregarUsuario(estudiante1);
        biblioteca1.agregarUsuario(profesor1);

        // Buscar libros
        System.out.println("Libros por título 'Cien': " + biblioteca1.buscarPorTitulo("Cien").size());
        System.out.println("Libros por autor 'Einstein': " + biblioteca1.buscarPorAutor("Einstein").size());
        System.out.println("Libros por tema 'Física': " + biblioteca1.buscarPorTema("Física").size());

        // Prestar libro
        try {
            biblioteca1.prestarLibro(novela1, estudiante1, "2024-06-01", "2024-06-15");
            System.out.println("Préstamo exitoso.");
        } catch (Exception e) {
            System.out.println("Error en préstamo: " + e.getMessage());
        }

        // Intentar prestar otro libro al mismo usuario (debería fallar por límite)
        try {
            biblioteca1.prestarLibro(ensayo1, estudiante1, "2024-06-01", "2024-06-15");
            System.out.println("Segundo préstamo exitoso.");
        } catch (Exception e) {
            System.out.println("Error en segundo préstamo: " + e.getMessage());
        }

        // Generar informe
        System.out.println(biblioteca1.generarInformePrestamos());

        // Devolver libro
        try {
            biblioteca1.devolverLibro(novela1, estudiante1);
            System.out.println("Devolución exitosa.");
        } catch (Exception e) {
            System.out.println("Error en devolución: " + e.getMessage());
        }

        // Informe después de devolución
        System.out.println("Después de devolución:");
        System.out.println(biblioteca1.generarInformePrestamos());
    }
}