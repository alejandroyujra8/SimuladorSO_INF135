import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class PlanificacionDisco {

    public static class ResultadoDisco {
        String algoritmo;
        int cabezalInicial;
        int totalSolicitudes;
        int movimientoTotal;
        double promedioMovimiento;
        List<String> recorrido;
        List<String> detalleMovimientos;

        public ResultadoDisco(String algoritmo, int cabezalInicial, int totalSolicitudes) {
            this.algoritmo = algoritmo;
            this.cabezalInicial = cabezalInicial;
            this.totalSolicitudes = totalSolicitudes;
            this.recorrido = new ArrayList<>();
            this.detalleMovimientos = new ArrayList<>();
        }

        public void calcularMetricas() {
            if (totalSolicitudes > 0) {
                promedioMovimiento = (double) movimientoTotal / totalSolicitudes;
            }
        }

        public void imprimirResumen(int maximoPasos) {
            System.out.println("\nALGORITMO: " + algoritmo);
            System.out.println("Cabezal inicial: " + cabezalInicial);
            System.out.println("Total de solicitudes: " + totalSolicitudes);
            System.out.println("\nRecorrido del cabezal:");
            System.out.print(cabezalInicial);

            int limiteRecorrido = Math.min(maximoPasos, recorrido.size());

            for (int i = 0; i < limiteRecorrido; i++) {
                System.out.print(" -> " + recorrido.get(i));
            }

            if (recorrido.size() > maximoPasos) {
                System.out.print(" -> ...");
            }

            System.out.println();
            System.out.println("\nMovimiento por paso:");
            int limiteDetalle = Math.min(maximoPasos, detalleMovimientos.size());

            for (int i = 0; i < limiteDetalle; i++) {
                System.out.println(detalleMovimientos.get(i));
            }

            if (detalleMovimientos.size() > maximoPasos) {
                System.out.println("... Se muestran solo los primeros " + maximoPasos + " movimientos.");
            }

            System.out.println("\nDatos de salida:");
            System.out.println("Movimiento total del cabezal: " + movimientoTotal);
            System.out.printf("Promedio de movimiento por solicitud: %.2f\n", promedioMovimiento);
        }
    }

    public static ResultadoDisco ejecutarFCFS(int[] solicitudes, int cabezalInicial) {
        ResultadoDisco resultado = new ResultadoDisco("FCFS - First Come First Served", cabezalInicial, solicitudes.length);
        int actual = cabezalInicial;

        for (int solicitud : solicitudes) {
            int movimiento = Math.abs(actual - solicitud);
            resultado.recorrido.add(String.valueOf(solicitud));
            resultado.detalleMovimientos.add(actual + " -> " + solicitud + " = " + movimiento);
            resultado.movimientoTotal += movimiento;
            actual = solicitud;
        }

        resultado.calcularMetricas();
        return resultado;
    }

    public static ResultadoDisco ejecutarSSTF(int[] solicitudes, int cabezalInicial) {
        ResultadoDisco resultado = new ResultadoDisco("SSTF - Shortest Seek Time First", cabezalInicial, solicitudes.length);
        boolean[] atendido = new boolean[solicitudes.length];
        int atendidas = 0;
        int actual = cabezalInicial;

        while (atendidas < solicitudes.length) {
            int indiceElegido = -1;
            int menorDistancia = Integer.MAX_VALUE;

            for (int i = 0; i < solicitudes.length; i++) {
                if (!atendido[i]) {
                    int distancia = Math.abs(actual - solicitudes[i]);

                    if (distancia < menorDistancia) {
                        menorDistancia = distancia;
                        indiceElegido = i;
                    } else if (distancia == menorDistancia && indiceElegido != -1) {
                        if (solicitudes[i] < solicitudes[indiceElegido]) {
                            indiceElegido = i;
                        }
                    }
                }
            }

            int solicitud = solicitudes[indiceElegido];
            int movimiento = Math.abs(actual - solicitud);
            resultado.recorrido.add(String.valueOf(solicitud));
            resultado.detalleMovimientos.add(actual + " -> " + solicitud + " = " + movimiento);
            resultado.movimientoTotal += movimiento;
            actual = solicitud;
            atendido[indiceElegido] = true;
            atendidas++;
        }

        resultado.calcularMetricas();
        return resultado;
    }

    public static ResultadoDisco ejecutarSCAN(
        int[] solicitudes,
        int cabezalInicial,
        int cilindroMinimo,
        int cilindroMaximo,
        String direccion
    ) {
        ResultadoDisco resultado = new ResultadoDisco("SCAN - Direccion " + direccion, cabezalInicial, solicitudes.length);
        int[] copia = Arrays.copyOf(solicitudes, solicitudes.length);
        Arrays.sort(copia);

        List<Integer> menores = new ArrayList<>();
        List<Integer> mayores = new ArrayList<>();

        for (int solicitud : copia) {
            if (solicitud < cabezalInicial) {
                menores.add(solicitud);
            } else {
                mayores.add(solicitud);
            }
        }

        int actual = cabezalInicial;

        if (direccion.equalsIgnoreCase("ASCENDENTE")) {
            for (int solicitud : mayores) {
                actual = moverCabezal(resultado, actual, solicitud);
            }

            if (actual != cilindroMaximo) {
                resultado.recorrido.add("MAX(" + cilindroMaximo + ")");
                resultado.detalleMovimientos.add(actual + " -> " + cilindroMaximo + " = " + Math.abs(actual - cilindroMaximo));
                resultado.movimientoTotal += Math.abs(actual - cilindroMaximo);
                actual = cilindroMaximo;
            }

            for (int i = menores.size() - 1; i >= 0; i--) {
                actual = moverCabezal(resultado, actual, menores.get(i));
            }
        } else {
            for (int i = menores.size() - 1; i >= 0; i--) {
                actual = moverCabezal(resultado, actual, menores.get(i));
            }

            if (actual != cilindroMinimo) {
                resultado.recorrido.add("MIN(" + cilindroMinimo + ")");
                resultado.detalleMovimientos.add(actual + " -> " + cilindroMinimo + " = " + Math.abs(actual - cilindroMinimo));
                resultado.movimientoTotal += Math.abs(actual - cilindroMinimo);
                actual = cilindroMinimo;
            }

            for (int solicitud : mayores) {
                actual = moverCabezal(resultado, actual, solicitud);
            }
        }

        resultado.calcularMetricas();
        return resultado;
    }

    private static int moverCabezal(ResultadoDisco resultado, int actual, int solicitud) {
        int movimiento = Math.abs(actual - solicitud);
        resultado.recorrido.add(String.valueOf(solicitud));
        resultado.detalleMovimientos.add(actual + " -> " + solicitud + " = " + movimiento);
        resultado.movimientoTotal += movimiento;
        return solicitud;
    }

    public static void imprimirEntrada(
        int[] solicitudes,
        int cabezalInicial,
        int cilindroMinimo,
        int cilindroMaximo,
        String direccion
    ) {
        System.out.println("DATOS DE ENTRADA - DISCO");
        System.out.println("Cantidad de solicitudes: " + solicitudes.length);
        System.out.println("Cabezal inicial: " + cabezalInicial);
        System.out.println("Rango del disco: " + cilindroMinimo + " - " + cilindroMaximo);
        System.out.println("Direccion inicial para SCAN: " + direccion);
        System.out.println("Solicitudes:");

        for (int i = 0; i < solicitudes.length; i++) {
            System.out.print(solicitudes[i] + " ");
            if ((i + 1) % 25 == 0) {
                System.out.println();
            }
        }

        System.out.println();
    }
}
