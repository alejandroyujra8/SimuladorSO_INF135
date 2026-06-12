public class Proceso {
    private String id;
    private int llegada;
    private int rafaga;

    public Proceso(String id, int llegada, int rafaga) {
        this.id = id;
        this.llegada = llegada;
        this.rafaga = rafaga;
    }

    public String getId() {
        return id;
    }

    public int getLlegada() {
        return llegada;
    }

    public int getRafaga() {
        return rafaga;
    }

    public Proceso copiar() {
        return new Proceso(id, llegada, rafaga);
    }

    @Override
    public String toString() {
        return id + " | Llegada: " + llegada + " | Rafaga: " + rafaga;
    }
}
