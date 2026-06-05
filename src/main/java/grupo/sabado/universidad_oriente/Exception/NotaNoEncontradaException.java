package grupo.sabado.universidad_oriente.Exception;

public class NotaNoEncontradaException extends RuntimeException {

    public NotaNoEncontradaException(int id) {
        super("La nota con id " + id + " no fue encontrada.");
    }
}
