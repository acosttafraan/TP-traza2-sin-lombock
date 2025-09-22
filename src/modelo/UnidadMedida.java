package modelo;

public class UnidadMedida {
    private int id;
    private String nombre;

    public UnidadMedida(int id, String nombre) {
        this.id = id;
        this.nombre = nombre;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }

    @Override
    public String toString() {
        return "UnidadMedida{id=" + id + ", nombre='" + nombre + "'}";
    }
}
