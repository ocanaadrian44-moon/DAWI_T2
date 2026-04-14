package com.example.DAWI_T1.repository;

import com.example.DAWI_T1.entity.Atencion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public interface AtencionRepository extends JpaRepository<Atencion, Integer> {

    List<Atencion> findByNombrePacienteAndApellidoPacienteOrderByFechaAtencionDesc(
            String nombrePaciente, String apellidoPaciente
    );

    List<Atencion> findByFechaAtencionBetween(LocalDateTime inicio, LocalDateTime fin);
}