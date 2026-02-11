package com.alura.forohub.controller;

import com.alura.forohub.domain.topico.*;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.awt.print.Pageable;
import java.util.List;

@RestController
@RequestMapping("/topicos")
public class TopicoController {

    private final TopicoService service;
    @Autowired
    private TopicoRepository repository;

    public TopicoController(TopicoService service){
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<DatosDetalleTopico> crear(
            @RequestBody @Valid DatosRegistroTopico datos){

        DatosDetalleTopico respuesta = service.crearTopico(datos);

        return ResponseEntity.status(HttpStatus.CREATED).body(respuesta);

    }

    @GetMapping
    public ResponseEntity<List<DatosListadoTopico>> listar() {
        return ResponseEntity.ok(service.listar());
    }

    @GetMapping("/{id}")
    public ResponseEntity<DatosDetalleTopico> detallar(@PathVariable Long id){
        return ResponseEntity.ok(service.detallar(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<DatosDetalleTopico> actualizar(
            @PathVariable Long id,
            @RequestBody @Valid DatosActualizacionTopico datos) {

        return ResponseEntity.ok(service.actualizar(id, datos));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id){
        service.eliminar(id);

        return ResponseEntity.noContent().build();
    }


}
