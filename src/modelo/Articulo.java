package modelo;

public abstract class Articulo {
    protected int id;
    protected String nombre;
    protected Categoria categoria;
    protected UnidadMedida unidad;

    public Articulo(int id, String nombre, Categoria categoria, UnidadMedida unidad) {
        this.id = id;
        this.nombre = nombre;
        this.categoria = categoria;
        this.unidad = unidad;
    }

    public int getId() { return id; }
    public String getNombre() { return nombre; }
    public Categoria getCategoria() { return categoria; }
    public UnidadMedida getUnidad() { return unidad; }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        // podés personalizar más si querés
        return "Articulo{id=" + id + ", nombre='" + nombre + "', categoría='" + categoria.getNombre() + "', unidad='" + unidad.getNombre() + "'}";
    }
}
