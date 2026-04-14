package com.example.DAWI_T2.controller;

import com.example.DAWI_T2.dto.AtencionDTO;
import com.example.DAWI_T2.service.AtencionService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/atenciones")
public class AtencionController {
    private final AtencionService service;
    public AtencionController(AtencionService service) {
        this.service = service;
    }
    // GET /atenciones
    @GetMapping
    public ResponseEntity<List<AtencionDTO>> listar(){
        return ResponseEntity.ok(service.listar());
    }
    // POST /atenciones
    @PostMapping
    public ResponseEntity<AtencionDTO> crear(@RequestBody AtencionDTO dto){
        return ResponseEntity.status(201).body(service.crear(dto));
    }
    // GET /atenciones/historial
    @GetMapping("/historial")
    public ResponseEntity<List<AtencionDTO>> historial(
            @RequestParam String nombrePaciente,
            @RequestParam String apellidoPaciente){
        return ResponseEntity.ok(service.historial(nombrePaciente, apellidoPaciente));
    }
    // GET /atenciones/rango
    @GetMapping("/rango")
    public ResponseEntity<List<AtencionDTO>> rango(
            @RequestParam LocalDate fechaInicio,
            @RequestParam LocalDate fechaFin){
        return ResponseEntity.ok(service.rango(fechaInicio, fechaFin));
    }
    // PUT /atenciones/{id}
    @PutMapping("/{id}")
    public ResponseEntity<AtencionDTO> actualizar(
            @PathVariable Integer id,
            @RequestBody AtencionDTO dto){
        return ResponseEntity.status(201).body(service.actualizar(id, dto));
    }
    // DELETE /atenciones/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Integer id){
        service.eliminar(id);
        return ResponseEntity.noContent().build(); // 204
    }
}