package com.example.DAWI_T1.service.impl;

import com.example.DAWI_T1.dto.AtencionCreateDTO;
import com.example.DAWI_T1.dto.AtencionDTO;
import com.example.DAWI_T1.entity.Atencion;
import com.example.DAWI_T1.repository.AtencionRepository;
import com.example.DAWI_T1.service.AtencionService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AtencionServiceImpl implements AtencionService {
    private final AtencionRepository repository;
    public AtencionServiceImpl(AtencionRepository repository) {
        this.repository = repository;
    }
    @Override
    public AtencionDTO crear(AtencionDTO dto) {
        Atencion atencion = new Atencion();
        // Mapeo directo sin conversiones raras
        atencion.setNombrePaciente(dto.getNombrePaciente());
        atencion.setApellidoPaciente(dto.getApellidoPaciente());
        atencion.setNombreMedico(dto.getNombreMedico());
        atencion.setApellidoMedico(dto.getApellidoMedico());
        atencion.setFechaAtencion(dto.getFechaAtencion()); // Directo LocalDate
        atencion.setReferencia(dto.getReferencia());
        Atencion guardado = repository.save(atencion);
        return mapToDTO(guardado);
    }
    @Override
    public AtencionDTO actualizar(Integer id, AtencionDTO dto) {
        Atencion atencion = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("ID no existe"));
        atencion.setNombrePaciente(dto.getNombrePaciente());
        atencion.setApellidoPaciente(dto.getApellidoPaciente());
        atencion.setNombreMedico(dto.getNombreMedico());
        atencion.setApellidoMedico(dto.getApellidoMedico());
        atencion.setFechaAtencion(dto.getFechaAtencion()); // Directo LocalDate
        atencion.setReferencia(dto.getReferencia());
        Atencion actualizado = repository.save(atencion);
        return mapToDTO(actualizado);
    }
    // El Mapper también debe ser directo
    private AtencionDTO mapToDTO(Atencion a) {
        AtencionDTO dto = new AtencionDTO();
        dto.setId(a.getId());
        dto.setNombrePaciente(a.getNombrePaciente());
        dto.setApellidoPaciente(a.getApellidoPaciente());
        dto.setNombreMedico(a.getNombreMedico());
        dto.setApellidoMedico(a.getApellidoMedico());
        dto.setFechaAtencion(a.getFechaAtencion()); // Sin .toLocalDate() si la entidad ya es LocalDate
        dto.setReferencia(a.getReferencia());
        return dto;
    }
    @Override
    public void eliminar(Integer id) {
        // 1. Verificamos si existe antes de intentar borrar
        if (!repository.existsById(id)) {
            throw new RuntimeException("No se encontró la atención con el ID: " + id);
        }

        // 2. Ejecutamos la eliminación
        repository.deleteById(id);
    }
    // ✅ FALTABA: Listar todas las atenciones
    @Override
    public List<AtencionDTO> listar() {
        return repository.findAll()
                .stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // ✅ FALTABA: Historial del paciente
    @Override
    public List<AtencionDTO> historial(String nombre, String apellido) {
        List<Atencion> lista = repository
                .findByNombrePacienteAndApellidoPacienteOrderByFechaAtencionDesc(nombre, apellido);

        return lista.stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }

    // ✅ FALTABA: Rango de fechas
    @Override
    public List<AtencionDTO> rango(LocalDate inicio, LocalDate fin) {
        // Convertimos los LocalDate del parámetro a LocalDateTime que requiere la Entity
        LocalDateTime fechaInicio = inicio.atStartOfDay();
        LocalDateTime fechaFin = fin.atTime(23, 59, 59);

        // Ahora el repository recibirá los tipos correctos (LocalDateTime)
        List<Atencion> lista = repository.findByFechaAtencionBetween(fechaInicio, fechaFin);

        return lista.stream()
                .map(this::mapToDTO)
                .collect(Collectors.toList());
    }
}