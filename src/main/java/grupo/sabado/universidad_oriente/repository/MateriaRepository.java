package grupo.sabado.universidad_oriente.repository;

import grupo.sabado.universidad_oriente.model.Materia;

import java.util.List;

public interface MateriaRepository {

    List<Materia> listarMaterias();

    Materia buscarPorId(int id);

    List<Materia> buscarPorIds(List<Integer> ids);
}
