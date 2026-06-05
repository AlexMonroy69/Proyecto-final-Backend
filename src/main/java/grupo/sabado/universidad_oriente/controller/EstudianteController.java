package grupo.sabado.universidad_oriente.controller;

import grupo.sabado.universidad_oriente.model.Estudiante;
import grupo.sabado.universidad_oriente.model.Materia;
import grupo.sabado.universidad_oriente.model.Nota;
import grupo.sabado.universidad_oriente.service.MateriaService;
import grupo.sabado.universidad_oriente.service.NotaService;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class EstudianteController {

    private final MateriaService materiaService;
    private final NotaService notaService;

    public EstudianteController(MateriaService materiaService, NotaService notaService) {
        this.materiaService = materiaService;
        this.notaService = notaService;
    }

    public void mostrarPanelEstudiante(Estudiante estudiante, Scanner scanner) {
        boolean sesionActiva = true;
        while (sesionActiva) {
            System.out.println();
            System.out.println("===== PANEL ESTUDIANTE =====");
            System.out.println("1. Ver perfil");
            System.out.println("2. Ver materias");
            System.out.println("3. Ver notas");
            System.out.println("4. Cerrar sesion");
            System.out.print("Seleccione una opcion: ");

            String opcion = scanner.nextLine();
            switch (opcion) {
                case "1":
                    verPerfil(estudiante);
                    break;
                case "2":
                    verMaterias(estudiante);
                    break;
                case "3":
                    verNotas(estudiante);
                    break;
                case "4":
                    sesionActiva = false;
                    System.out.println("Sesion de estudiante cerrada.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
                    break;
            }
        }
    }

    private void verPerfil(Estudiante estudiante) {
        System.out.println(estudiante);
    }

    private void verMaterias(Estudiante estudiante) {
        List<Materia> materias = materiaService.listarMateriasPorIds(estudiante.getMateriasIds());
        for (Materia materia : materias) {
            System.out.println(materia);
        }
    }

    private void verNotas(Estudiante estudiante) {
        List<Nota> notas = notaService.listarNotasEstudiante(estudiante.getId());
        if (notas.isEmpty()) {
            System.out.println("El estudiante no tiene notas registradas.");
            return;
        }
        for (Nota nota : notas) {
            Materia materia = materiaService.consultarMateria(nota.getMateriaId());
            String nombreMateria = materia != null ? materia.getNombre() : "Materia no encontrada";
            System.out.println("Nota{id=" + nota.getId() + ", materia='" + nombreMateria + "', valor="
                    + nota.getValor() + ", observacion='" + nota.getObservacion() + "'}");
        }
    }
}
