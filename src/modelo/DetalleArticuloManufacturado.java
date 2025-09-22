package modelo;

public class DetalleArticuloManufacturado {
    private int cantidad;
    private ArticuloInsumo insumo;

    public DetalleArticuloManufacturado(int cantidad, ArticuloInsumo insumo) {
        this.cantidad = cantidad;
        this.insumo = insumo;
    }

    public int getCantidad() { return cantidad; }
    public ArticuloInsumo getInsumo() { return insumo; }

    @Override
    public String toString() {
        return "Detalle{cantidad=" + cantidad + ", insumo='" + insumo.getNombre() + "'}";
    }
}
