package grupo.sabado.universidad_oriente.Exception;

public class CredencialesInvalidasException extends RuntimeException {

    public CredencialesInvalidasException() {
        super("Las credenciales ingresadas no son validas.");
    }
}
