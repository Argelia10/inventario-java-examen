package com.argelia.examen.app;

import com.argelia.examen.modelo.Producto;
import com.argelia.examen.servicio.Inventario;

public class Main {

    public static void main(String[] args) {

        Inventario inventario = new Inventario();

        try {
            inventario.agregarProducto(new Producto("Laptop", 1200.0, 5));
            inventario.agregarProducto(new Producto("Mouse", 20.0, 0));
            inventario.agregarProducto(new Producto("Teclado", 45.0, 10));

            // Producto inválido
            inventario.agregarProducto(new Producto("", -10, -1));

        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        }

        // Imprimir productos
        for (Producto p : inventario.obtenerProductos()) {
            System.out.println("Producto: " + p.getNombre() +
                    " - Precio: " + p.getPrecio() +
                    " - Stock: " + p.getStock());
        }

        // Buscar producto
        Producto encontrado = inventario.buscarPorNombre("Laptop");

        if (encontrado != null) {
            System.out.println("Producto encontrado: " + encontrado.getNombre());
        } else {
            System.out.println("Producto no encontrado");
        }
    }
}