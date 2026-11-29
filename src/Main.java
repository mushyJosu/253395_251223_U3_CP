import java.util.Scanner;

public class Main {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        Arbol arbol = new Arbol();
        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero("Elige una opción: ");

            switch (opcion) {
                case 1:
                    agregarAlumno(arbol);
                    break;
                case 2:
                    if (arbol.estaVacio()) {
                        System.out.println("\nNo hay alumnos registrados.");
                    } else {
                        System.out.println("\nLISTA COMPLETA DE ALUMNOS");
                        System.out.printf("%-9s | %-20s%n", "Matricula", "Nombre");
                        System.out.println("-".repeat(32));
                        arbol.ordernarInorden();
                    }
                    break;
                case 3:
                    if (arbol.estaVacio()) {
                        System.out.println("\nNo hay alumnos registrados.");
                    } else {
                        System.out.println("\nALUMNOS CON PRÓRROGAS PENDIENTES");
                        System.out.printf("%-9s | %-20s | %-9s%n", "Matricula", "Nombre", "Prórrogas");
                        System.out.println("-".repeat(46));
                        arbol.mostrarInordenProrrogas();
                    }
                    break;
                case 0:
                    System.out.println("\nSaliendo del programa...");
                    break;
                default:
                    System.out.println("\nOpción no válida. Elige un número del 0 al 3.");
            }
        } while (opcion != 0);
    }

    static void mostrarMenu() {
        System.out.println("\nCONTROL ESCOLAR");
        System.out.println("1. Agregar estudiante");
        System.out.println("2. Ver lista completa de alumnos");
        System.out.println("3. Ver alumnos con prórrogas pendientes");
        System.out.println("0. Salir");
    }

    static void agregarAlumno(Arbol arbol) {
        System.out.println("\nAgregar estudiante");
        int matricula = leerEnRango("Matrícula (6 dígitos): ", 100000, 999999);
        String nombre = leerTexto("Nombre: ");
        int cuatrimestre = leerEnRango("Cuatrimestre (1-10): ", 1, 10);
        int prorrogas = leerEnRango("Prórrogas pendientes (0-10): ", 0, 10);

        boolean agregado = arbol.insertar(new Alumno(matricula, nombre, cuatrimestre, prorrogas));
        if (agregado) {
            System.out.println("Estudiante agregado correctamente.");
        } else {
            System.out.println("Ya existe un estudiante con la matrícula " + matricula + ".");
        }
    }

    // repite hasta que el usuario escriba un número válido
    static int leerEntero(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = sc.nextLine().trim();
            try {
                return Integer.parseInt(texto);
            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida: escribe un número entero.");
            }
        }
    }

    // Lee un entero y además exige que esté entre min y max
    static int leerEnRango(String mensaje, int min, int max) {
        while (true) {
            int numero = leerEntero(mensaje);
            if (numero >= min && numero <= max) {
                return numero;
            }
            System.out.println("Valor fuera de rango.");
        }
    }

    // Lee un texto que no esté vacío
    static String leerTexto(String mensaje) {
        while (true) {
            System.out.print(mensaje);
            String texto = sc.nextLine().trim();
            if (!texto.isEmpty()) {
                return texto;
            }
            System.out.println("El campo no puede estar vacío.");
        }
    }
}