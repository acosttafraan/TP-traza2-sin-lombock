package modelo;

public class ArticuloInsumo extends Articulo {
    private boolean esParaElaborar;

    public ArticuloInsumo(int id, String nombre, Categoria categoria, UnidadMedida unidad, boolean esParaElaborar) {
        super(id, nombre, categoria, unidad);
        this.esParaElaborar = esParaElaborar;
    }

    public boolean isEsParaElaborar() { return esParaElaborar; }

    @Override
    public String toString() {
        return "ArticuloInsumo{id=" + id + ", nombre='" + nombre + "', categoría='" + categoria.getNombre() +
                "', unidad='" + unidad.getNombre() + "', esParaElaborar=" + esParaElaborar + "}";
    }
}
