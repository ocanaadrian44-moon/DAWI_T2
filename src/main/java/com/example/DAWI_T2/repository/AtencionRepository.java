package com.example.DAWI_T2.repository;

import com.example.DAWI_T2.entity.Atencion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface AtencionRepository extends JpaRepository<Atencion, Integer> {

    List<Atencion> findByNombrePacienteAndApellidoPacienteOrderByFechaAtencionDesc(
            String nombrePaciente, String apellidoPaciente
    );

    List<Atencion> findByFechaAtencionBetween(LocalDateTime inicio, LocalDateTime fin);
}