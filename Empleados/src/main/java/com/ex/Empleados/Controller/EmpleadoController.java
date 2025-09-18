package com.ex.Empleados.Controller;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ex.Empleados.Dao.EmpleadoDetalleDao;
import com.ex.Empleados.Dominio.Empleado;
import com.ex.Empleados.Service.EmpleadoService;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/empleados")
@RequiredArgsConstructor
public class EmpleadoController {

  private final EmpleadoService service;

  @PostMapping
  public ResponseEntity<Empleado> crear(@Valid @RequestBody Empleado empleado) {
    return ResponseEntity.ok(service.crearEmpleado(empleado));
  }

  @GetMapping("/{id}")
  public ResponseEntity<Empleado> obtener(@PathVariable Long id) {
    Empleado emp = service.obtenerPorId(id);
    return emp != null ? ResponseEntity.ok(emp) : ResponseEntity.notFound().build();
  }

  @GetMapping
  public ResponseEntity<List<Empleado>> listar() {
    return ResponseEntity.ok(service.listar());
  }

  @GetMapping("/detalle/{idEmpleado}")
  public ResponseEntity<EmpleadoDetalleDao> detalle(@PathVariable Integer idEmpleado) {
    return ResponseEntity.ok(service.obtenerDetalle(idEmpleado));
  }
}
