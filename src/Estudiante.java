public class Estudiante {
    private String codigo;
    private String nombre;
    private int[] notas;

    public Estudiante(String codigo, String nombre, int[] notas) {
        this.codigo = codigo;
        this.nombre = nombre;
        this.notas = notas;
    }

    public double calcularPromedio() {
        int suma = 0;
        for (int nota : notas) {
            suma += nota;
        }
        return (double) suma / notas.length;
    }

    public int obtenerNotaMaxima() {
        int max = notas[0];
        for (int i = 1; i < notas.length; i++) {
            if (notas[i] > max) {
                max = notas[i];
            }
        }
        return max;
    }

    public int obtenerNotaMinima() {
        int min = notas[0];
        for (int i = 1; i < notas.length; i++) {
            if (notas[i] < min) {
                min = notas[i];
            }
        }
        return min;
    }

    public String obtenerEstado(double limiteAprobacion) {
        return calcularPromedio() >= limiteAprobacion ? "APROBADO" : "REPROBADO";
    }

    public String getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public int[] getNotas() {
        return notas;
    }

    public String toFormatoArchivo() {
        return codigo + ";" + nombre + ";" + notas[0] + ";" + notas[1] + ";" + notas[2];
    }

    public String toDetalle(double limiteAprobacion) {
        return String.format(
            "Codigo: %s | Nombre: %s | Notas: [%d, %d, %d] | Promedio: %.2f | Max: %d | Min: %d | Estado: %s",
            codigo, nombre, notas[0], notas[1], notas[2],
            calcularPromedio(), obtenerNotaMaxima(), obtenerNotaMinima(), obtenerEstado(limiteAprobacion)
        );
    }
}
