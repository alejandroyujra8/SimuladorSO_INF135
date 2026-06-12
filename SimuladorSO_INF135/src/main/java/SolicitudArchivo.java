public class SolicitudArchivo {
    private String nombre;
    private int tamanioBloques;

    public SolicitudArchivo(String nombre, int tamanioBloques) {
        this.nombre = nombre;
        this.tamanioBloques = tamanioBloques;
    }

    public String getNombre() {
        return nombre;
    }

    public int getTamanioBloques() {
        return tamanioBloques;
    }

    @Override
    public String toString() {
        return nombre + " | Bloques requeridos: " + tamanioBloques;
    }
}
