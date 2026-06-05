package grupo.sabado.universidad_oriente.repository.impl;

import grupo.sabado.universidad_oriente.model.Profesor;
import grupo.sabado.universidad_oriente.repository.ProfesorRepository;
import grupo.sabado.universidad_oriente.util.DatosInicialesUtil;
import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class ProfesorRepositoryImpl implements ProfesorRepository {

    private List<Profesor> profesores = new ArrayList<>();

    @PostConstruct
    public void cargarProfesores() {
        profesores = DatosInicialesUtil.generarProfesores();
    }

    @Override
    public List<Profesor> listarProfesores() {
        return profesores;
    }

    @Override
    public Profesor buscarPorId(int id) {
        for (Profesor profesor : profesores) {
            if (profesor.getId() == id) {
                return profesor;
            }
        }
        return null;
    }

    @Override
    public Profesor buscarPorNombre(String nombre) {
        for (Profesor profesor : profesores) {
            if (profesor.getNombre().equalsIgnoreCase(nombre)) {
                return profesor;
            }
        }
        return null;
    }
}
