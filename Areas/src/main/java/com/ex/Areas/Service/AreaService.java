package com.ex.Areas.Service;

import java.util.List;

import com.ex.Areas.Dominio.Area;

public interface AreaService {
	  Area crearArea(Area area);
	  Area obtenerPorId(Integer id);
	  List<Area> listar();
	  Area actualizarArea(Integer id, Area area);
	  void eliminar(Integer id);
	}
