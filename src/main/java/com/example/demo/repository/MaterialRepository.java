package com.example.demo.repository;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.example.demo.model.Libro;
import com.example.demo.model.Material;
import com.example.demo.model.Revista;

@Repository 

public class MaterialRepository {
    
    private final Map<String, Material> materiales = new HashMap<>();

    public MaterialRepository(){
    guardar(new Libro("LIB-01", "Libro Matematica", true, "Autor 1"));
        guardar(new Libro("LIB-02", "Libro Programacion ", true, "Autor 2"));
        guardar(new Revista("REV-01", "Libro Ingles", true, 245));
        guardar(new Revista("REV-02", "Libro Redes", false, 512));
}

public void guardar(Material material){
    materiales.put(material.getCodigo(),material);
}

public Material buscarPorCodigo (String codigo) { 
    return materiales.get(codigo);
}

public List<Material> buscarTodos(){
    return  new ArrayList<>(materiales.values());
}


}
