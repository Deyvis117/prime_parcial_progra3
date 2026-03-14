package com.taskflow.taskflow.repository;

import com.taskflow.taskflow.model.Nodo;
import com.taskflow.taskflow.model.Producto;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class PilaRepository {

    private Nodo cima;

    public PilaRepository() {
        this.cima = null;
    }

    public void push(Producto producto) {
        Nodo nuevo = new Nodo(producto);
        nuevo.setSiguiente(cima);
        cima = nuevo;
    }

    public Producto peek() {
        if (cima == null) {
            return null;
        }
        return cima.getProducto();
    }

    public Producto pop() {
        if (cima == null) {
            return null;
        }

        Producto productoEliminado = cima.getProducto();
        cima = cima.getSiguiente();
        return productoEliminado;
    }

    public List<Producto> listar() {
        List<Producto> productos = new ArrayList<>();
        Nodo actual = cima;

        while (actual != null) {
            productos.add(actual.getProducto());
            actual = actual.getSiguiente();
        }

        return productos;
    }
}