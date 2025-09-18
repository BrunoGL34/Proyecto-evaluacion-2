package com.ex.Empleados.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ex.Empleados.Dominio.Empleado;

public interface EmpleadoRepository extends JpaRepository<Empleado, Long> {
	  Empleado findByIdEmpleado(Integer idEmpleado);
	}

