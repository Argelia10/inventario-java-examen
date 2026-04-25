package com.argelia.examen.servicio;

import com.argelia.examen.modelo.Producto;
import java.util.ArrayList;
import java.util.List;

public class Inventario {

    private List<Producto> productos;

    public Inventario() {
        productos = new ArrayList<>();
    }

    public void agregarProducto(Producto producto) {

        if (producto == null) {
            throw new IllegalArgumentException("El producto no puede ser null");
        }

        productos.add(producto);
    }

    public List<Producto> obtenerProductos() {
        return new ArrayList<>(productos);
    }

    public Producto buscarPorNombre(String nombre) {

        for (Producto p : productos) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                return p;
            }
        }

        return null;
    }
}