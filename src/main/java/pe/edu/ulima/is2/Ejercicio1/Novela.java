package pe.edu.ulima.is2.Ejercicio1;

public class Novela extends ClaseLibro {
    private String genero;

    public Novela(String titulo, String isbn, ClaseAutor autor, String tema, String genero) {
        super(titulo, isbn, autor, tema);
        this.genero = genero;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    @Override
    public String getTipo() {
        return "Novela";
    }
}