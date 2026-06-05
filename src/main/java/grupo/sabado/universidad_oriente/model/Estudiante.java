package grupo.sabado.universidad_oriente.model;

import java.util.ArrayList;
import java.util.List;

public class Estudiante {

    private int id;
    private String nombre;
    private String password;
    private String programa;
    private List<Integer> materiasIds;

    public Estudiante() {
        this.materiasIds = new ArrayList<>();
    }

    public Estudiante(int id, String nombre, String password, String programa, List<Integer> materiasIds) {
        this.id = id;
        this.nombre = nombre;
        this.password = password;
        this.programa = programa;
        this.materiasIds = materiasIds;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPrograma() {
        return programa;
    }

    public void setPrograma(String programa) {
        this.programa = programa;
    }

    public List<Integer> getMateriasIds() {
        return materiasIds;
    }

    public void setMateriasIds(List<Integer> materiasIds) {
        this.materiasIds = materiasIds;
    }

    @Override
    public String toString() {
        return "Estudiante{id=" + id + ", nombre='" + nombre + "', programa='" + programa + "'}";
    }
}
