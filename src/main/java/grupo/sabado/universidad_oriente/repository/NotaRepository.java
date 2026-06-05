package grupo.sabado.universidad_oriente.repository;

import grupo.sabado.universidad_oriente.model.Nota;

import java.util.List;

public interface NotaRepository {

    List<Nota> listarNotas();

    List<Nota> buscarPorEstudianteId(int estudianteId);

    Nota buscarPorId(int id);

    void registrarNota(Nota nota);

    void modificarNota(int id, double valor, String observacion);
}
