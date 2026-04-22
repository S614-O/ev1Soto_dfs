package com.example.certamen.controller;

import java.awt.print.Pageable;

import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.certamen.dto.estudianteRequestDTO;
import com.example.certamen.dto.estudianteResponseDTO;
import com.example.certamen.service.estudianteService;

import lombok.RequiredArgsConstructor;



@RestController
@RequestMapping("/api/estudiantes")
@RequiredArgsConstructor

public class estudianteController {
    private final estudianteService estudianteService;

    @PostMapping("/crear")
    public ResponseEntity<estudianteResponseDTO> crear (@RequestBody estudianteRequestDTO requestDTO){
        estudianteResponseDTO eCreando = estudianteService.crearEstudiante(requestDTO);
        return new ResponseEntity<>(eCreando,HttpStatus.CREATED);
    }

    @GetMapping("/listar")
    public ResponseEntity<Page<estudianteResponseDTO>> listarEst (Pageable pageable){
        return ResponseEntity.ok(estudianteService.listarEstudiantes(pageable));
    }

    @GetMapping("/rut/{rutCliente}")
    public ResponseEntity<estudianteResponseDTO> buscarRut(@PathVariable String rutAlumno){
        //return ResponseEntity.ok(estudianteService.buscarId(Id));
        return null;
    }

    @PutMapping("/{id}")
    public ResponseEntity<estudianteResponseDTO> actualizar(@PathVariable Long id, @RequestBody estudianteRequestDTO requestDTO){

    
    }

    
    

}
