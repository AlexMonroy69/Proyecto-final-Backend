package grupo.sabado.universidad_oriente.model;

import java.util.ArrayList;
import java.util.List;

public class Profesor {

    private int id;
    private String nombre;
    private String password;
    private List<Integer> materiasIds;

    public Profesor() {
        this.materiasIds = new ArrayList<>();
    }

    public Profesor(int id, String nombre, String password, List<Integer> materiasIds) {
        this.id = id;
        this.nombre = nombre;
        this.password = password;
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

    public List<Integer> getMateriasIds() {
        return materiasIds;
    }

    public void setMateriasIds(List<Integer> materiasIds) {
        this.materiasIds = materiasIds;
    }

    @Override
    public String toString() {
        return "Profesor{id=" + id + ", nombre='" + nombre + "'}";
    }
}
