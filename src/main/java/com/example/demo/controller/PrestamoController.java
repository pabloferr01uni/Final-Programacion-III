package com.example.demo.controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.dto.MaterialResponseDTO;
import com.example.demo.service.PrestamoService;

@RestController
@RequestMapping("/api")
public class PrestamoController {

    private final PrestamoService prestamoService;

    public PrestamoController(PrestamoService prestamoService) {
        this.prestamoService = prestamoService;
    }

    @PostMapping("/prestamos/prestar")
    public ResponseEntity<MaterialResponseDTO> prestar(
            @RequestParam String codigoMaterial,
            @RequestParam int idSocio) {
        MaterialResponseDTO dto = prestamoService.prestarMaterial(codigoMaterial, idSocio);
        return ResponseEntity.ok(dto);
    }

    @PostMapping("/prestamos/devolver")
    public ResponseEntity<Double> devolver(
            @RequestParam String codigoMaterial,
            @RequestParam int idSocio,
            @RequestParam(defaultValue = "0") int diasRetraso) {
        double multa = prestamoService.devolverYCalcularMulta(codigoMaterial, idSocio, diasRetraso);
        return ResponseEntity.ok(multa);
    }

    @GetMapping("/materiales/disponibles")
    public ResponseEntity<List<MaterialResponseDTO>> disponibles() {
        return ResponseEntity.ok(prestamoService.listarMaterialesDisponibles());
    }

    @PostMapping("/socios/depurar-duplicados")
    public ResponseEntity<List<String>> depurarDuplicados(@RequestBody List<String> dnis) {
        return ResponseEntity.ok(prestamoService.depurarDnisDuplicados(dnis));
    }
}