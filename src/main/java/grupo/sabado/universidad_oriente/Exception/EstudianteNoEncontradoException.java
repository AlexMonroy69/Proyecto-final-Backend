package grupo.sabado.universidad_oriente.Exception;

public class EstudianteNoEncontradoException extends RuntimeException {

    public EstudianteNoEncontradoException(int id) {
        super("El estudiante con id " + id + " no fue encontrado.");
    }

    public EstudianteNoEncontradoException(String nombre) {
        super("El estudiante " + nombre + " no fue encontrado.");
    }
}
