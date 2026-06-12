import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;

public class ReemplazoPaginas {

    public static class PasoMemoria {
        int referencia;
        List<Integer> estadoMarcos;
        String resultado;
        String detalle;

        public PasoMemoria(int referencia, List<Integer> estadoMarcos, String resultado, String detalle) {
            this.referencia = referencia;
            this.estadoMarcos = new ArrayList<>(estadoMarcos);
            this.resultado = resultado;
            this.detalle = detalle;
        }
    }

    public static class ResultadoMemoria {
        String algoritmo;
        int cantidadMarcos;
        int totalReferencias;
        int fallos;
        int aciertos;
        double tasaFallos;
        double tasaAciertos;
        List<PasoMemoria> pasos;

        public ResultadoMemoria(String algoritmo, int cantidadMarcos, int totalReferencias) {
            this.algoritmo = algoritmo;
            this.cantidadMarcos = cantidadMarcos;
            this.totalReferencias = totalReferencias;
            this.pasos = new ArrayList<>();
        }

        public void calcularMetricas() {
            aciertos = totalReferencias - fallos;
            tasaFallos = (double) fallos / totalReferencias;
            tasaAciertos = (double) aciertos / totalReferencias;
        }

        public void imprimirResumen(int maximoPasos) {
            System.out.println("\nALGORITMO: " + algoritmo);
            System.out.println("Cantidad de marcos: " + cantidadMarcos);
            System.out.println("Total de referencias: " + totalReferencias);
            System.out.println("\nProceso de simulacion:");
            System.out.println("Ref\tMarcos\t\tResultado\tDetalle");

            int limite = Math.min(maximoPasos, pasos.size());

            for (int i = 0; i < limite; i++) {
                PasoMemoria p = pasos.get(i);
                System.out.println(
                    p.referencia + "\t" +
                    formatearMarcos(p.estadoMarcos, cantidadMarcos) + "\t" +
                    p.resultado + "\t\t" +
                    p.detalle
                );
            }

            if (pasos.size() > maximoPasos) {
                System.out.println("... Se muestran solo los primeros " + maximoPasos + " pasos.");
            }

            System.out.println("\nDatos de salida:");
            System.out.println("Fallos de pagina: " + fallos);
            System.out.println("Aciertos: " + aciertos);
            System.out.printf("Tasa de fallos: %.2f%%\n", tasaFallos * 100);
            System.out.printf("Tasa de aciertos: %.2f%%\n", tasaAciertos * 100);
        }
    }

    public static ResultadoMemoria ejecutarFIFO(int[] referencias, int cantidadMarcos) {
        ResultadoMemoria resultado = new ResultadoMemoria("FIFO - First In First Out", cantidadMarcos, referencias.length);
        List<Integer> marcos = new ArrayList<>();
        Queue<Integer> ordenLlegada = new LinkedList<>();

        for (int ref : referencias) {
            if (marcos.contains(ref)) {
                resultado.pasos.add(new PasoMemoria(ref, marcos, "Acierto", "La pagina ya esta en memoria"));
            } else {
                resultado.fallos++;

                if (marcos.size() < cantidadMarcos) {
                    marcos.add(ref);
                    ordenLlegada.add(ref);
                    resultado.pasos.add(new PasoMemoria(ref, marcos, "Fallo", "Se carga la pagina en un marco libre"));
                } else {
                    int victima = ordenLlegada.poll();
                    int posicion = marcos.indexOf(victima);
                    marcos.set(posicion, ref);
                    ordenLlegada.add(ref);
                    resultado.pasos.add(new PasoMemoria(ref, marcos, "Fallo", "Sale pagina " + victima));
                }
            }
        }

        resultado.calcularMetricas();
        return resultado;
    }

    public static ResultadoMemoria ejecutarLRU(int[] referencias, int cantidadMarcos) {
        ResultadoMemoria resultado = new ResultadoMemoria("LRU - Least Recently Used", cantidadMarcos, referencias.length);
        List<Integer> marcos = new ArrayList<>();
        Map<Integer, Integer> ultimoUso = new HashMap<>();

        for (int i = 0; i < referencias.length; i++) {
            int ref = referencias[i];

            if (marcos.contains(ref)) {
                ultimoUso.put(ref, i);
                resultado.pasos.add(new PasoMemoria(ref, marcos, "Acierto", "Se actualiza el ultimo uso"));
            } else {
                resultado.fallos++;

                if (marcos.size() < cantidadMarcos) {
                    marcos.add(ref);
                    ultimoUso.put(ref, i);
                    resultado.pasos.add(new PasoMemoria(ref, marcos, "Fallo", "Se carga la pagina en un marco libre"));
                } else {
                    int victima = marcos.get(0);
                    int menorUso = ultimoUso.get(victima);

                    for (int pagina : marcos) {
                        int uso = ultimoUso.get(pagina);
                        if (uso < menorUso) {
                            menorUso = uso;
                            victima = pagina;
                        }
                    }

                    int posicion = marcos.indexOf(victima);
                    marcos.set(posicion, ref);
                    ultimoUso.remove(victima);
                    ultimoUso.put(ref, i);
                    resultado.pasos.add(new PasoMemoria(ref, marcos, "Fallo", "Sale pagina " + victima));
                }
            }
        }

        resultado.calcularMetricas();
        return resultado;
    }

    public static ResultadoMemoria ejecutarOptimo(int[] referencias, int cantidadMarcos) {
        ResultadoMemoria resultado = new ResultadoMemoria("OPTIMO - Reemplazo optimo", cantidadMarcos, referencias.length);
        List<Integer> marcos = new ArrayList<>();

        for (int i = 0; i < referencias.length; i++) {
            int ref = referencias[i];

            if (marcos.contains(ref)) {
                resultado.pasos.add(new PasoMemoria(ref, marcos, "Acierto", "La pagina ya esta en memoria"));
            } else {
                resultado.fallos++;

                if (marcos.size() < cantidadMarcos) {
                    marcos.add(ref);
                    resultado.pasos.add(new PasoMemoria(ref, marcos, "Fallo", "Se carga la pagina en un marco libre"));
                } else {
                    int victima = seleccionarVictimaOptima(referencias, marcos, i + 1);
                    int posicion = marcos.indexOf(victima);
                    marcos.set(posicion, ref);
                    resultado.pasos.add(new PasoMemoria(ref, marcos, "Fallo", "Sale pagina " + victima));
                }
            }
        }

        resultado.calcularMetricas();
        return resultado;
    }

    private static int seleccionarVictimaOptima(int[] referencias, List<Integer> marcos, int inicioBusqueda) {
        int victima = marcos.get(0);
        int usoMasLejano = -1;

        for (int pagina : marcos) {
            int proximoUso = buscarProximoUso(referencias, pagina, inicioBusqueda);

            if (proximoUso == -1) {
                return pagina;
            }

            if (proximoUso > usoMasLejano) {
                usoMasLejano = proximoUso;
                victima = pagina;
            }
        }

        return victima;
    }

    private static int buscarProximoUso(int[] referencias, int pagina, int inicioBusqueda) {
        for (int i = inicioBusqueda; i < referencias.length; i++) {
            if (referencias[i] == pagina) {
                return i;
            }
        }

        return -1;
    }

    public static void imprimirEntrada(int[] referencias, int cantidadMarcos) {
        System.out.println("DATOS DE ENTRADA - MEMORIA");
        System.out.println("Cantidad de referencias: " + referencias.length);
        System.out.println("Cantidad de marcos: " + cantidadMarcos);
        System.out.println("Cadena de referencias:");

        for (int i = 0; i < referencias.length; i++) {
            System.out.print(referencias[i] + " ");
            if ((i + 1) % 25 == 0) {
                System.out.println();
            }
        }

        System.out.println();
    }

    private static String formatearMarcos(List<Integer> marcos, int cantidadMarcos) {
        StringBuilder sb = new StringBuilder("[ ");

        for (int i = 0; i < cantidadMarcos; i++) {
            if (i < marcos.size()) {
                sb.append(marcos.get(i));
            } else {
                sb.append("-");
            }

            if (i < cantidadMarcos - 1) {
                sb.append(" ");
            }
        }

        sb.append(" ]");
        return sb.toString();
    }
}
