package com.biblioteca.mar.Repository;

import java.util.ArrayList;
import java.util.List;

import com.biblioteca.mar.Model.Producto;


public class ProductoRepository {
    
    private ArrayList<Producto> prod;
    private int proxId;

    public ProductoRepository(){
        this.prod = new ArrayList<>();
        this.proxId = 1;
    }

    public void guardar(String nombre, String descripcion, int precio, int stock, String categoria){
        Producto nuevoProducto = new Producto(proxId, nombre, descripcion, precio, stock, categoria);
        prod.add(nuevoProducto);
        proxId++;
    }

    public List<Producto> mostrar(){
        return prod;
    }
    
    public Producto buscarProducto(int id){
        for(Producto pdo: prod){
            if(pdo.getId() == id){
                return pdo;
            }
        }
        return null;
    }

    public void borrarProducto(Producto p){
        prod.remove(p);
    }

}
