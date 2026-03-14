package com.taskflow.taskflow.controller;

import com.taskflow.taskflow.model.Producto;
import com.taskflow.taskflow.service.PilaService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/pila")
public class PilaController {

    private final PilaService pilaService;

    public PilaController(PilaService pilaService) {
        this.pilaService = pilaService;
    }

    @PostMapping("/push")
    public String push(@RequestBody Producto producto) {
        return pilaService.push(producto);
    }

    @GetMapping("/peek")
    public Producto peek() {
        return pilaService.peek();
    }

    @DeleteMapping("/pop")
    public Producto pop() {
        return pilaService.pop();
    }

    @GetMapping("/listar")
    public List<Producto> listar() {
        return pilaService.listar();
    }
}