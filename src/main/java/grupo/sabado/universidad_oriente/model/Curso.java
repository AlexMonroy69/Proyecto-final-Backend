package grupo.sabado.universidad_oriente.model;

public class Curso {

    private int id;
    private int materiaId;
    private int profesorId;
    private String grupo;

    public Curso() {}

    public Curso(int id, int materiaId, int profesorId, String grupo) {
        this.id = id;
        this.materiaId = materiaId;
        this.profesorId = profesorId;
        this.grupo = grupo;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getMateriaId() {
        return materiaId;
    }

    public void setMateriaId(int materiaId) {
        this.materiaId = materiaId;
    }

    public int getProfesorId() {
        return profesorId;
    }

    public void setProfesorId(int profesorId) {
        this.profesorId = profesorId;
    }

    public String getGrupo() {
        return grupo;
    }

    public void setGrupo(String grupo) {
        this.grupo = grupo;
    }

    @Override
    public String toString() {
        return "Curso{id=" + id + ", materiaId=" + materiaId + ", profesorId=" + profesorId + ", grupo='" + grupo + "'}";
    }
}
