package com.example.demo.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.stereotype.Service;

import com.example.demo.dto.MaterialResponseDTO;
import com.example.demo.model.Libro;
import com.example.demo.model.Material;
import com.example.demo.model.Revista;
import com.example.demo.model.Socio;
import com.example.demo.repository.MaterialRepository;
import com.example.demo.repository.SocioRepository;
import com.example.demo.strategy.MultaNormal;
import com.example.demo.strategy.MultaStrategy;

@Service
public class PrestamoService {

    private final MaterialRepository materialRepository;
    private final SocioRepository socioRepository;
    private MultaStrategy multaStrategy = new MultaNormal();

    public PrestamoService(MaterialRepository materialRepository, SocioRepository socioRepository) {
        this.materialRepository = materialRepository;
        this.socioRepository = socioRepository;
    }

    public void setMultaStrategy(MultaStrategy multaStrategy) {
        this.multaStrategy = multaStrategy;
    }

    public List<MaterialResponseDTO> listaMateriales() {
        List<MaterialResponseDTO> respuesta = new ArrayList<>();
        for (Material material : materialRepository.buscarTodos()) {
            respuesta.add(toResponseDTO(material));
        }
        return respuesta;
    }

    public MaterialResponseDTO buscarMaterial(String codigo) {
        Material material = materialRepository.buscarPorCodigo(codigo);
        if (material == null) {
            return null;
        }
        return toResponseDTO(material);
    }

    private MaterialResponseDTO toResponseDTO(Material material) {
        MaterialResponseDTO dto = new MaterialResponseDTO();
        dto.setCodigo(material.getCodigo());
        dto.setTitulo(material.getTitulo());
        dto.setDisponible(material.isDisponible());

        if (material instanceof Libro libro) {
            dto.setTipo("LIBRO");
            dto.setDetalleExtra(libro.getAutor());
        } else if (material instanceof Revista revista) {
            dto.setTipo("REVISTA");
            dto.setDetalleExtra("Edicion #" + revista.getNumeroEdicion());
        }

        return dto;
    }

    public MaterialResponseDTO prestarMaterial(String codigoMaterial, int idSocio) {
        Material material = materialRepository.buscarPorCodigo(codigoMaterial);
        if (material == null) {
            throw new RuntimeException("No existe un material con el código: " + codigoMaterial);
        }

        Socio socio = socioRepository.buscarPorId(idSocio);
        if (socio == null) {
            throw new RuntimeException("No existe un socio con el ID: " + idSocio);
        }

        if (!material.isDisponible()) {
            throw new RuntimeException("El material no está disponible para préstamo.");
        }

        material.setDisponible(false);
        return toResponseDTO(material);
    }

    public double devolverYCalcularMulta(String codigoMaterial, int idSocio, int diasRetraso) {
        Material material = materialRepository.buscarPorCodigo(codigoMaterial);
        if (material == null) {
            throw new RuntimeException("No existe un material con el código: " + codigoMaterial);
        }

        Socio socio = socioRepository.buscarPorId(idSocio);
        if (socio == null) {
            throw new RuntimeException("No existe un socio con el ID: " + idSocio);
        }

        if (material.isDisponible()) {
            throw new RuntimeException("El material ya está disponible; no figura como prestado.");
        }

        double multa = 0.0;
        if (diasRetraso > 0) {
            double montoBase = multaStrategy.calcular(diasRetraso);
            multa = socio.aplicarBeneficio(montoBase);
        }

        material.setDisponible(true);
        return multa;
    }



    public List<MaterialResponseDTO> listarMaterialesDisponibles() {
    List<MaterialResponseDTO> disponibles = new ArrayList<>();
    for (Material material : materialRepository.buscarTodos()) {
        if (material.isDisponible()) {
            disponibles.add(toResponseDTO(material));
        }
    }
    return disponibles;
}

public List<String> depurarDnisDuplicados(List<String> dnis) {
    Set<String> vistos = new HashSet<>();
    List<String> unicos = new ArrayList<>();
    if (dnis == null) {
        return unicos;
    }
    for (String dni : dnis) {
        if (dni != null && vistos.add(dni)) {
            unicos.add(dni);
        }
    }
    return unicos;
}
}