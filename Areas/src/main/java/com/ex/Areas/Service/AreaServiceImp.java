package com.ex.Areas.Service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ex.Areas.Dominio.Area;
import com.ex.Areas.Repository.AreaRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class AreaServiceImp implements AreaService {

  private final AreaRepository repo;

  @Override
  public Area crearArea(Area area) {
    return repo.save(area);
  }

  @Override
  public Area obtenerPorId(Integer id) {
    return repo.findById(id).orElse(null);
  }

  @Override
  public List<Area> listar() {
    return repo.findAll();
  }

  @Override
  public Area actualizarArea(Integer id, Area area) {
    if (!repo.existsById(id)) return null;
    area.setId(id);
    return repo.save(area);
  }

  @Override
  public void eliminar(Integer id) {
    repo.deleteById(id);
  }
}
