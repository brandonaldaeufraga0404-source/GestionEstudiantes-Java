package control;

/**
 * Clase que representa a un Estudiante en el sistema.
 * Aplica los conceptos de encapsulamiento, atributos y constructores.
 */
class Estudiante {
    // 1. Definición de atributos (Propiedades del objeto)
    private String matricula;
    private String nombre;
    private String carrera;
    private double promedio;

    // 2. Constructor: Método especial para inicializar los objetos
    public Estudiante(String matricula, String nombre, String carrera, double promedio) {
        this.matricula = matricula;
        this.nombre = nombre;
        this.carrera = carrera;
        this.promedio = promedio;
    }

    // 3. Métodos de la clase (Comportamiento)
    
    // Método para mostrar la información completa del estudiante
    public void mostrarInformacion() {
        System.out.println("=== Datos del Estudiante ===");
        System.out.println("Matrícula: " + this.matricula);
        System.out.println("Nombre: " + this.nombre);
        System.out.println("Carrera: " + this.carrera);
        System.out.println("Promedio: " + this.promedio);
    }

    // Método que evalúa el estado académico según el promedio
    public void evaluarEstado() {
        if (this.promedio >= 70.0) {
            System.out.println("Estado: Regular (Aprobado).");
        } else {
            System.out.println("Estado: En riesgo académico.");
        }
        System.out.println("----------------------------");
    }

    // Métodos Getter y Setter (Opcionales para modificar o leer atributos específicos)
    public double getPromedio() {
        return promedio;
    }

    public void setPromedio(double nuevoPromedio) {
        this.promedio = nuevoPromedio;
    }
}

/**
 * Clase Principal donde se ejecuta la aplicación.
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("Iniciando Sistema de Gestión Escolar...\n");

        // 4. Instanciación de objetos a partir de la clase Estudiante
        // Usando tus datos reales para la presentación de la actividad
        Estudiante estudiante1 = new Estudiante("A202601", "Brandon Aldahir Gutiérrez Eufraga", "Ingeniería en Computación", 95.5);
        Estudiante estudiante2 = new Estudiante("A202602", "Carlos Gómez", "Ingeniería Mecánica", 64.0);

        // 5. Prueba y uso de los métodos de los objetos creados
        // Probando con el primer estudiante
        estudiante1.mostrarInformacion();
        estudiante1.evaluarEstado();

        // Probando con el segundo estudiante
        estudiante2.mostrarInformacion();
        estudiante2.evaluarEstado();
        
        // Modificando el promedio del estudiante en riesgo usando un método setter
        System.out.println("-> Actualizando promedio de Carlos por examen de recuperación...");
        estudiante2.setPromedio(75.0);
        
        // Volviendo a verificar su información corregida
        estudiante2.mostrarInformacion();
        estudiante2.evaluarEstado();
    }
}