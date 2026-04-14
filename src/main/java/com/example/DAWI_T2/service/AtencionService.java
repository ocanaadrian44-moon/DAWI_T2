package com.example.DAWI_T2.service;

import com.example.DAWI_T2.dto.AtencionDTO;

import java.time.LocalDate;
import java.util.List;

public interface AtencionService {
    List<AtencionDTO> listar();
    AtencionDTO crear(AtencionDTO dto);
    List<AtencionDTO> historial(String nombre, String apellido);
    List<AtencionDTO> rango(LocalDate inicio, LocalDate fin);
    AtencionDTO actualizar(Integer id, AtencionDTO dto);
    void eliminar(Integer id);
}