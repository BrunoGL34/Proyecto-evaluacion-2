package com.ex.Empleados.Service;

import java.util.List;

import com.ex.Empleados.Dao.EmpleadoDetalleDao;
import com.ex.Empleados.Dominio.Empleado;

public interface EmpleadoService {
	  Empleado crearEmpleado(Empleado empleado);
	  Empleado obtenerPorId(Long id);
	  List<Empleado> listar();
	  EmpleadoDetalleDao obtenerDetalle(Integer idEmpleado);
	}

