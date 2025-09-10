import java.util.ArrayList;

class Alumno {
    int id;
    String nombre;
    double calificacion;

    Alumno(int id, String nombre, double calificacion) {
        this.id = id;
        this.nombre = nombre;
        this.calificacion = calificacion;
    }

    @Override
    public String toString() {
        return "ID: " + id + ", Nombre: " + nombre + ", Calificación: " + calificacion;
    }
}

public class Main {
    public static void main(String[] args) {
        ArrayList<Alumno> alumnos = new ArrayList<>();
        
        // Agregar alumnos
        alumnos.add(new Alumno(1, "Juan", 85));
        alumnos.add(new Alumno(2, "Maria", 90));
        alumnos.add(new Alumno(3, "Pedro", 55));
        alumnos.add(new Alumno(4, "Ana", 70));
        alumnos.add(new Alumno(5, "Luis", 50));
        alumnos.add(new Alumno(6, "Sofia", 88));
        
        // Calcular promedio
        double suma = 0;
        for (Alumno alumno : alumnos) {
            suma += alumno.calificacion;
        }
        double promedio = suma / alumnos.size();
        System.out.println("Promedio: " + promedio);
        
        // Eliminar calificación reprobatoria
        alumnos.removeIf(alumno -> alumno.calificacion < 60);
        
        // Mostrar lista actualizada
        System.out.println("\nLista actualizada:");
        for (Alumno alumno : alumnos) {
            System.out.println(alumno);
        }
    }
}
