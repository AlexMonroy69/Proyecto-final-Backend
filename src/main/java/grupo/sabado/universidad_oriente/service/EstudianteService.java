package grupo.sabado.universidad_oriente.service;

import grupo.sabado.universidad_oriente.Exception.EstudianteNoEncontradoException;
import grupo.sabado.universidad_oriente.model.Estudiante;
import grupo.sabado.universidad_oriente.repository.EstudianteRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EstudianteService {

    private final EstudianteRepository estudianteRepository;

    public EstudianteService(EstudianteRepository estudianteRepository) {
        this.estudianteRepository = estudianteRepository;
    }

    public List<Estudiante> listarEstudiantes() {
        return estudianteRepository.listarEstudiantes();
    }

    public Estudiante consultarEstudiante(int id) {
        Estudiante estudiante = estudianteRepository.buscarPorId(id);
        if (estudiante == null) {
            throw new EstudianteNoEncontradoException(id);
        }
        return estudiante;
    }
}
