package grupo.sabado.universidad_oriente.repository;

import grupo.sabado.universidad_oriente.model.Profesor;

import java.util.List;

public interface ProfesorRepository {

    List<Profesor> listarProfesores();

    Profesor buscarPorId(int id);

    Profesor buscarPorNombre(String nombre);
}
