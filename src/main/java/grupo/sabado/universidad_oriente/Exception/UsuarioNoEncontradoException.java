package grupo.sabado.universidad_oriente.Exception;

public class UsuarioNoEncontradoException extends RuntimeException {

    public UsuarioNoEncontradoException(String nombre) {
        super("El usuario " + nombre + " no fue encontrado.");
    }
}
