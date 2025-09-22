package app;

import modelo.*;
import servicio.GestorArticulos;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        GestorArticulos gestor = new GestorArticulos();

        // Inicialización de datos - ejemplo
        inicializarDatos(gestor);

        boolean salir = false;
        while (!salir) {
            mostrarMenu();
            System.out.print("Elige una opción: ");
            String opcion = sc.nextLine();

            switch (opcion) {
                case "1":
                    gestor.listarCategorias();
                    break;
                case "2":
                    gestor.listarInsumos();
                    break;
                case "3":
                    gestor.listarManufacturados();
                    break;
                case "4":
                    System.out.print("Ingrese el ID del manufacturado que desea buscar: ");
                    int idBuscar = Integer.parseInt(sc.nextLine());
                    ArticuloManufacturado encontrado = gestor.buscarManufacturadoPorId(idBuscar);
                    if (encontrado != null) {
                        System.out.println("Manufacturado encontrado: " + encontrado);
                    } else {
                        System.out.println("No se encontró un manufacturado con ID " + idBuscar);
                    }
                    break;
                case "5":
                    System.out.print("Ingrese el ID del manufacturado que desea actualizar: ");
                    int idActualizar = Integer.parseInt(sc.nextLine());
                    System.out.print("Ingrese el nuevo nombre: ");
                    String nuevoNombre = sc.nextLine();
                    boolean actualizado = gestor.actualizarManufacturadoPorId(idActualizar, nuevoNombre);
                    if (actualizado) {
                        System.out.println("Manufacturado actualizado correctamente.");
                    } else {
                        System.out.println("No se encontró manufacturado con ID " + idActualizar);
                    }
                    break;
                case "6":
                    System.out.print("Ingrese el ID del manufacturado que desea eliminar: ");
                    int idEliminar = Integer.parseInt(sc.nextLine());
                    boolean eliminado = gestor.eliminarManufacturadoPorId(idEliminar);
                    if (eliminado) {
                        System.out.println("Manufacturado eliminado correctamente.");
                    } else {
                        System.out.println("No se encontró manufacturado con ID " + idEliminar);
                    }
                    break;
                case "7":
                    salir = true;
                    System.out.println("Saliendo del programa. ¡Hasta luego!");
                    break;
                default:
                    System.out.println("Opción inválida. Intente de nuevo.");
            }

            System.out.println(); // espacio entre operaciones
        }

        sc.close();
    }

    private static void mostrarMenu() {
        System.out.println("===== MENÚ =====");
        System.out.println("1 - Mostrar todas las categorías");
        System.out.println("2 - Mostrar todos los artículos que son insumos");
        System.out.println("3 - Mostrar todos los artículos manufacturados");
        System.out.println("4 - Buscar un artículo manufacturado por ID");
        System.out.println("5 - Actualizar un artículo manufacturado por ID");
        System.out.println("6 - Eliminar un artículo manufacturado por ID");
        System.out.println("7 - Salir");
    }

    private static void inicializarDatos(GestorArticulos gestor) {
        // Categorías
        Categoria catPizzas = new Categoria(1, "Pizzas");
        Categoria catLomos = new Categoria(2, "Lomos");
        Categoria catInsumos = new Categoria(3, "Insumos");
        gestor.addCategoria(catPizzas);
        gestor.addCategoria(catLomos);
        gestor.addCategoria(catInsumos);

        // Unidades de medida
        UnidadMedida kg = new UnidadMedida(1, "Kilogramos");
        UnidadMedida lt = new UnidadMedida(2, "Litros");
        UnidadMedida gr = new UnidadMedida(3, "Gramos");

        // Insumos
        ArticuloInsumo sal = new ArticuloInsumo(1, "Sal", catInsumos, gr, true);
        ArticuloInsumo aceite = new ArticuloInsumo(2, "Aceite", catInsumos, lt, true);
        ArticuloInsumo carne = new ArticuloInsumo(3, "Carne", catInsumos, kg, true);
        ArticuloInsumo harina = new ArticuloInsumo(4, "Harina", catInsumos, kg, true);
        gestor.addInsumo(sal);
        gestor.addInsumo(aceite);
        gestor.addInsumo(carne);
        gestor.addInsumo(harina);

        // Manufacturados
        ArticuloManufacturado pizza = new ArticuloManufacturado(10, "Pizza Hawaina", catPizzas, kg);
        pizza.addImagen(new Imagen("url1"));
        pizza.addImagen(new Imagen("url2"));
        pizza.addDetalle(new DetalleArticuloManufacturado(1, sal));
        pizza.addDetalle(new DetalleArticuloManufacturado(2, harina));

        ArticuloManufacturado lomo = new ArticuloManufacturado(20, "Lomo Completo", catLomos, kg);
        lomo.addImagen(new Imagen("url3"));
        lomo.addDetalle(new DetalleArticuloManufacturado(1, carne));

        gestor.addManufacturado(pizza);
        gestor.addManufacturado(lomo);
    }
}
