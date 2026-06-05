package grupo.sabado.universidad_oriente.repository;

import grupo.sabado.universidad_oriente.model.Curso;

import java.util.List;

public interface CursoRepository {

    List<Curso> listarCursos();

    Curso buscarPorId(int id);

    Curso buscarPorMateriaId(int materiaId);
}
