import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {        
        Scanner scanner = new Scanner(System.in);
        // Crear una carrera
        Carrera carrera = new Carrera("Ingeniería en Sistemas");
        // Estudiantes por defecto  
        Estudiante e1 = new Estudiante("Lucía", "Lopez", 21, "Ingeniería en Sistemas", 9);
        Estudiante e2 = new Estudiante("Mateo", "Gomez", 22, "Ingeniería en Sistemas", 8);
        // Materias por defecto
        Materia m1 = new Materia("Programación", "PRO101", 6, 8.5);
        Materia m2 = new Materia("Matemática", "MAT102", 5, 9.0);
        Materia m3 = new Materia("Bases de Datos", "BD103", 4, 7.5);
        // Asignar materias a estudiantes
        e1.agregarMateria(m1);
        e1.agregarMateria(m2);
        // Asignar materias a estudiantes
        e2.agregarMateria(m1);
        e2.agregarMateria(m3);
        // Agregar estudiantes a la carrera
        carrera.agregarEstudiante(e1);
        carrera.agregarEstudiante(e2);


        // Ingresar nuevos estudiantes
        System.out.print("¿Cuántos estudiantes desea ingresar? ");
        int numEstudiantes = scanner.nextInt();
        for (int i = 0; i < numEstudiantes; i++) {
            Estudiante nuevoEstudiante = new Estudiante();

            System.out.println("Ingrese los datos del estudiante " + (i + 1) + ":");
            
            //sino quiero usar el validador de inputs usaria esto:
            //scanner.nextLine(); // Consumir el salto de línea
            //console.log("Nombre: ");
            //nuevoEstudiante.setNombre(scanner.nextLine());

            nuevoEstudiante.setNombre(ValidadorInput.leerStringValido("Nombre: "));
            
            nuevoEstudiante.setApellido(ValidadorInput.leerStringValido("Apellido: "));
            
            nuevoEstudiante.setEdad(ValidadorInput.leerIntValido("Edad (1-100): ", 1, 100));


            
            nuevoEstudiante.setPromedio(ValidadorInput.leerDoubleValido("Promedio: ", 1, 10));

            System.out.println("-------°-------");


        // Ingresar materias para el estudiante
        System.out.print("¿Cuántas materias desea ingresar para " + nuevoEstudiante.getNombre() + "? ");
        int numMaterias = scanner.nextInt();
        scanner.nextLine(); // Consumir el salto de línea
        for (int j = 0; j < numMaterias; j++) {
            Materia nuevaMateria = new Materia();

            System.out.println("Ingrese los datos de la materia " + (j + 1) + ":");
            
            nuevaMateria.setNombre(ValidadorInput.leerStringValido("Nombre de la materia: "));
         
            nuevaMateria.setCodigo(ValidadorInput.leerStringValido("Código de la materia: "));
            
            nuevaMateria.setCreditos(ValidadorInput.leerIntValido("Créditos (1-1000): ", 1, 1000));
            
            nuevaMateria.setCalificacion(ValidadorInput.leerDoubleValido("Calificación (1-10): ", 1, 10));
                        
            System.out.println("-------°-------");

            // Agregar materia al estudiante
            nuevoEstudiante.agregarMateria(nuevaMateria);
        }

        // Agregar estudiante a la carrera
        carrera.agregarEstudiante(nuevoEstudiante);
        }
        
        // Mostrar promedio de cada estudiante
        for (Estudiante e : carrera.getEstudiantes()) {
            System.out.println("Promedio de " + e.getNombre() + ": " + e.calcularPromedio());
            e.mostrarMaterias();
            System.out.println("-------°-------");
        }
        
        // Listar todos los estudiantes

        carrera.listarEstudiantes();
        
        System.out.println("-------°-------");
        //Buscar un estudiante por nombre
        carrera.buscarEstudianteConsola();
        
        scanner.close();
    }   
} 
