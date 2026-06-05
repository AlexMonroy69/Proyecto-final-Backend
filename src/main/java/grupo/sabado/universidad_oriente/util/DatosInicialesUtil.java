package grupo.sabado.universidad_oriente.util;

import grupo.sabado.universidad_oriente.model.Curso;
import grupo.sabado.universidad_oriente.model.Estudiante;
import grupo.sabado.universidad_oriente.model.Materia;
import grupo.sabado.universidad_oriente.model.Nota;
import grupo.sabado.universidad_oriente.model.Profesor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class DatosInicialesUtil {

    public static List<Estudiante> generarEstudiantes() {
        List<Estudiante> estudiantes = new ArrayList<>();
        estudiantes.add(new Estudiante(1, "Monroy", "123456", "Ingenieria de Sistemas", generarIds(1, 2, 3)));
        estudiantes.add(new Estudiante(2, "Santiago", "123456", "Ingenieria de Sistemas", generarIds(1, 3, 4)));
        estudiantes.add(new Estudiante(3, "Juliana", "123456", "Administracion Academica", generarIds(2, 4, 5)));
        estudiantes.add(new Estudiante(4, "Jose", "123456", "Administracion Academica", generarIds(1, 2, 5)));
        return estudiantes;
    }

    public static List<Profesor> generarProfesores() {
        List<Profesor> profesores = new ArrayList<>();
        profesores.add(new Profesor(1, "Diego", "Cesde2026", generarIds(1, 2)));
        profesores.add(new Profesor(2, "Luis", "Cesde2026", generarIds(3, 4)));
        profesores.add(new Profesor(3, "Andres", "Cesde2026", generarIds(5)));
        return profesores;
    }

    public static List<Materia> generarMaterias() {
        List<Materia> materias = new ArrayList<>();
        materias.add(new Materia(1, "Programacion Backend", 3));
        materias.add(new Materia(2, "Bases de Datos", 3));
        materias.add(new Materia(3, "Matematicas", 2));
        materias.add(new Materia(4, "Arquitectura de Software", 3));
        materias.add(new Materia(5, "Etica Profesional", 2));
        return materias;
    }

    public static List<Curso> generarCursos() {
        List<Curso> cursos = new ArrayList<>();
        cursos.add(new Curso(1, 1, 1, "SABADO-A"));
        cursos.add(new Curso(2, 2, 1, "SABADO-A"));
        cursos.add(new Curso(3, 3, 2, "SABADO-B"));
        cursos.add(new Curso(4, 4, 2, "SABADO-B"));
        cursos.add(new Curso(5, 5, 3, "SABADO-C"));
        return cursos;
    }

    public static List<Nota> generarNotas() {
        List<Nota> notas = new ArrayList<>();
        notas.add(new Nota(1, 1, 1, 1, 4.2, "Primer seguimiento"));
        notas.add(new Nota(2, 2, 2, 3, 3.8, "Taller evaluativo"));
        notas.add(new Nota(3, 3, 3, 5, 4.6, "Participacion"));
        notas.add(new Nota(4, 4, 1, 2, 4.0, "Quiz practico"));
        return notas;
    }

    private static List<Integer> generarIds(Integer... ids) {
        List<Integer> lista = new ArrayList<>();
        Collections.addAll(lista, ids);
        return lista;
    }
}
