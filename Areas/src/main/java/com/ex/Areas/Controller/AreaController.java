package com.ex.Areas.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ex.Areas.Dominio.Area;
import com.ex.Areas.Service.AreaService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/areas")
@RequiredArgsConstructor
public class AreaController {

  private final AreaService service;

  @PostMapping
  public ResponseEntity<Area> crear(@Valid @RequestBody Area area) {
    return ResponseEntity.ok(service.crearArea(area));
  }

  @GetMapping("/{id}")
  public ResponseEntity<Area> obtener(@PathVariable Integer id) {
    Area area = service.obtenerPorId(id);
    return area != null ? ResponseEntity.ok(area) : ResponseEntity.notFound().build();
  }

  @GetMapping
  public ResponseEntity<List<Area>> listar() {
    return ResponseEntity.ok(service.listar());
  }

  @PutMapping("/{id}")
  public ResponseEntity<Area> actualizar(@PathVariable Integer id, @Valid @RequestBody Area area) {
    Area actualizada = service.actualizarArea(id, area);
    return actualizada != null ? ResponseEntity.ok(actualizada) : ResponseEntity.notFound().build();
  }

  @DeleteMapping("/{id}")
  public ResponseEntity<Void> eliminar(@PathVariable Integer id) {
    service.eliminar(id);
    return ResponseEntity.noContent().build();
  }
}

