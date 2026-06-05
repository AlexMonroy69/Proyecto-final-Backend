package grupo.sabado.universidad_oriente.repository.impl;

import grupo.sabado.universidad_oriente.model.Curso;
import grupo.sabado.universidad_oriente.repository.CursoRepository;
import grupo.sabado.universidad_oriente.util.DatosInicialesUtil;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class CursoRepositoryImpl implements CursoRepository {

    private List<Curso> cursos = new ArrayList<>();

    @PostConstruct
    public void cargarCursos() {
        cursos = DatosInicialesUtil.generarCursos();
    }

    @Override
    public List<Curso> listarCursos() {
        return cursos;
    }

    @Override
    public Curso buscarPorId(int id) {
        for (Curso curso : cursos) {
            if (curso.getId() == id) {
                return curso;
            }
        }
        return null;
    }

    @Override
    public Curso buscarPorMateriaId(int materiaId) {
        for (Curso curso : cursos) {
            if (curso.getMateriaId() == materiaId) {
                return curso;
            }
        }
        return null;
    }
}
