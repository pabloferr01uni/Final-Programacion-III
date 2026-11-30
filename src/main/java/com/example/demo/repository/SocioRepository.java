package com.example.demo.repository;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.stereotype.Repository;

import com.example.demo.model.Socio;
import com.example.demo.model.SocioPremium;
import com.example.demo.model.SocioRegular;

@Repository 

public class SocioRepository {
    private final Map<Integer, Socio> socios= new HashMap<>();

    public SocioRepository(){
        guardar(new SocioRegular(1, "Ana Perez"));
        guardar (new SocioPremium(2, "Carlos Gomez"));
    }

    public void guardar(Socio socio){
        socios.put(socio.getId(),socio);
    }

    public Socio buscarPorId(int id){
        return  socios.get(id);

    }

    public Set<String> deDuplicarDnis(List<String> dnis){
        return  new HashSet<>(dnis);
    }


}
