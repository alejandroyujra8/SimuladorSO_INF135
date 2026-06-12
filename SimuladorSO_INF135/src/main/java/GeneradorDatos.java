import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GeneradorDatos {
    private static final long SEMILLA = 1352026L;

    public static List<Proceso> generarProcesosCPU(int cantidad) {
        Random random = new Random(SEMILLA);
        List<Proceso> procesos = new ArrayList<>();

        for (int i = 1; i <= cantidad; i++) {
            String id = String.format("P%03d", i);
            int llegada = random.nextInt(100);
            int rafaga = 1 + random.nextInt(12);
            procesos.add(new Proceso(id, llegada, rafaga));
        }

        return procesos;
    }

    public static List<Proceso> procesosPruebaCPU() {
        List<Proceso> procesos = new ArrayList<>();
        procesos.add(new Proceso("P1", 0, 6));
        procesos.add(new Proceso("P2", 2, 4));
        procesos.add(new Proceso("P3", 4, 8));
        procesos.add(new Proceso("P4", 6, 3));
        procesos.add(new Proceso("P5", 8, 5));
        return procesos;
    }

    public static int[] generarReferenciasPaginas(int cantidad) {
        Random random = new Random(SEMILLA + 1);
        int[] referencias = new int[cantidad];

        for (int i = 0; i < cantidad; i++) {
            referencias[i] = random.nextInt(10);
        }

        return referencias;
    }

    public static int[] referenciasPruebaMemoria() {
        return new int[] { 1, 2, 3, 4, 1, 2, 5, 1, 2, 3, 4, 5 };
    }

    public static int[] generarSolicitudesDisco(int cantidad) {
        Random random = new Random(SEMILLA + 2);
        int[] solicitudes = new int[cantidad];

        for (int i = 0; i < cantidad; i++) {
            solicitudes[i] = random.nextInt(200);
        }

        return solicitudes;
    }

    public static int[] solicitudesPruebaDisco() {
        return new int[] { 82, 170, 43, 140, 24, 16, 190 };
    }

    public static List<SolicitudArchivo> generarSolicitudesArchivos(int cantidad) {
        Random random = new Random(SEMILLA + 3);
        List<SolicitudArchivo> solicitudes = new ArrayList<>();

        for (int i = 1; i <= cantidad; i++) {
            String nombre = String.format("A%03d", i);
            int tamanio = 1 + random.nextInt(6);
            solicitudes.add(new SolicitudArchivo(nombre, tamanio));
        }

        return solicitudes;
    }

    public static List<SolicitudArchivo> solicitudesPruebaArchivos() {
        List<SolicitudArchivo> solicitudes = new ArrayList<>();
        solicitudes.add(new SolicitudArchivo("A1", 4));
        solicitudes.add(new SolicitudArchivo("A2", 6));
        solicitudes.add(new SolicitudArchivo("A3", 3));
        solicitudes.add(new SolicitudArchivo("A4", 5));
        solicitudes.add(new SolicitudArchivo("A5", 2));
        return solicitudes;
    }
}
