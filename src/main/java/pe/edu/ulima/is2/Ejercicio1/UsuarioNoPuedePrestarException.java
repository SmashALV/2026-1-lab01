package pe.edu.ulima.is2.Ejercicio1;

public class UsuarioNoPuedePrestarException extends Exception {
    public UsuarioNoPuedePrestarException(String message) {
        super(message);
    }
}