# SimuladorSO_INF135

## Datos del proyecto

**Materia:** INF-135 Sistemas Operativos  
**Proyecto:** Simulador de Algoritmos de Sistemas Operativos  
**Estudiante:** Yujra Paye, Alejandro Andres  
**C.I.:** 14649722  
**R.U.:** 1856011  
**Docente:** Lic. Ruben Alcon Lopez  

## Descripcion

Este proyecto implementa un simulador de algoritmos de Sistemas Operativos desarrollado en Java por consola.  
El objetivo principal es mostrar el comportamiento de diferentes algoritmos mediante datos de entrada, proceso de simulacion y datos de salida.

El simulador trabaja con al menos 100 elementos por modulo, incluyendo procesos, referencias de paginas, solicitudes de disco y operaciones de archivos.

## Modulos implementados

### 1. Planificacion de CPU

Algoritmos implementados:

- FCFS
- SJF
- Round Robin

Datos procesados:

- 100 procesos
- Tiempo de llegada
- Tiempo de rafaga
- Quantum para Round Robin

Salidas principales:

- Orden de ejecucion
- Tiempo de finalizacion
- Tiempo de retorno
- Tiempo de espera
- Promedios de espera y retorno

### 2. Reemplazo de paginas en memoria

Algoritmos implementados:

- FIFO
- LRU
- Optimo

Datos procesados:

- 100 referencias de paginas
- Cantidad de marcos de memoria

Salidas principales:

- Fallos de pagina
- Aciertos
- Tasa de fallos
- Tasa de aciertos

### 3. Planificacion de disco

Algoritmos implementados:

- FCFS
- SSTF
- SCAN

Datos procesados:

- 100 solicitudes de disco
- Posicion inicial del cabezal
- Rango del disco
- Direccion inicial para SCAN

Salidas principales:

- Recorrido del cabezal
- Movimiento por paso
- Movimiento total
- Promedio de movimiento

### 4. Asignacion de archivos

Metodos implementados:

- Asignacion contigua
- Asignacion enlazada
- Asignacion indexada

Datos procesados:

- 100 operaciones de archivos
- Bloques requeridos por archivo
- Bloques disponibles del disco simulado

Salidas principales:

- Archivos asignados
- Archivos rechazados
- Bloques usados
- Bloques libres

## Estructura del proyecto

```text
SimuladorSO_INF135/
├── pom.xml
├── README.md
└── src/main/java/
    ├── Main.java
    ├── Proceso.java
    ├── SolicitudArchivo.java
    ├── GeneradorDatos.java
    ├── PlanificacionCPU.java
    ├── ReemplazoPaginas.java
    ├── PlanificacionDisco.java
    └── AsignacionArchivos.java
```

## Requisitos

- Java JDK 17 o superior
- NetBeans, Visual Studio Code o consola
- Maven instalado o integrado en el IDE

## Como ejecutar en NetBeans

1. Abrir NetBeans.
2. Seleccionar **File > Open Project**.
3. Elegir la carpeta del proyecto `SimuladorSO_INF135`.
4. Ejecutar la clase `Main.java`.
5. Seleccionar una opcion del menu principal.

## Como ejecutar desde consola

Entrar a la carpeta del proyecto:

```bash
cd SimuladorSO_INF135
```

Compilar:

```bash
javac src/main/java/*.java
```

Ejecutar:

```bash
java -cp src/main/java Main
```

## Menu principal

```text
1. Prueba CPU con datos pequenos
2. Prueba CPU con 100 procesos
3. Prueba memoria con datos pequenos
4. Prueba memoria con 100 referencias
5. Prueba disco con datos pequenos
6. Prueba disco con 100 solicitudes
7. Prueba archivos con datos pequenos
8. Prueba archivos con 100 operaciones
9. Simulacion completa con 100 elementos
10. Salir
```

## Validacion del simulador

El programa fue probado con datos pequenos para validar manualmente el funcionamiento de los algoritmos y tambien con 100 elementos por modulo para demostrar que el simulador cumple con el alcance del proyecto.

Las pruebas principales son:

- CPU con 100 procesos
- Memoria con 100 referencias
- Disco con 100 solicitudes
- Archivos con 100 operaciones
- Simulacion completa con 100 elementos

## Repositorio

Codigo fuente disponible en:

https://github.com/alejandroyujra8/SimuladorSO_INF135.git

## Observacion

El programa se enfoca en la simulacion de algoritmos de Sistemas Operativos mediante consola. No se utiliza interfaz grafica porque el objetivo del proyecto es mostrar datos de entrada, proceso aplicado y datos de salida.
