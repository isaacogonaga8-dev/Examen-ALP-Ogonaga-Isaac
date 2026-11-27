import java.util.ArrayList;

public class GestionAcademica {
    private ArrayList<Estudiante> estudiantes;
    private final double limiteAprobacion;

    public GestionAcademica(double limiteAprobacion) {
        this.estudiantes = new ArrayList<>();
        this.limiteAprobacion = limiteAprobacion;
    }

    public void setEstudiantes(ArrayList<Estudiante> estudiantes) {
        this.estudiantes = estudiantes;
    }

    public ArrayList<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public double getLimiteAprobacion() {
        return limiteAprobacion;
    }

    public boolean existeCodigo(String codigo) {
        for (Estudiante e : estudiantes) {
            if (e.getCodigo().equalsIgnoreCase(codigo.trim())) {
                return true;
            }
        }
        return false;
    }

    public boolean registrarEstudiante(Estudiante nuevo) {
        if (existeCodigo(nuevo.getCodigo())) {
            return false;
        }
        estudiantes.add(nuevo);
        return true;
    }

    public Estudiante buscarPorCodigo(String codigo) {
        for (Estudiante e : estudiantes) {
            if (e.getCodigo().equalsIgnoreCase(codigo.trim())) {
                return e;
            }
        }
        return null;
    }

    public void listarEstudiantes() {
        if (estudiantes.isEmpty()) {
            System.out.println("No existen estudiantes registrados en el sistema.");
            return;
        }
        System.out.println("\n--- LISTADO DE ESTUDIANTES ---");
        for (Estudiante e : estudiantes) {
            System.out.println(e.toDetalle(limiteAprobacion));
        }
    }

    public void generarReporteAcademico() {
        if (estudiantes.isEmpty()) {
            System.out.println("No hay datos suficientes para generar el reporte (lista vacia).");
            return;
        }

        int total = estudiantes.size();
        int aprobados = 0;
        int reprobados = 0;
        double sumaPromedios = 0.0;

        Estudiante mejor = estudiantes.get(0);
        Estudiante peor = estudiantes.get(0);

        for (Estudiante e : estudiantes) {
            double prom = e.calcularPromedio();
            sumaPromedios += prom;

            if (prom >= limiteAprobacion) {
                aprobados++;
            } else {
                reprobados++;
            }

            if (prom > mejor.calcularPromedio()) {
                mejor = e;
            }
            if (prom < peor.calcularPromedio()) {
                peor = e;
            }
        }

        double promedioGeneral = sumaPromedios / total;
        double porcentajeAprobados = ((double) aprobados / total) * 100.0;

        System.out.println("\n==========================================");
        System.out.println("       REPORTE ACADEMICO DEL CURSO        ");
        System.out.println("==========================================");
        System.out.println("Limite de aprobacion aplicado : " + limiteAprobacion);
        System.out.println("Total de estudiantes          : " + total);
        System.out.println("Cantidad de aprobados         : " + aprobados);
        System.out.println("Cantidad de reprobados        : " + reprobados);
        System.out.printf("Promedio general del curso    : %.2f%n", promedioGeneral);
        System.out.printf("Porcentaje de aprobados       : %.2f%%%n", porcentajeAprobados);
        System.out.printf("Mayor promedio                : %s (%s) - %.2f%n",
                mejor.getNombre(), mejor.getCodigo(), mejor.calcularPromedio());
        System.out.printf("Menor promedio                : %s (%s) - %.2f%n",
                peor.getNombre(), peor.getCodigo(), peor.calcularPromedio());

        System.out.println("\n--- Estudiantes con promedio inferior al promedio general ---");
        boolean hayInferiores = false;
        for (Estudiante e : estudiantes) {
            if (e.calcularPromedio() < promedioGeneral) {
                System.out.printf("- %s (%s): %.2f%n", e.getNombre(), e.getCodigo(), e.calcularPromedio());
                hayInferiores = true;
            }
        }
        if (!hayInferiores) {
            System.out.println("Ningun estudiante tiene promedio inferior al general.");
        }

        
        ArrayList<Estudiante> ordenados = new ArrayList<>(estudiantes);
        for (int i = 0; i < ordenados.size() - 1; i++) {
            for (int j = 0; j < ordenados.size() - 1 - i; j++) {
                if (ordenados.get(j).calcularPromedio() < ordenados.get(j + 1).calcularPromedio()) {
                    Estudiante temp = ordenados.get(j);
                    ordenados.set(j, ordenados.get(j + 1));
                    ordenados.set(j + 1, temp);
                }
            }
        }

        System.out.println("\n--- Ranking ordenado de mayor a menor promedio ---");
        int pos = 1;
        for (Estudiante e : ordenados) {
            System.out.printf("%d. %s (%s) - Promedio: %.2f [%s]%n",
                    pos++, e.getNombre(), e.getCodigo(), e.calcularPromedio(), e.obtenerEstado(limiteAprobacion));
        }
        System.out.println("==========================================");
    }
}
