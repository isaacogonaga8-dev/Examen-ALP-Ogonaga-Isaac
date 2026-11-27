import java.util.Scanner;

public class Main {
    
    private static final double LIMITE_APROBACION = 14.0;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        GestionAcademica gestion = new GestionAcademica(LIMITE_APROBACION);
        GestorArchivos gestorArchivos = new GestorArchivos();

        
        gestion.setEstudiantes(gestorArchivos.cargarEstudiantes());

        int opcion = 0;
        do {
            mostrarMenu();
            opcion = leerEntero(scanner);

            switch (opcion) {
                case 1:
                    registrarNuevoEstudiante(scanner, gestion);
                    break;
                case 2:
                    gestion.listarEstudiantes();
                    break;
                case 3:
                    buscarEstudiante(scanner, gestion);
                    break;
                case 4:
                    gestion.generarReporteAcademico();
                    break;
                case 5:
                    gestorArchivos.guardarEstudiantes(gestion.getEstudiantes());
                    break;
                case 6:
                    System.out.println("Guardando registros antes de salir...");
                    gestorArchivos.guardarEstudiantes(gestion.getEstudiantes());
                    System.out.println("Saliendo del Sistema AulaLogic. Hasta pronto.");
                    break;
                default:
                    System.out.println("Opcion invalida. Por favor seleccione un numero entre 1 y 6.");
            }
        } while (opcion != 6);

        scanner.close();
    }

    private static void mostrarMenu() {
        System.out.println("\n=====================================");
        System.out.println("        SISTEMA AULALOGIC");
        System.out.println("=====================================");
        System.out.println("1. Registrar estudiante");
        System.out.println("2. Listar estudiantes");
        System.out.println("3. Buscar estudiante");
        System.out.println("4. Generar reporte academico");
        System.out.println("5. Guardar registros");
        System.out.println("6. Salir");
        System.out.println("=====================================");
        System.out.print("Seleccione una opcion: ");
    }

    private static void registrarNuevoEstudiante(Scanner scanner, GestionAcademica gestion) {
        System.out.println("\n--- REGISTRO DE ESTUDIANTE ---");
        String codigo;
        while (true) {
            System.out.print("Ingrese el codigo del estudiante: ");
            codigo = scanner.nextLine().trim();
            if (!esTextoValido(codigo)) {
                System.out.println("Error: El codigo no puede estar vacio ni contener punto y coma (;).");
            } else if (gestion.existeCodigo(codigo)) {
                System.out.println("Error: El codigo '" + codigo + "' ya se encuentra registrado.");
            } else {
                break;
            }
        }

        String nombre;
        while (true) {
            System.out.print("Ingrese el nombre completo: ");
            nombre = scanner.nextLine().trim();
            if (!esTextoValido(nombre)) {
                System.out.println("Error: El nombre no puede estar vacio ni contener punto y coma (;).");
            } else {
                break;
            }
        }

        int[] notas = new int[3];
        for (int i = 0; i < 3; i++) {
            notas[i] = leerCalificacion(scanner, i + 1);
        }

        Estudiante estudiante = new Estudiante(codigo, nombre, notas);
        gestion.registrarEstudiante(estudiante);
        System.out.println("Estudiante registrado con exito. Estado inicial: "
                + estudiante.obtenerEstado(gestion.getLimiteAprobacion()));
    }

    private static void buscarEstudiante(Scanner scanner, GestionAcademica gestion) {
        System.out.print("\nIngrese el codigo del estudiante a buscar: ");
        String codigo = scanner.nextLine().trim();
        Estudiante encontrado = gestion.buscarPorCodigo(codigo);

        if (encontrado != null) {
            System.out.println("\n--- ESTUDIANTE ENCONTRADO ---");
            System.out.println(encontrado.toDetalle(gestion.getLimiteAprobacion()));
        } else {
            System.out.println("Informacion: No existe ningun estudiante registrado con el codigo '" + codigo + "'.");
        }
    }

    private static boolean esTextoValido(String texto) {
        return texto != null && !texto.isEmpty() && !texto.contains(";");
    }

    private static int leerCalificacion(Scanner scanner, int numeroNota) {
        while (true) {
            System.out.print("Ingrese la calificacion " + numeroNota + " (0 - 20): ");
            String entrada = scanner.nextLine().trim();
            try {
                int nota = Integer.parseInt(entrada);
                if (nota >= 0 && nota <= 20) {
                    return nota;
                } else {
                    System.out.println("Error: La calificacion debe estar entre 0 y 20.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Debe ingresar un numero entero valido.");
            }
        }
    }

    private static int leerEntero(Scanner scanner) {
        String entrada = scanner.nextLine().trim();
        try {
            return Integer.parseInt(entrada);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
