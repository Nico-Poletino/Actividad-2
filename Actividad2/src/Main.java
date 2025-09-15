import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        System.out.println("\nDemostración del método toString() con herencia \n");
        
        List<Estudiante> listaEstudiantes = new ArrayList<>();
        
        Estudiante estudiante1 = new Estudiante("Juan", 20, "Ingeniería en Sistemas");
        Estudiante estudiante2 = new Estudiante("María", 22, "Diseño Gráfico");
        Estudiante estudiante3 = new Estudiante("Pedro", 21, "Medicina");
        Estudiante estudiante4 = new Estudiante("Ana", 19, "Psicología");
        Estudiante estudiante5 = new Estudiante("Carlos", 23, "Derecho");
        
        listaEstudiantes.add(estudiante1);
        listaEstudiantes.add(estudiante2);
        listaEstudiantes.add(estudiante3);
        listaEstudiantes.add(estudiante4);
        listaEstudiantes.add(estudiante5);
        
        System.out.println("1: ESTUDIANTES:");
        for (int i = 0; i < listaEstudiantes.size(); i++) {
            System.out.println("Estudiante Nº" + (i + 1) + ": " + listaEstudiantes.get(i));
        }
        
        System.out.println("\n2: LISTA COMPLETA:");
        System.out.println(listaEstudiantes);
        
        System.out.println("\n3: DEMOSTRACIÓN CON OBJETOS PERSONA:");
        Persona persona1 = new Persona("Roberto", 30);
        Persona persona2 = new Persona("Laura", 25);
        
        System.out.println("Persona 1: " + persona1);
        System.out.println("Persona 2: " + persona2);
    }
}