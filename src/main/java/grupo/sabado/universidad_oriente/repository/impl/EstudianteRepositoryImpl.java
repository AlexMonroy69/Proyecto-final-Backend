package grupo.sabado.universidad_oriente.repository.impl;

import grupo.sabado.universidad_oriente.model.Estudiante;
import grupo.sabado.universidad_oriente.repository.EstudianteRepository;
import grupo.sabado.universidad_oriente.util.DatosInicialesUtil;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class EstudianteRepositoryImpl implements EstudianteRepository {

    private List<Estudiante> estudiantes = new ArrayList<>();

    @PostConstruct
    public void cargarEstudiantes() {
        estudiantes = DatosInicialesUtil.generarEstudiantes();
    }

    @Override
    public List<Estudiante> listarEstudiantes() {
        return estudiantes;
    }

    @Override
    public Estudiante buscarPorId(int id) {
        for (Estudiante estudiante : estudiantes) {
            if (estudiante.getId() == id) {
                return estudiante;
            }
        }
        return null;
    }

    @Override
    public Estudiante buscarPorNombre(String nombre) {
        for (Estudiante estudiante : estudiantes) {
            if (estudiante.getNombre().equalsIgnoreCase(nombre)) {
                return estudiante;
            }
        }
        return null;
    }
}
