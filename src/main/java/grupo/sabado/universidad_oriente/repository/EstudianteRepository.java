package grupo.sabado.universidad_oriente.repository;

import grupo.sabado.universidad_oriente.model.Estudiante;

import java.util.List;

public interface EstudianteRepository {

    List<Estudiante> listarEstudiantes();

    Estudiante buscarPorId(int id);

    Estudiante buscarPorNombre(String nombre);
}
