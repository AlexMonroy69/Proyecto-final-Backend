package grupo.sabado.universidad_oriente.service;

import grupo.sabado.universidad_oriente.Exception.ProfesorNoEncontradoException;
import grupo.sabado.universidad_oriente.model.Profesor;
import grupo.sabado.universidad_oriente.repository.ProfesorRepository;
import org.springframework.stereotype.Service;

@Service
public class ProfesorService {

    private final ProfesorRepository profesorRepository;

    public ProfesorService(ProfesorRepository profesorRepository) {
        this.profesorRepository = profesorRepository;
    }

    public Profesor consultarProfesor(int id) {
        Profesor profesor = profesorRepository.buscarPorId(id);
        if (profesor == null) {
            throw new ProfesorNoEncontradoException(id);
        }
        return profesor;
    }
}
