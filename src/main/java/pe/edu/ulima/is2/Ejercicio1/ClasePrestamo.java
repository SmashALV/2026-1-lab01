package pe.edu.ulima.is2.Ejercicio1;

public class ClasePrestamo {
    private ClaseLibro libro;
    private ClaseUsuario usuario;
    private ClaseBiblioteca biblioteca;
    private String fechaPrestamo;
    private String fechaDevolucion;

    public ClasePrestamo(ClaseLibro libro, ClaseUsuario usuario, ClaseBiblioteca biblioteca, String fechaPrestamo, String fechaDevolucion) {
        this.libro = libro;
        this.usuario = usuario;
        this.biblioteca = biblioteca;
        this.fechaPrestamo = fechaPrestamo;
        this.fechaDevolucion = fechaDevolucion;
    }

    public ClaseLibro getLibro() {
        return libro;
    }

    public void setLibro(ClaseLibro libro) {
        this.libro = libro;
    }

    public ClaseUsuario getUsuario() {
        return usuario;
    }

    public void setUsuario(ClaseUsuario usuario) {
        this.usuario = usuario;
    }

    public ClaseBiblioteca getBiblioteca() {
        return biblioteca;
    }

    public void setBiblioteca(ClaseBiblioteca biblioteca) {
        this.biblioteca = biblioteca;
    }

    public String getFechaPrestamo() {
        return fechaPrestamo;
    }

    public void setFechaPrestamo(String fechaPrestamo) {
        this.fechaPrestamo = fechaPrestamo;
    }

    public String getFechaDevolucion() {
        return fechaDevolucion;
    }

    public void setFechaDevolucion(String fechaDevolucion) {
        this.fechaDevolucion = fechaDevolucion;
    }
}
