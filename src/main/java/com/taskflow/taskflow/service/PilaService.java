package com.taskflow.taskflow.service;

import com.taskflow.taskflow.model.Producto;
import com.taskflow.taskflow.repository.PilaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PilaService {

    private final PilaRepository pilaRepository;

    public PilaService(PilaRepository pilaRepository) {
        this.pilaRepository = pilaRepository;
    }

    public String push(Producto producto) {
        pilaRepository.push(producto);
        return "Producto agregado a la pila correctamente";
    }

    public Producto peek() {
        return pilaRepository.peek();
    }

    public Producto pop() {
        return pilaRepository.pop();
    }

    public List<Producto> listar() {
        return pilaRepository.listar();
    }
}