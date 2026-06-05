package grupo.sabado.universidad_oriente.Exception;

public class ProfesorNoEncontradoException extends RuntimeException {

    public ProfesorNoEncontradoException(int id) {
        super("El profesor con id " + id + " no fue encontrado.");
    }

    public ProfesorNoEncontradoException(String nombre) {
        super("El profesor " + nombre + " no fue encontrado.");
    }
}
