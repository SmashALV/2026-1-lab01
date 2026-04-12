package pe.edu.ulima.is2.Ejercicio1;

public class Profesor extends ClaseUsuario {
    private String departamento;

    public Profesor(String nombre, String email, String telefono, String departamento) {
        super(nombre, email, telefono);
        this.departamento = departamento;
    }

    public String getDepartamento() {
        return departamento;
    }

    public void setDepartamento(String departamento) {
        this.departamento = departamento;
    }

    @Override
    public int getLimitePrestamos() {
        return 5; // Profesores pueden prestar hasta 5 libros
    }
}