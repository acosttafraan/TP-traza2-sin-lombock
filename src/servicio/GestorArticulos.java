package servicio;

import modelo.*;
import java.util.*;

public class GestorArticulos {
    private Set<Categoria> categorias = new HashSet<>();
    private Set<ArticuloInsumo> insumos = new HashSet<>();
    private Set<ArticuloManufacturado> manufacturados = new HashSet<>();

    // Métodos de inicialización
    public void addCategoria(Categoria c) { categorias.add(c); }
    public void addInsumo(ArticuloInsumo i) { insumos.add(i); }
    public void addManufacturado(ArticuloManufacturado m) { manufacturados.add(m); }

    // Listados
    public void listarCategorias() {
        System.out.println("--- Categorías ---");
        if (categorias.isEmpty()) {
            System.out.println("No hay categorías cargadas.");
        } else {
            categorias.forEach(System.out::println);
        }
    }

    public void listarInsumos() {
        System.out.println("--- Artículos Insumo ---");
        if (insumos.isEmpty()) {
            System.out.println("No hay insumos cargados.");
        } else {
            insumos.forEach(System.out::println);
        }
    }

    public void listarManufacturados() {
        System.out.println("--- Artículos Manufacturados ---");
        if (manufacturados.isEmpty()) {
            System.out.println("No hay artículos manufacturados cargados.");
        } else {
            manufacturados.forEach(System.out::println);
        }
    }

    // Operaciones individuales
    public ArticuloManufacturado buscarManufacturadoPorId(int id) {
        for (ArticuloManufacturado m : manufacturados) {
            if (m.getId() == id) {
                return m;
            }
        }
        return null;
    }

    public boolean actualizarManufacturadoPorId(int id, String nuevoNombre) {
        ArticuloManufacturado m = buscarManufacturadoPorId(id);
        if (m != null) {
            m.setNombre(nuevoNombre);
            return true;
        }
        return false;
    }

    public boolean eliminarManufacturadoPorId(int id) {
        Iterator<ArticuloManufacturado> it = manufacturados.iterator();
        while (it.hasNext()) {
            ArticuloManufacturado m = it.next();
            if (m.getId() == id) {
                it.remove();
                return true;
            }
        }
        return false;
    }
}
