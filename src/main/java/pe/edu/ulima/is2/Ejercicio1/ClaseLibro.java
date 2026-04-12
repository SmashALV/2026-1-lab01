package pe.edu.ulima.is2.Ejercicio1;

public abstract class ClaseLibro {
    private String titulo;
    private String isbn;
    private ClaseAutor autor;
    private String tema;
    private boolean disponible;

    public ClaseLibro(String titulo, String isbn, ClaseAutor autor, String tema) {
        this.titulo = titulo;
        this.isbn = isbn;
        this.autor = autor;
        this.tema = tema;
        this.disponible = true;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public ClaseAutor getAutor() {
        return autor;
    }

    public void setAutor(ClaseAutor autor) {
        this.autor = autor;
    }

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }

    public boolean isDisponible() {
        return disponible;
    }

    public void setDisponible(boolean disponible) {
        this.disponible = disponible;
    }

    public abstract String getTipo();
}
