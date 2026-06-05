package grupo.sabado.universidad_oriente.service;

import grupo.sabado.universidad_oriente.Exception.CredencialesInvalidasException;
import grupo.sabado.universidad_oriente.Exception.UsuarioNoEncontradoException;
import grupo.sabado.universidad_oriente.model.Estudiante;
import grupo.sabado.universidad_oriente.model.Profesor;
import grupo.sabado.universidad_oriente.repository.EstudianteRepository;
import grupo.sabado.universidad_oriente.repository.ProfesorRepository;
import org.springframework.stereotype.Service;

@Service
public class AutenticacionService {

    private final EstudianteRepository estudianteRepository;
    private final ProfesorRepository profesorRepository;

    public AutenticacionService(EstudianteRepository estudianteRepository, ProfesorRepository profesorRepository) {
        this.estudianteRepository = estudianteRepository;
        this.profesorRepository = profesorRepository;
    }

    public Estudiante iniciarSesionEstudiante(String nombre, String password) {
        Estudiante estudiante = estudianteRepository.buscarPorNombre(nombre);
        if (estudiante == null) {
            throw new UsuarioNoEncontradoException(nombre);
        }
        if (!estudiante.getPassword().equals(password)) {
            throw new CredencialesInvalidasException();
        }
        return estudiante;
    }

    public Profesor iniciarSesionProfesor(String nombre, String password) {
        Profesor profesor = profesorRepository.buscarPorNombre(nombre);
        if (profesor == null) {
            throw new UsuarioNoEncontradoException(nombre);
        }
        if (!profesor.getPassword().equals(password)) {
            throw new CredencialesInvalidasException();
        }
        return profesor;
    }
}
