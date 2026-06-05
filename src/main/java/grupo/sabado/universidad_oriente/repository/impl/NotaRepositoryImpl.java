package grupo.sabado.universidad_oriente.repository.impl;

import grupo.sabado.universidad_oriente.model.Nota;
import grupo.sabado.universidad_oriente.repository.NotaRepository;
import grupo.sabado.universidad_oriente.util.DatosInicialesUtil;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class NotaRepositoryImpl implements NotaRepository {

    private List<Nota> notas = new ArrayList<>();

    @PostConstruct
    public void cargarNotas() {
        notas = DatosInicialesUtil.generarNotas();
    }

    @Override
    public List<Nota> listarNotas() {
        return notas;
    }

    @Override
    public List<Nota> buscarPorEstudianteId(int estudianteId) {
        List<Nota> resultado = new ArrayList<>();
        for (Nota nota : notas) {
            if (nota.getEstudianteId() == estudianteId) {
                resultado.add(nota);
            }
        }
        return resultado;
    }

    @Override
    public Nota buscarPorId(int id) {
        for (Nota nota : notas) {
            if (nota.getId() == id) {
                return nota;
            }
        }
        return null;
    }

    @Override
    public void registrarNota(Nota nota) {
        notas.add(nota);
    }

    @Override
    public void modificarNota(int id, double valor, String observacion) {
        Nota nota = buscarPorId(id);
        if (nota != null) {
            nota.setValor(valor);
            nota.setObservacion(observacion);
        }
    }
}
