package com.biblioteca.mar.Controller;

import java.util.List;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.biblioteca.mar.Model.Producto;
import com.biblioteca.mar.Repository.ProductoRepository;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;




@RestController
@RequestMapping("/productos")

public class ProductoController {

    private ProductoRepository datos;

    public ProductoController(){
        datos = new ProductoRepository();
    }

    @GetMapping("/mostrar")
    public List<Producto> mostrarTodo(){
        return datos.mostrar();
    }
    
    @PostMapping("/agregar")
    public Producto obtenerProducto(@RequestBody Producto pdo){
        datos.guardar(pdo);
        return pdo;
    }
    
    @GetMapping("/buscar")
    public 
    

}
