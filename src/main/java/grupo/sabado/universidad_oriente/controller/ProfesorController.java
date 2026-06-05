package grupo.sabado.universidad_oriente.controller;

import grupo.sabado.universidad_oriente.model.Estudiante;
import grupo.sabado.universidad_oriente.model.Materia;
import grupo.sabado.universidad_oriente.model.Profesor;
import grupo.sabado.universidad_oriente.service.EstudianteService;
import grupo.sabado.universidad_oriente.service.MateriaService;
import grupo.sabado.universidad_oriente.service.NotaService;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Scanner;

@Component
public class ProfesorController {

    private final EstudianteService estudianteService;
    private final MateriaService materiaService;
    private final NotaService notaService;

    public ProfesorController(EstudianteService estudianteService, MateriaService materiaService, NotaService notaService) {
        this.estudianteService = estudianteService;
        this.materiaService = materiaService;
        this.notaService = notaService;
    }

    public void mostrarPanelProfesor(Profesor profesor, Scanner scanner) {
        boolean sesionActiva = true;
        while (sesionActiva) {
            System.out.println();
            System.out.println("===== PANEL PROFESOR =====");
            System.out.println("1. Ver estudiantes");
            System.out.println("2. Registrar nota");
            System.out.println("3. Modificar nota");
            System.out.println("4. Ver materias");
            System.out.println("5. Cerrar sesion");
            System.out.print("Seleccione una opcion: ");

            String opcion = scanner.nextLine();
            switch (opcion) {
                case "1":
                    verEstudiantes();
                    break;
                case "2":
                    registrarNota(profesor, scanner);
                    break;
                case "3":
                    modificarNota(scanner);
                    break;
                case "4":
                    verMaterias(profesor);
                    break;
                case "5":
                    sesionActiva = false;
                    System.out.println("Sesion de profesor cerrada.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
                    break;
            }
        }
    }

    private void verEstudiantes() {
        List<Estudiante> estudiantes = estudianteService.listarEstudiantes();
        for (Estudiante estudiante : estudiantes) {
            System.out.println(estudiante);
        }
    }

    private void registrarNota(Profesor profesor, Scanner scanner) {
        try {
            System.out.print("Id estudiante: ");
            int estudianteId = Integer.parseInt(scanner.nextLine());
            System.out.print("Id materia: ");
            int materiaId = Integer.parseInt(scanner.nextLine());
            System.out.print("Valor nota (0.0 a 5.0): ");
            double valor = Double.parseDouble(scanner.nextLine());
            System.out.print("Observacion: ");
            String observacion = scanner.nextLine();
            notaService.registrarNota(profesor, estudianteId, materiaId, valor, observacion);
            System.out.println("Nota registrada exitosamente.");
        } catch (NumberFormatException e) {
            System.out.println("Debe ingresar valores numericos validos.");
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }

    private void modificarNota(Scanner scanner) {
        try {
            System.out.print("Id nota: ");
            int notaId = Integer.parseInt(scanner.nextLine());
            System.out.print("Nuevo valor nota (0.0 a 5.0): ");
            double valor = Double.parseDouble(scanner.nextLine());
            System.out.print("Nueva observacion: ");
            String observacion = scanner.nextLine();
            notaService.modificarNota(notaId, valor, observacion);
            System.out.println("Nota modificada exitosamente.");
        } catch (NumberFormatException e) {
            System.out.println("Debe ingresar valores numericos validos.");
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }

    private void verMaterias(Profesor profesor) {
        List<Materia> materias = materiaService.listarMateriasPorIds(profesor.getMateriasIds());
        for (Materia materia : materias) {
            System.out.println(materia);
        }
    }
}
