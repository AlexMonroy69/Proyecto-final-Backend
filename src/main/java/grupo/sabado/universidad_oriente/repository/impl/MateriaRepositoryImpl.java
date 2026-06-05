package grupo.sabado.universidad_oriente.repository.impl;

import grupo.sabado.universidad_oriente.model.Materia;
import grupo.sabado.universidad_oriente.repository.MateriaRepository;
import grupo.sabado.universidad_oriente.util.DatosInicialesUtil;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class MateriaRepositoryImpl implements MateriaRepository {

    private List<Materia> materias = new ArrayList<>();

    @PostConstruct
    public void cargarMaterias() {
        materias = DatosInicialesUtil.generarMaterias();
    }

    @Override
    public List<Materia> listarMaterias() {
        return materias;
    }

    @Override
    public Materia buscarPorId(int id) {
        for (Materia materia : materias) {
            if (materia.getId() == id) {
                return materia;
            }
        }
        return null;
    }

    @Override
    public List<Materia> buscarPorIds(List<Integer> ids) {
        List<Materia> resultado = new ArrayList<>();
        for (Materia materia : materias) {
            if (ids.contains(materia.getId())) {
                resultado.add(materia);
            }
        }
        return resultado;
    }
}
