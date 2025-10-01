import java.util.List;
import java.util.ArrayList;

public class Universidad {

    private String nombre;
    private String direccion;
    private List<Estudiante> estudiantes;

    // Constructor por defecto
    public Universidad(){}

    // Constructor con parámetros
    public Universidad(String nombre, String direccion){
        this.nombre = nombre;
        this.direccion = direccion;
        this.estudiantes = new ArrayList<>();
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    public String getDireccion() {
        return direccion;
    }
    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }
    public List<Estudiante> getEstudiantes() {
        return estudiantes;
    }
    public void setEstudiantes(List<Estudiante> estudiantes) {
        this.estudiantes = estudiantes;
    }

    public void agregarEstudiante(Estudiante estudiante) {
        this.estudiantes.add(estudiante);
    }

    public List<Estudiante> obtenerEstudiantes() {
        return this.estudiantes;
    }
}
