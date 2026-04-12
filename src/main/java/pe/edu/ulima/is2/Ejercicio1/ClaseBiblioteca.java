package pe.edu.ulima.is2.Ejercicio1;

import java.util.ArrayList;
import java.util.List;

public class ClaseBiblioteca {
    private String nombre;
    private String direccion;
    private String telefono;
    private List<ClaseLibro> libros;
    private List<ClaseUsuario> usuarios;
    private List<ClasePrestamo> prestamosActivos;

    public ClaseBiblioteca(String nombre, String direccion, String telefono) {
        this.nombre = nombre;
        this.direccion = direccion;
        this.telefono = telefono;
        this.libros = new ArrayList<>();
        this.usuarios = new ArrayList<>();
        this.prestamosActivos = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public List<ClaseLibro> getLibros() {
        return libros;
    }

    public void agregarLibro(ClaseLibro libro) {
        libros.add(libro);
    }

    public List<ClaseUsuario> getUsuarios() {
        return usuarios;
    }

    public void agregarUsuario(ClaseUsuario usuario) {
        usuarios.add(usuario);
    }

    public List<ClasePrestamo> getPrestamosActivos() {
        return prestamosActivos;
    }

    // Buscar libros por título
    public List<ClaseLibro> buscarPorTitulo(String titulo) {
        List<ClaseLibro> resultados = new ArrayList<>();
        for (ClaseLibro libro : libros) {
            if (libro.getTitulo().toLowerCase().contains(titulo.toLowerCase())) {
                resultados.add(libro);
            }
        }
        return resultados;
    }

    // Buscar libros por autor
    public List<ClaseLibro> buscarPorAutor(String autor) {
        List<ClaseLibro> resultados = new ArrayList<>();
        for (ClaseLibro libro : libros) {
            if (libro.getAutor().getNombre().toLowerCase().contains(autor.toLowerCase())) {
                resultados.add(libro);
            }
        }
        return resultados;
    }

    // Buscar libros por tema
    public List<ClaseLibro> buscarPorTema(String tema) {
        List<ClaseLibro> resultados = new ArrayList<>();
        for (ClaseLibro libro : libros) {
            if (libro.getTema().toLowerCase().contains(tema.toLowerCase())) {
                resultados.add(libro);
            }
        }
        return resultados;
    }

    // Prestar libro
    public void prestarLibro(ClaseLibro libro, ClaseUsuario usuario, String fechaPrestamo, String fechaDevolucion) throws Exception {
        if (!libro.isDisponible()) {
            throw new LibroNoDisponibleException("El libro no está disponible.");
        }
        int prestamosUsuario = 0;
        for (ClasePrestamo p : prestamosActivos) {
            if (p.getUsuario().equals(usuario)) {
                prestamosUsuario++;
            }
        }
        if (prestamosUsuario >= usuario.getLimitePrestamos()) {
            throw new UsuarioNoPuedePrestarException("El usuario ha alcanzado el límite de préstamos.");
        }
        libro.setDisponible(false);
        ClasePrestamo prestamo = new ClasePrestamo(libro, usuario, this, fechaPrestamo, fechaDevolucion);
        prestamosActivos.add(prestamo);
    }

    // Devolver libro
    public void devolverLibro(ClaseLibro libro, ClaseUsuario usuario) throws Exception {
        for (ClasePrestamo p : prestamosActivos) {
            if (p.getLibro().equals(libro) && p.getUsuario().equals(usuario)) {
                libro.setDisponible(true);
                prestamosActivos.remove(p);
                return;
            }
        }
        throw new Exception("Préstamo no encontrado.");
    }

    // Generar informe de préstamos
    public String generarInformePrestamos() {
        StringBuilder informe = new StringBuilder("Informe de Préstamos Activos:\n");
        for (ClasePrestamo p : prestamosActivos) {
            informe.append("Libro: ").append(p.getLibro().getTitulo())
                   .append(", Usuario: ").append(p.getUsuario().getNombre())
                   .append(", Fecha Préstamo: ").append(p.getFechaPrestamo())
                   .append(", Fecha Devolución: ").append(p.getFechaDevolucion())
                   .append("\n");
        }
        return informe.toString();
    }
}