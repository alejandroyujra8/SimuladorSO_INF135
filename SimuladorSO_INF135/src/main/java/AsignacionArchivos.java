import java.util.ArrayList;
import java.util.List;

public class AsignacionArchivos {

    public static class ResultadoArchivo {
        String metodo;
        int totalOperaciones;
        int archivosAsignados;
        int archivosRechazados;
        int bloquesTotales;
        int bloquesUsados;
        int bloquesLibres;
        List<String> detalle;

        public ResultadoArchivo(String metodo, int totalOperaciones, int bloquesTotales) {
            this.metodo = metodo;
            this.totalOperaciones = totalOperaciones;
            this.bloquesTotales = bloquesTotales;
            this.detalle = new ArrayList<>();
        }

        public void calcularMetricas(boolean[] disco) {
            bloquesUsados = 0;
            for (boolean ocupado : disco) {
                if (ocupado) {
                    bloquesUsados++;
                }
            }
            bloquesLibres = bloquesTotales - bloquesUsados;
        }

        public void imprimirResumen(int maximoOperaciones) {
            System.out.println("\nMETODO: " + metodo);
            System.out.println("Total de operaciones: " + totalOperaciones);
            System.out.println("Bloques totales del disco: " + bloquesTotales);

            System.out.println("\nProceso de asignacion:");
            int limite = Math.min(maximoOperaciones, detalle.size());

            for (int i = 0; i < limite; i++) {
                System.out.println(detalle.get(i));
            }

            if (detalle.size() > maximoOperaciones) {
                System.out.println("... Se muestran solo las primeras " + maximoOperaciones + " operaciones.");
            }

            System.out.println("\nDatos de salida:");
            System.out.println("Archivos asignados: " + archivosAsignados);
            System.out.println("Archivos rechazados: " + archivosRechazados);
            System.out.println("Bloques usados: " + bloquesUsados);
            System.out.println("Bloques libres: " + bloquesLibres);
        }
    }

    public static ResultadoArchivo ejecutarContigua(List<SolicitudArchivo> solicitudes, int bloquesTotales) {
        boolean[] disco = new boolean[bloquesTotales];
        ResultadoArchivo resultado = new ResultadoArchivo("Asignacion contigua", solicitudes.size(), bloquesTotales);

        for (SolicitudArchivo solicitud : solicitudes) {
            int inicio = buscarEspacioContiguo(disco, solicitud.getTamanioBloques());

            if (inicio == -1) {
                resultado.archivosRechazados++;
                resultado.detalle.add(solicitud.getNombre() + " requiere " + solicitud.getTamanioBloques()
                    + " bloques -> Rechazado, no existe espacio contiguo suficiente");
            } else {
                List<Integer> bloques = new ArrayList<>();

                for (int i = inicio; i < inicio + solicitud.getTamanioBloques(); i++) {
                    disco[i] = true;
                    bloques.add(i);
                }

                resultado.archivosAsignados++;
                resultado.detalle.add(solicitud.getNombre() + " requiere " + solicitud.getTamanioBloques()
                    + " bloques -> Asignado en bloques " + bloques);
            }
        }

        resultado.calcularMetricas(disco);
        return resultado;
    }

    public static ResultadoArchivo ejecutarEnlazada(List<SolicitudArchivo> solicitudes, int bloquesTotales) {
        boolean[] disco = new boolean[bloquesTotales];
        ResultadoArchivo resultado = new ResultadoArchivo("Asignacion enlazada", solicitudes.size(), bloquesTotales);

        for (SolicitudArchivo solicitud : solicitudes) {
            List<Integer> libres = obtenerBloquesLibres(disco, solicitud.getTamanioBloques());

            if (libres.size() < solicitud.getTamanioBloques()) {
                resultado.archivosRechazados++;
                resultado.detalle.add(solicitud.getNombre() + " requiere " + solicitud.getTamanioBloques()
                    + " bloques -> Rechazado, no hay bloques libres suficientes");
            } else {
                for (int bloque : libres) {
                    disco[bloque] = true;
                }

                resultado.archivosAsignados++;
                resultado.detalle.add(solicitud.getNombre() + " requiere " + solicitud.getTamanioBloques()
                    + " bloques -> Cadena " + formatearCadena(libres));
            }
        }

        resultado.calcularMetricas(disco);
        return resultado;
    }

    public static ResultadoArchivo ejecutarIndexada(List<SolicitudArchivo> solicitudes, int bloquesTotales) {
        boolean[] disco = new boolean[bloquesTotales];
        ResultadoArchivo resultado = new ResultadoArchivo("Asignacion indexada", solicitudes.size(), bloquesTotales);

        for (SolicitudArchivo solicitud : solicitudes) {
            int bloquesNecesarios = solicitud.getTamanioBloques() + 1;
            List<Integer> libres = obtenerBloquesLibres(disco, bloquesNecesarios);

            if (libres.size() < bloquesNecesarios) {
                resultado.archivosRechazados++;
                resultado.detalle.add(solicitud.getNombre() + " requiere " + solicitud.getTamanioBloques()
                    + " bloques de datos y 1 bloque indice -> Rechazado, espacio insuficiente");
            } else {
                int bloqueIndice = libres.get(0);
                List<Integer> datos = new ArrayList<>();

                disco[bloqueIndice] = true;

                for (int i = 1; i < libres.size(); i++) {
                    int bloque = libres.get(i);
                    disco[bloque] = true;
                    datos.add(bloque);
                }

                resultado.archivosAsignados++;
                resultado.detalle.add(solicitud.getNombre() + " requiere " + solicitud.getTamanioBloques()
                    + " bloques -> Indice " + bloqueIndice + " apunta a " + datos);
            }
        }

        resultado.calcularMetricas(disco);
        return resultado;
    }

    private static int buscarEspacioContiguo(boolean[] disco, int tamanio) {
        int contador = 0;
        int inicio = 0;

        for (int i = 0; i < disco.length; i++) {
            if (!disco[i]) {
                if (contador == 0) {
                    inicio = i;
                }
                contador++;

                if (contador == tamanio) {
                    return inicio;
                }
            } else {
                contador = 0;
            }
        }

        return -1;
    }

    private static List<Integer> obtenerBloquesLibres(boolean[] disco, int cantidad) {
        List<Integer> libres = new ArrayList<>();

        for (int i = 0; i < disco.length && libres.size() < cantidad; i++) {
            if (!disco[i]) {
                libres.add(i);
            }
        }

        return libres;
    }

    private static String formatearCadena(List<Integer> bloques) {
        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < bloques.size(); i++) {
            sb.append(bloques.get(i));
            if (i < bloques.size() - 1) {
                sb.append(" -> ");
            }
        }

        return sb.toString();
    }

    public static void imprimirEntrada(List<SolicitudArchivo> solicitudes, int bloquesTotales) {
        System.out.println("DATOS DE ENTRADA - ARCHIVOS");
        System.out.println("Cantidad de operaciones: " + solicitudes.size());
        System.out.println("Bloques totales del disco: " + bloquesTotales);
        System.out.println("Solicitudes de archivos:");
        System.out.println("Archivo\tBloques requeridos");

        for (SolicitudArchivo solicitud : solicitudes) {
            System.out.println(solicitud.getNombre() + "\t" + solicitud.getTamanioBloques());
        }
    }
}
