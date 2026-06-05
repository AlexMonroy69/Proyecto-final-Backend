package grupo.sabado.universidad_oriente.service;

import grupo.sabado.universidad_oriente.model.Materia;
import grupo.sabado.universidad_oriente.repository.MateriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MateriaService {

    private final MateriaRepository materiaRepository;

    public MateriaService(MateriaRepository materiaRepository) {
        this.materiaRepository = materiaRepository;
    }

    public List<Materia> listarMaterias() {
        return materiaRepository.listarMaterias();
    }

    public List<Materia> listarMateriasPorIds(List<Integer> ids) {
        return materiaRepository.buscarPorIds(ids);
    }

    public Materia consultarMateria(int id) {
        return materiaRepository.buscarPorId(id);
    }
}
