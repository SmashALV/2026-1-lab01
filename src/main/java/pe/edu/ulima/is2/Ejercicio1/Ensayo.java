package pe.edu.ulima.is2.Ejercicio1;

public class Ensayo extends ClaseLibro {
    private String disciplina;

    public Ensayo(String titulo, String isbn, ClaseAutor autor, String tema, String disciplina) {
        super(titulo, isbn, autor, tema);
        this.disciplina = disciplina;
    }

    public String getDisciplina() {
        return disciplina;
    }

    public void setDisciplina(String disciplina) {
        this.disciplina = disciplina;
    }

    @Override
    public String getTipo() {
        return "Ensayo";
    }
}