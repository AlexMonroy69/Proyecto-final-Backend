package grupo.sabado.universidad_oriente.service;

import grupo.sabado.universidad_oriente.Exception.EstudianteNoEncontradoException;
import grupo.sabado.universidad_oriente.Exception.NotaNoEncontradaException;
import grupo.sabado.universidad_oriente.model.Estudiante;
import grupo.sabado.universidad_oriente.model.Nota;
import grupo.sabado.universidad_oriente.model.Profesor;
import grupo.sabado.universidad_oriente.repository.EstudianteRepository;
import grupo.sabado.universidad_oriente.repository.NotaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotaService {

    private final NotaRepository notaRepository;
    private final EstudianteRepository estudianteRepository;

    public NotaService(NotaRepository notaRepository, EstudianteRepository estudianteRepository) {
        this.notaRepository = notaRepository;
        this.estudianteRepository = estudianteRepository;
    }

    public List<Nota> listarNotasEstudiante(int estudianteId) {
        return notaRepository.buscarPorEstudianteId(estudianteId);
    }

    public Nota consultarNota(int id) {
        Nota nota = notaRepository.buscarPorId(id);
        if (nota == null) {
            throw new NotaNoEncontradaException(id);
        }
        return nota;
    }

    public void registrarNota(Profesor profesor, int estudianteId, int materiaId, double valor, String observacion) {
        validarValor(valor);
        Estudiante estudiante = estudianteRepository.buscarPorId(estudianteId);
        if (estudiante == null) {
            throw new EstudianteNoEncontradoException(estudianteId);
        }
        int nuevoId = notaRepository.listarNotas().size() + 1;
        Nota nota = new Nota(nuevoId, estudianteId, profesor.getId(), materiaId, valor, observacion);
        notaRepository.registrarNota(nota);
    }

    public void modificarNota(int notaId, double valor, String observacion) {
        validarValor(valor);
        consultarNota(notaId);
        notaRepository.modificarNota(notaId, valor, observacion);
    }

    private void validarValor(double valor) {
        if (valor < 0.0 || valor > 5.0) {
            throw new IllegalArgumentException("La nota debe estar entre 0.0 y 5.0.");
        }
    }
}
