package com.example.certamen.service;

import java.awt.print.Pageable;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;

import com.example.certamen.dto.estudianteRequestDTO;
import com.example.certamen.dto.estudianteResponseDTO;



@Service
public interface estudianteService {



    estudianteResponseDTO crearEstudiante(estudianteRequestDTO requestDTO);
    Page<estudianteResponseDTO> listarEstudiantes(Pageable pageable);
    estudianteResponseDTO buscarId (Long id);
    void eliminarEstudiante(Long id);
    estudianteResponseDTO actualizarEstudiante (long id, estudianteRequestDTO requestDTO);
    estudianteResponseDTO buscarRutEstudiante (String rutEstudiante);
}
