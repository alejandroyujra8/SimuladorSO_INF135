import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int opcion;

        do {
            mostrarMenu();
            opcion = leerOpcion(entrada);

            switch (opcion) {
                case 1:
                    ejecutarPruebaCPU();
                    break;
                case 2:
                    ejecutarCPUCon100Procesos();
                    break;
                case 3:
                    ejecutarPruebaMemoria();
                    break;
                case 4:
                    ejecutarMemoriaCon100Referencias();
                    break;
                case 5:
                    ejecutarPruebaDisco();
                    break;
                case 6:
                    ejecutarDiscoCon100Solicitudes();
                    break;
                case 7:
                    ejecutarPruebaArchivos();
                    break;
                case 8:
                    ejecutarArchivosCon100Operaciones();
                    break;
                case 9:
                    ejecutarSimulacionCompleta100();
                    break;
                case 10:
                    System.out.println("Finalizando simulador.");
                    break;
                default:
                    System.out.println("Opcion no valida.");
            }

        } while (opcion != 10);

        entrada.close();
    }

    public static void mostrarMenu() {
        System.out.println("\n=========================================");
        System.out.println(" SIMULADOR DE ALGORITMOS DE SISTEMAS OPERATIVOS");
        System.out.println(" INF-135 SISTEMAS OPERATIVOS");
        System.out.println("=========================================");
        System.out.println("1. Prueba CPU con datos pequenos");
        System.out.println("2. Prueba CPU con 100 procesos");
        System.out.println("3. Prueba memoria con datos pequenos");
        System.out.println("4. Prueba memoria con 100 referencias");
        System.out.println("5. Prueba disco con datos pequenos");
        System.out.println("6. Prueba disco con 100 solicitudes");
        System.out.println("7. Prueba archivos con datos pequenos");
        System.out.println("8. Prueba archivos con 100 operaciones");
        System.out.println("9. Simulacion completa con 100 elementos");
        System.out.println("10. Salir");
        System.out.print("Seleccione una opcion: ");
    }

    private static int leerOpcion(Scanner entrada) {
        if (entrada.hasNextInt()) {
            return entrada.nextInt();
        }
        entrada.next();
        return -1;
    }

    public static void ejecutarPruebaCPU() {
        List<Proceso> procesos = GeneradorDatos.procesosPruebaCPU();
        int quantum = 4;

        System.out.println("\n=========================================");
        System.out.println(" PRUEBA DE CPU CON DATOS PEQUENOS");
        System.out.println("=========================================");

        PlanificacionCPU.imprimirEntrada(procesos);

        PlanificacionCPU.ResultadoCPU fcfs = PlanificacionCPU.ejecutarFCFS(procesos);
        PlanificacionCPU.ResultadoCPU sjf = PlanificacionCPU.ejecutarSJF(procesos);
        PlanificacionCPU.ResultadoCPU rr = PlanificacionCPU.ejecutarRoundRobin(procesos, quantum);

        fcfs.imprimirResumen();
        sjf.imprimirResumen();
        rr.imprimirResumen();
    }

    public static void ejecutarCPUCon100Procesos() {
        List<Proceso> procesos = GeneradorDatos.generarProcesosCPU(100);
        int quantum = 4;

        System.out.println("\n=========================================");
        System.out.println(" PRUEBA DE CPU CON 100 PROCESOS");
        System.out.println("=========================================");

        PlanificacionCPU.imprimirEntrada(procesos);

        PlanificacionCPU.ResultadoCPU fcfs = PlanificacionCPU.ejecutarFCFS(procesos);
        PlanificacionCPU.ResultadoCPU sjf = PlanificacionCPU.ejecutarSJF(procesos);
        PlanificacionCPU.ResultadoCPU rr = PlanificacionCPU.ejecutarRoundRobin(procesos, quantum);

        fcfs.imprimirResumen();
        sjf.imprimirResumen();
        rr.imprimirResumen();

        System.out.println("\nRESUMEN GENERAL CPU");
        System.out.println("Cantidad de procesos simulados: " + procesos.size());
        System.out.printf("FCFS - Espera promedio: %.2f | Retorno promedio: %.2f\n", fcfs.promedioEspera, fcfs.promedioRetorno);
        System.out.printf("SJF  - Espera promedio: %.2f | Retorno promedio: %.2f\n", sjf.promedioEspera, sjf.promedioRetorno);
        System.out.printf("RR   - Espera promedio: %.2f | Retorno promedio: %.2f\n", rr.promedioEspera, rr.promedioRetorno);
    }

    public static void ejecutarPruebaMemoria() {
        int[] referencias = GeneradorDatos.referenciasPruebaMemoria();
        int marcos = 3;

        System.out.println("\n=========================================");
        System.out.println(" PRUEBA DE MEMORIA CON DATOS PEQUENOS");
        System.out.println("=========================================");

        ReemplazoPaginas.imprimirEntrada(referencias, marcos);

        ReemplazoPaginas.ResultadoMemoria fifo = ReemplazoPaginas.ejecutarFIFO(referencias, marcos);
        ReemplazoPaginas.ResultadoMemoria lru = ReemplazoPaginas.ejecutarLRU(referencias, marcos);
        ReemplazoPaginas.ResultadoMemoria optimo = ReemplazoPaginas.ejecutarOptimo(referencias, marcos);

        fifo.imprimirResumen(50);
        lru.imprimirResumen(50);
        optimo.imprimirResumen(50);
    }

    public static void ejecutarMemoriaCon100Referencias() {
        int[] referencias = GeneradorDatos.generarReferenciasPaginas(100);
        int marcos = 4;

        System.out.println("\n=========================================");
        System.out.println(" PRUEBA DE MEMORIA CON 100 REFERENCIAS");
        System.out.println("=========================================");

        ReemplazoPaginas.imprimirEntrada(referencias, marcos);

        ReemplazoPaginas.ResultadoMemoria fifo = ReemplazoPaginas.ejecutarFIFO(referencias, marcos);
        ReemplazoPaginas.ResultadoMemoria lru = ReemplazoPaginas.ejecutarLRU(referencias, marcos);
        ReemplazoPaginas.ResultadoMemoria optimo = ReemplazoPaginas.ejecutarOptimo(referencias, marcos);

        fifo.imprimirResumen(30);
        lru.imprimirResumen(30);
        optimo.imprimirResumen(30);

        System.out.println("\nRESUMEN GENERAL MEMORIA");
        System.out.println("Cantidad de referencias simuladas: " + referencias.length);
        System.out.println("Cantidad de marcos utilizados: " + marcos);
        System.out.printf("FIFO   - Fallos: %d | Aciertos: %d | Tasa fallos: %.2f%%\n", fifo.fallos, fifo.aciertos, fifo.tasaFallos * 100);
        System.out.printf("LRU    - Fallos: %d | Aciertos: %d | Tasa fallos: %.2f%%\n", lru.fallos, lru.aciertos, lru.tasaFallos * 100);
        System.out.printf("OPTIMO - Fallos: %d | Aciertos: %d | Tasa fallos: %.2f%%\n", optimo.fallos, optimo.aciertos, optimo.tasaFallos * 100);
    }

    public static void ejecutarPruebaDisco() {
        int[] solicitudes = GeneradorDatos.solicitudesPruebaDisco();
        int cabezalInicial = 50;
        int cilindroMinimo = 0;
        int cilindroMaximo = 199;
        String direccion = "ASCENDENTE";

        System.out.println("\n=========================================");
        System.out.println(" PRUEBA DE DISCO CON DATOS PEQUENOS");
        System.out.println("=========================================");

        PlanificacionDisco.imprimirEntrada(solicitudes, cabezalInicial, cilindroMinimo, cilindroMaximo, direccion);

        PlanificacionDisco.ResultadoDisco fcfs = PlanificacionDisco.ejecutarFCFS(solicitudes, cabezalInicial);
        PlanificacionDisco.ResultadoDisco sstf = PlanificacionDisco.ejecutarSSTF(solicitudes, cabezalInicial);
        PlanificacionDisco.ResultadoDisco scan = PlanificacionDisco.ejecutarSCAN(solicitudes, cabezalInicial, cilindroMinimo, cilindroMaximo, direccion);

        fcfs.imprimirResumen(50);
        sstf.imprimirResumen(50);
        scan.imprimirResumen(50);
    }

    public static void ejecutarDiscoCon100Solicitudes() {
        int[] solicitudes = GeneradorDatos.generarSolicitudesDisco(100);
        int cabezalInicial = 50;
        int cilindroMinimo = 0;
        int cilindroMaximo = 199;
        String direccion = "ASCENDENTE";

        System.out.println("\n=========================================");
        System.out.println(" PRUEBA DE DISCO CON 100 SOLICITUDES");
        System.out.println("=========================================");

        PlanificacionDisco.imprimirEntrada(solicitudes, cabezalInicial, cilindroMinimo, cilindroMaximo, direccion);

        PlanificacionDisco.ResultadoDisco fcfs = PlanificacionDisco.ejecutarFCFS(solicitudes, cabezalInicial);
        PlanificacionDisco.ResultadoDisco sstf = PlanificacionDisco.ejecutarSSTF(solicitudes, cabezalInicial);
        PlanificacionDisco.ResultadoDisco scan = PlanificacionDisco.ejecutarSCAN(solicitudes, cabezalInicial, cilindroMinimo, cilindroMaximo, direccion);

        fcfs.imprimirResumen(30);
        sstf.imprimirResumen(30);
        scan.imprimirResumen(30);

        System.out.println("\nRESUMEN GENERAL DISCO");
        System.out.println("Cantidad de solicitudes simuladas: " + solicitudes.length);
        System.out.println("Cabezal inicial: " + cabezalInicial);
        System.out.println("Rango del disco: " + cilindroMinimo + " - " + cilindroMaximo);
        System.out.printf("FCFS - Movimiento total: %d | Promedio: %.2f\n", fcfs.movimientoTotal, fcfs.promedioMovimiento);
        System.out.printf("SSTF - Movimiento total: %d | Promedio: %.2f\n", sstf.movimientoTotal, sstf.promedioMovimiento);
        System.out.printf("SCAN - Movimiento total: %d | Promedio: %.2f\n", scan.movimientoTotal, scan.promedioMovimiento);
    }

    public static void ejecutarPruebaArchivos() {
        List<SolicitudArchivo> solicitudes = GeneradorDatos.solicitudesPruebaArchivos();
        int bloquesTotales = 30;

        System.out.println("\n=========================================");
        System.out.println(" PRUEBA DE ARCHIVOS CON DATOS PEQUENOS");
        System.out.println("=========================================");

        AsignacionArchivos.imprimirEntrada(solicitudes, bloquesTotales);

        AsignacionArchivos.ResultadoArchivo contigua = AsignacionArchivos.ejecutarContigua(solicitudes, bloquesTotales);
        AsignacionArchivos.ResultadoArchivo enlazada = AsignacionArchivos.ejecutarEnlazada(solicitudes, bloquesTotales);
        AsignacionArchivos.ResultadoArchivo indexada = AsignacionArchivos.ejecutarIndexada(solicitudes, bloquesTotales);

        contigua.imprimirResumen(50);
        enlazada.imprimirResumen(50);
        indexada.imprimirResumen(50);
    }

    public static void ejecutarArchivosCon100Operaciones() {
        List<SolicitudArchivo> solicitudes = GeneradorDatos.generarSolicitudesArchivos(100);
        int bloquesTotales = 350;

        System.out.println("\n=========================================");
        System.out.println(" PRUEBA DE ARCHIVOS CON 100 OPERACIONES");
        System.out.println("=========================================");

        AsignacionArchivos.imprimirEntrada(solicitudes, bloquesTotales);

        AsignacionArchivos.ResultadoArchivo contigua = AsignacionArchivos.ejecutarContigua(solicitudes, bloquesTotales);
        AsignacionArchivos.ResultadoArchivo enlazada = AsignacionArchivos.ejecutarEnlazada(solicitudes, bloquesTotales);
        AsignacionArchivos.ResultadoArchivo indexada = AsignacionArchivos.ejecutarIndexada(solicitudes, bloquesTotales);

        contigua.imprimirResumen(30);
        enlazada.imprimirResumen(30);
        indexada.imprimirResumen(30);

        System.out.println("\nRESUMEN GENERAL ARCHIVOS");
        System.out.println("Cantidad de operaciones simuladas: " + solicitudes.size());
        System.out.println("Bloques totales del disco: " + bloquesTotales);
        System.out.printf("Contigua - Asignados: %d | Rechazados: %d | Usados: %d | Libres: %d\n",
            contigua.archivosAsignados, contigua.archivosRechazados, contigua.bloquesUsados, contigua.bloquesLibres);
        System.out.printf("Enlazada - Asignados: %d | Rechazados: %d | Usados: %d | Libres: %d\n",
            enlazada.archivosAsignados, enlazada.archivosRechazados, enlazada.bloquesUsados, enlazada.bloquesLibres);
        System.out.printf("Indexada - Asignados: %d | Rechazados: %d | Usados: %d | Libres: %d\n",
            indexada.archivosAsignados, indexada.archivosRechazados, indexada.bloquesUsados, indexada.bloquesLibres);
    }

    public static void ejecutarSimulacionCompleta100() {
        System.out.println("\n=========================================");
        System.out.println(" SIMULACION COMPLETA CON 100 ELEMENTOS");
        System.out.println("=========================================");

        ejecutarCPUCon100Procesos();
        ejecutarMemoriaCon100Referencias();
        ejecutarDiscoCon100Solicitudes();
        ejecutarArchivosCon100Operaciones();

        System.out.println("\nSIMULACION COMPLETA FINALIZADA");
        System.out.println("Se ejecutaron los modulos de CPU, memoria, disco y archivos con 100 elementos.");
    }
}
