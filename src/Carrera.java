import java.util.List;
import java.util.Scanner;
import java.util.ArrayList;

public class Carrera {

    private String nombre;
    private List<Estudiante> estudiantes;

    // Constructor por defecto
    public Carrera(){}

    // Constructor con parámetros
    public Carrera(String nombre){
        this.nombre = nombre;
        this.estudiantes = new ArrayList<>();
    }

    // Getters y Setters
    public String getNombre() {
        return nombre;
    }
    public void setNombre(String nombre) {
        this.nombre = nombre;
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


    public void listarEstudiantes() {
        System.out.println("Estudiantes en la carrera de " + nombre + ":");
        for (Estudiante e : estudiantes) {
            System.out.println("- " + e.getNombre());
        }
    }

    public Estudiante buscarEstudiante(String nombre) {
        for (Estudiante e : estudiantes) {
            if (e.getNombre().equalsIgnoreCase(nombre)) {
                return e;
            }
        }
        return null;
    }

    public void buscarEstudianteConsola() {
        System.out.println("¿Desea buscar un estudiante por nombre? ");
        int op = ValidadorInput.leerIntValido("1. Sí\n2. No\nSeleccione una opción: ", 1, 2);
        if (op == 1) {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Ingrese el nombre del estudiante que desea buscar: ");
            String nombreBuscado = scanner.nextLine();

            Estudiante encontrado = buscarEstudiante(nombreBuscado);
            if (encontrado != null) {
                System.out.println("Estudiante encontrado: " + encontrado.getNombre());
                System.out.println("Estudiante encontrado: " + encontrado.getApellido());
                System.out.println("Edad: " + encontrado.getEdad());
                System.out.println("Promedio: " + encontrado.calcularPromedio());
                encontrado.mostrarMaterias();
            } else {
                System.out.println("No se encontró ningún estudiante con ese nombre.");
            }
            scanner.close();
        } else {
            System.out.println("Búsqueda cancelada.");
        }   
    }
}
