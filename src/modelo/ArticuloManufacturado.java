package modelo;

import java.util.HashSet;
import java.util.Set;

public class ArticuloManufacturado extends Articulo {
    private Set<Imagen> imagenes = new HashSet<>();
    private Set<DetalleArticuloManufacturado> detalles = new HashSet<>();

    public ArticuloManufacturado(int id, String nombre, Categoria categoria, UnidadMedida unidad) {
        super(id, nombre, categoria, unidad);
    }

    public void addImagen(Imagen img) { imagenes.add(img); }
    public void addDetalle(DetalleArticuloManufacturado det) { detalles.add(det); }

    public Set<Imagen> getImagenes() { return imagenes; }
    public Set<DetalleArticuloManufacturado> getDetalles() { return detalles; }

    @Override
    public String toString() {
        return "ArticuloManufacturado{id=" + id + ", nombre='" + nombre + "', categoría='" + categoria.getNombre() + "', unidad='" + unidad.getNombre() +
                "', imagenes=" + imagenes + ", detalles=" + detalles + "}";
    }
}
