package grupo.sabado.universidad_oriente.controller;

import grupo.sabado.universidad_oriente.model.Estudiante;
import grupo.sabado.universidad_oriente.model.Profesor;
import grupo.sabado.universidad_oriente.service.AutenticacionService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class UniversidadController {

    private final AutenticacionService autenticacionService;
    private final EstudianteController estudianteController;
    private final ProfesorController profesorController;
    private final Scanner scanner;

    public UniversidadController(AutenticacionService autenticacionService,
                                 EstudianteController estudianteController,
                                 ProfesorController profesorController) {
        this.autenticacionService = autenticacionService;
        this.estudianteController = estudianteController;
        this.profesorController = profesorController;
        this.scanner = new Scanner(System.in);
    }

    public void iniciarSistema() {
        boolean activo = true;
        while (activo) {
            System.out.println();
            System.out.println("===== UNIVERSIDAD DE ORIENTE =====");
            System.out.println("1. Iniciar sesion estudiante");
            System.out.println("2. Iniciar sesion profesor");
            System.out.println("3. Salir");
            System.out.print("Seleccione una opcion: ");

            String opcion = scanner.nextLine();
            switch (opcion) {
                case "1":
                    iniciarSesionEstudiante();
                    break;
                case "2":
                    iniciarSesionProfesor();
                    break;
                case "3":
                    activo = false;
                    System.out.println("Sistema finalizado.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
                    break;
            }
        }
    }

    private void iniciarSesionEstudiante() {
        try {
            System.out.print("Usuario estudiante: ");
            String usuario = scanner.nextLine();
            System.out.print("Password: ");
            String password = scanner.nextLine();
            Estudiante estudiante = autenticacionService.iniciarSesionEstudiante(usuario, password);
            estudianteController.mostrarPanelEstudiante(estudiante, scanner);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }

    private void iniciarSesionProfesor() {
        try {
            System.out.print("Usuario profesor: ");
            String usuario = scanner.nextLine();
            System.out.print("Password: ");
            String password = scanner.nextLine();
            Profesor profesor = autenticacionService.iniciarSesionProfesor(usuario, password);
            profesorController.mostrarPanelProfesor(profesor, scanner);
        } catch (RuntimeException e) {
            System.out.println(e.getMessage());
        }
    }
}
