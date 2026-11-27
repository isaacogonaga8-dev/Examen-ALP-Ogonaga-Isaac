import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class GestorArchivos {
    private static final String CARPETA = "datos";
    private static final String RUTA_ARCHIVO = CARPETA + File.separator + "estudiantes.txt";

    public void guardarEstudiantes(ArrayList<Estudiante> estudiantes) {
        File directorio = new File(CARPETA);
        if (!directorio.exists()) {
            directorio.mkdirs();
        }

        try (BufferedWriter bw = new BufferedWriter(new FileWriter(RUTA_ARCHIVO, false))) {
            for (Estudiante e : estudiantes) {
                bw.write(e.toFormatoArchivo());
                bw.newLine();
            }
            System.out.println("Registros guardados correctamente en " + RUTA_ARCHIVO);
        } catch (IOException e) {
            System.out.println("Error al guardar el archivo: " + e.getMessage());
        }
    }

    public ArrayList<Estudiante> cargarEstudiantes() {
        ArrayList<Estudiante> lista = new ArrayList<>();
        File archivo = new File(RUTA_ARCHIVO);

        if (!archivo.exists()) {
            System.out.println("Aviso: No se encontro archivo previo (" + RUTA_ARCHIVO + "). Se iniciara con lista vacia.");
            return lista;
        }

        try (BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            int numLinea = 0;
            while ((linea = br.readLine()) != null) {
                numLinea++;
                if (linea.trim().isEmpty()) {
                    continue;
                }
                String[] partes = linea.split(";");
                if (partes.length == 5) {
                    try {
                        String codigo = partes[0].trim();
                        String nombre = partes[1].trim();
                        int n1 = Integer.parseInt(partes[2].trim());
                        int n2 = Integer.parseInt(partes[3].trim());
                        int n3 = Integer.parseInt(partes[4].trim());

                        if (!codigo.isEmpty() && !nombre.isEmpty()
                                && validarRango(n1) && validarRango(n2) && validarRango(n3)) {
                            lista.add(new Estudiante(codigo, nombre, new int[]{n1, n2, n3}));
                        }
                    } catch (NumberFormatException ex) {
                        System.out.println("Advertencia: Datos numericos invalidos en linea " + numLinea);
                    }
                } else {
                    System.out.println("Advertencia: Formato incorrecto en linea " + numLinea);
                }
            }
            System.out.println("Se cargaron " + lista.size() + " registro(s) desde " + RUTA_ARCHIVO);
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }

        return lista;
    }

    private boolean validarRango(int nota) {
        return nota >= 0 && nota <= 20;
    }
}
