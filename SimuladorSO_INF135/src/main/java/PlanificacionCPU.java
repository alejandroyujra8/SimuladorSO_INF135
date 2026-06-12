import java.util.ArrayList;
import java.util.Comparator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class PlanificacionCPU {

    public static class ResultadoProceso {
        String id;
        int llegada;
        int rafaga;
        int finalizacion;
        int retorno;
        int espera;

        public ResultadoProceso(String id, int llegada, int rafaga, int finalizacion) {
            this.id = id;
            this.llegada = llegada;
            this.rafaga = rafaga;
            this.finalizacion = finalizacion;
            this.retorno = finalizacion - llegada;
            this.espera = retorno - rafaga;
        }
    }

    public static class ResultadoCPU {
        String algoritmo;
        List<ResultadoProceso> tabla;
        List<String> gantt;
        double promedioEspera;
        double promedioRetorno;
        int tiempoTotal;

        public ResultadoCPU(String algoritmo) {
            this.algoritmo = algoritmo;
            this.tabla = new ArrayList<>();
            this.gantt = new ArrayList<>();
        }

        public void calcularMetricas() {
            int sumaEspera = 0;
            int sumaRetorno = 0;

            for (ResultadoProceso r : tabla) {
                sumaEspera += r.espera;
                sumaRetorno += r.retorno;
            }

            if (!tabla.isEmpty()) {
                promedioEspera = (double) sumaEspera / tabla.size();
                promedioRetorno = (double) sumaRetorno / tabla.size();
            }
        }

        public void imprimirResumen() {
            System.out.println("\nALGORITMO: " + algoritmo);
            System.out.println("Orden de ejecucion:");
            for (String paso : gantt) {
                System.out.print(paso + " ");
            }

            System.out.println("\n\nTabla de resultados:");
            System.out.println("Proceso\tLlegada\tRafaga\tFinal\tRetorno\tEspera");

            for (ResultadoProceso r : tabla) {
                System.out.println(
                    r.id + "\t" +
                    r.llegada + "\t" +
                    r.rafaga + "\t" +
                    r.finalizacion + "\t" +
                    r.retorno + "\t" +
                    r.espera
                );
            }

            System.out.printf("\nTiempo promedio de espera: %.2f\n", promedioEspera);
            System.out.printf("Tiempo promedio de retorno: %.2f\n", promedioRetorno);
            System.out.println("Tiempo total de simulacion: " + tiempoTotal);
        }
    }

    public static ResultadoCPU ejecutarFCFS(List<Proceso> procesos) {
        List<Proceso> lista = copiarLista(procesos);

        lista.sort(
            Comparator.comparingInt(Proceso::getLlegada)
                      .thenComparing(Proceso::getId)
        );

        ResultadoCPU resultado = new ResultadoCPU("FCFS - First Come First Served");
        int tiempo = 0;

        for (Proceso p : lista) {
            if (tiempo < p.getLlegada()) {
                tiempo = p.getLlegada();
            }

            int inicio = tiempo;
            int fin = inicio + p.getRafaga();

            resultado.gantt.add(p.getId() + "[" + inicio + "-" + fin + "]");
            resultado.tabla.add(new ResultadoProceso(p.getId(), p.getLlegada(), p.getRafaga(), fin));
            tiempo = fin;
        }

        resultado.tiempoTotal = tiempo;
        resultado.calcularMetricas();
        return resultado;
    }

    public static ResultadoCPU ejecutarSJF(List<Proceso> procesos) {
        List<Proceso> lista = copiarLista(procesos);
        boolean[] terminado = new boolean[lista.size()];
        int completados = 0;
        int tiempo = 0;

        ResultadoCPU resultado = new ResultadoCPU("SJF - Shortest Job First");

        while (completados < lista.size()) {
            int indiceElegido = -1;

            for (int i = 0; i < lista.size(); i++) {
                Proceso actual = lista.get(i);

                if (!terminado[i] && actual.getLlegada() <= tiempo) {
                    if (indiceElegido == -1) {
                        indiceElegido = i;
                    } else {
                        Proceso elegido = lista.get(indiceElegido);

                        if (actual.getRafaga() < elegido.getRafaga()) {
                            indiceElegido = i;
                        } else if (actual.getRafaga() == elegido.getRafaga()
                                && actual.getLlegada() < elegido.getLlegada()) {
                            indiceElegido = i;
                        }
                    }
                }
            }

            if (indiceElegido == -1) {
                int menorLlegada = Integer.MAX_VALUE;

                for (int i = 0; i < lista.size(); i++) {
                    if (!terminado[i] && lista.get(i).getLlegada() < menorLlegada) {
                        menorLlegada = lista.get(i).getLlegada();
                    }
                }

                tiempo = menorLlegada;
            } else {
                Proceso p = lista.get(indiceElegido);
                int inicio = tiempo;
                int fin = inicio + p.getRafaga();

                resultado.gantt.add(p.getId() + "[" + inicio + "-" + fin + "]");
                resultado.tabla.add(new ResultadoProceso(p.getId(), p.getLlegada(), p.getRafaga(), fin));

                tiempo = fin;
                terminado[indiceElegido] = true;
                completados++;
            }
        }

        resultado.tiempoTotal = tiempo;
        resultado.calcularMetricas();
        return resultado;
    }

    public static ResultadoCPU ejecutarRoundRobin(List<Proceso> procesos, int quantum) {
        List<Proceso> lista = copiarLista(procesos);

        lista.sort(
            Comparator.comparingInt(Proceso::getLlegada)
                      .thenComparing(Proceso::getId)
        );

        int n = lista.size();
        int[] restante = new int[n];
        int[] finalizacion = new int[n];

        for (int i = 0; i < n; i++) {
            restante[i] = lista.get(i).getRafaga();
        }

        Queue<Integer> cola = new LinkedList<>();
        ResultadoCPU resultado = new ResultadoCPU("Round Robin - Quantum " + quantum);

        int tiempo = 0;
        int indiceLlegada = 0;
        int completados = 0;

        while (completados < n) {
            if (cola.isEmpty() && indiceLlegada < n && tiempo < lista.get(indiceLlegada).getLlegada()) {
                tiempo = lista.get(indiceLlegada).getLlegada();
            }

            while (indiceLlegada < n && lista.get(indiceLlegada).getLlegada() <= tiempo) {
                cola.add(indiceLlegada);
                indiceLlegada++;
            }

            if (cola.isEmpty()) {
                continue;
            }

            int indiceProceso = cola.poll();
            Proceso p = lista.get(indiceProceso);

            int inicio = tiempo;
            int ejecucion = Math.min(quantum, restante[indiceProceso]);
            tiempo += ejecucion;
            restante[indiceProceso] -= ejecucion;

            resultado.gantt.add(p.getId() + "[" + inicio + "-" + tiempo + "]");

            while (indiceLlegada < n && lista.get(indiceLlegada).getLlegada() <= tiempo) {
                cola.add(indiceLlegada);
                indiceLlegada++;
            }

            if (restante[indiceProceso] > 0) {
                cola.add(indiceProceso);
            } else {
                finalizacion[indiceProceso] = tiempo;
                completados++;
            }
        }

        for (int i = 0; i < n; i++) {
            Proceso p = lista.get(i);
            resultado.tabla.add(new ResultadoProceso(p.getId(), p.getLlegada(), p.getRafaga(), finalizacion[i]));
        }

        resultado.tiempoTotal = tiempo;
        resultado.calcularMetricas();
        return resultado;
    }

    private static List<Proceso> copiarLista(List<Proceso> procesos) {
        List<Proceso> copia = new ArrayList<>();

        for (Proceso p : procesos) {
            copia.add(p.copiar());
        }

        return copia;
    }

    public static void imprimirEntrada(List<Proceso> procesos) {
        System.out.println("DATOS DE ENTRADA - PROCESOS");
        System.out.println("Proceso\tLlegada\tRafaga");

        for (Proceso p : procesos) {
            System.out.println(p.getId() + "\t" + p.getLlegada() + "\t" + p.getRafaga());
        }
    }
}
