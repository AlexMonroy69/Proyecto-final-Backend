package grupo.sabado.universidad_oriente.model;

public class Nota {

    private int id;
    private int estudianteId;
    private int profesorId;
    private int materiaId;
    private double valor;
    private String observacion;

    public Nota() {}

    public Nota(int id, int estudianteId, int profesorId, int materiaId, double valor, String observacion) {
        this.id = id;
        this.estudianteId = estudianteId;
        this.profesorId = profesorId;
        this.materiaId = materiaId;
        this.valor = valor;
        this.observacion = observacion;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getEstudianteId() {
        return estudianteId;
    }

    public void setEstudianteId(int estudianteId) {
        this.estudianteId = estudianteId;
    }

    public int getProfesorId() {
        return profesorId;
    }

    public void setProfesorId(int profesorId) {
        this.profesorId = profesorId;
    }

    public int getMateriaId() {
        return materiaId;
    }

    public void setMateriaId(int materiaId) {
        this.materiaId = materiaId;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getObservacion() {
        return observacion;
    }

    public void setObservacion(String observacion) {
        this.observacion = observacion;
    }

    @Override
    public String toString() {
        return "Nota{id=" + id + ", estudianteId=" + estudianteId + ", profesorId=" + profesorId
                + ", materiaId=" + materiaId + ", valor=" + valor + ", observacion='" + observacion + "'}";
    }
}
