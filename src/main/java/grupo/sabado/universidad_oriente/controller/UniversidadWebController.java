package grupo.sabado.universidad_oriente.controller;

import grupo.sabado.universidad_oriente.model.Estudiante;
import grupo.sabado.universidad_oriente.model.Materia;
import grupo.sabado.universidad_oriente.model.Nota;
import grupo.sabado.universidad_oriente.model.Profesor;
import grupo.sabado.universidad_oriente.service.AutenticacionService;
import grupo.sabado.universidad_oriente.service.EstudianteService;
import grupo.sabado.universidad_oriente.service.MateriaService;
import grupo.sabado.universidad_oriente.service.NotaService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UniversidadWebController {

    private final AutenticacionService autenticacionService;
    private final EstudianteService estudianteService;
    private final MateriaService materiaService;
    private final NotaService notaService;

    public UniversidadWebController(AutenticacionService autenticacionService,
                                    EstudianteService estudianteService,
                                    MateriaService materiaService,
                                    NotaService notaService) {
        this.autenticacionService = autenticacionService;
        this.estudianteService = estudianteService;
        this.materiaService = materiaService;
        this.notaService = notaService;
    }

    @GetMapping("/")
    public String inicio() {
        return """
                ===== UNIVERSIDAD DE ORIENTE =====

                Para entrar desde localhost usa estas rutas:

                1. Iniciar sesion estudiante:
                http://localhost:8080/login/estudiante?usuario=Monroy&password=123456

                2. Iniciar sesion profesor:
                http://localhost:8080/login/profesor?usuario=Diego&password=Cesde2026

                3. Ver estudiantes:
                http://localhost:8080/estudiantes

                4. Ver materias:
                http://localhost:8080/materias
                """;
    }

    @GetMapping("/login/estudiante")
    public String loginEstudiante(@RequestParam String usuario, @RequestParam String password) {
        try {
            Estudiante estudiante = autenticacionService.iniciarSesionEstudiante(usuario, password);
            return """
                    ===== PANEL ESTUDIANTE =====
                    Bienvenido: %s

                    1. Ver perfil:
                    http://localhost:8080/estudiante/perfil?usuario=%s&password=%s

                    2. Ver materias:
                    http://localhost:8080/estudiante/materias?usuario=%s&password=%s

                    3. Ver notas:
                    http://localhost:8080/estudiante/notas?usuario=%s&password=%s
                    """.formatted(estudiante.getNombre(), usuario, password, usuario, password, usuario, password);
        } catch (RuntimeException e) {
            return e.getMessage();
        }
    }

    @GetMapping("/login/profesor")
    public String loginProfesor(@RequestParam String usuario, @RequestParam String password) {
        try {
            Profesor profesor = autenticacionService.iniciarSesionProfesor(usuario, password);
            return """
                    ===== PANEL PROFESOR =====
                    Bienvenido: %s

                    1. Ver estudiantes:
                    http://localhost:8080/estudiantes

                    2. Registrar nota:
                    http://localhost:8080/profesor/registrar-nota?usuario=%s&password=%s&estudianteId=1&materiaId=1&valor=4.5&observacion=Evaluacion

                    3. Modificar nota:
                    http://localhost:8080/profesor/modificar-nota?notaId=1&valor=4.8&observacion=Nota modificada

                    4. Ver materias:
                    http://localhost:8080/profesor/materias?usuario=%s&password=%s
                    """.formatted(profesor.getNombre(), usuario, password, usuario, password);
        } catch (RuntimeException e) {
            return e.getMessage();
        }
    }

    @GetMapping("/estudiante/perfil")
    public String perfilEstudiante(@RequestParam String usuario, @RequestParam String password) {
        try {
            Estudiante estudiante = autenticacionService.iniciarSesionEstudiante(usuario, password);
            return estudiante.toString();
        } catch (RuntimeException e) {
            return e.getMessage();
        }
    }

    @GetMapping("/estudiante/materias")
    public String materiasEstudiante(@RequestParam String usuario, @RequestParam String password) {
        try {
            Estudiante estudiante = autenticacionService.iniciarSesionEstudiante(usuario, password);
            List<Materia> materias = materiaService.listarMateriasPorIds(estudiante.getMateriasIds());
            return convertirListaATexto(materias);
        } catch (RuntimeException e) {
            return e.getMessage();
        }
    }

    @GetMapping("/estudiante/notas")
    public String notasEstudiante(@RequestParam String usuario, @RequestParam String password) {
        try {
            Estudiante estudiante = autenticacionService.iniciarSesionEstudiante(usuario, password);
            List<Nota> notas = notaService.listarNotasEstudiante(estudiante.getId());
            return convertirListaATexto(notas);
        } catch (RuntimeException e) {
            return e.getMessage();
        }
    }

    @GetMapping("/estudiantes")
    public String estudiantes() {
        return convertirListaATexto(estudianteService.listarEstudiantes());
    }

    @GetMapping("/materias")
    public String materias() {
        return convertirListaATexto(materiaService.listarMaterias());
    }

    @GetMapping("/profesor/materias")
    public String materiasProfesor(@RequestParam String usuario, @RequestParam String password) {
        try {
            Profesor profesor = autenticacionService.iniciarSesionProfesor(usuario, password);
            List<Materia> materias = materiaService.listarMateriasPorIds(profesor.getMateriasIds());
            return convertirListaATexto(materias);
        } catch (RuntimeException e) {
            return e.getMessage();
        }
    }

    @GetMapping("/profesor/registrar-nota")
    public String registrarNota(@RequestParam String usuario,
                                @RequestParam String password,
                                @RequestParam int estudianteId,
                                @RequestParam int materiaId,
                                @RequestParam double valor,
                                @RequestParam String observacion) {
        try {
            Profesor profesor = autenticacionService.iniciarSesionProfesor(usuario, password);
            notaService.registrarNota(profesor, estudianteId, materiaId, valor, observacion);
            return "Nota registrada exitosamente.";
        } catch (RuntimeException e) {
            return e.getMessage();
        }
    }

    @GetMapping("/profesor/modificar-nota")
    public String modificarNota(@RequestParam int notaId,
                                @RequestParam double valor,
                                @RequestParam String observacion) {
        try {
            notaService.modificarNota(notaId, valor, observacion);
            return "Nota modificada exitosamente.";
        } catch (RuntimeException e) {
            return e.getMessage();
        }
    }

    private String convertirListaATexto(List<?> lista) {
        if (lista.isEmpty()) {
            return "No hay informacion registrada.";
        }
        StringBuilder texto = new StringBuilder();
        for (Object item : lista) {
            texto.append(item).append("\n");
        }
        return texto.toString();
    }
}
