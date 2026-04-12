package pe.edu.ulima.is2.Ejercicio1;

public class Estudiante extends ClaseUsuario {
    private String codigoEstudiante;

    public Estudiante(String nombre, String email, String telefono, String codigoEstudiante) {
        super(nombre, email, telefono);
        this.codigoEstudiante = codigoEstudiante;
    }

    public String getCodigoEstudiante() {
        return codigoEstudiante;
    }

    public void setCodigoEstudiante(String codigoEstudiante) {
        this.codigoEstudiante = codigoEstudiante;
    }

    @Override
    public int getLimitePrestamos() {
        return 3; // Ejemplo: estudiantes pueden prestar hasta 3 libros
    }
}