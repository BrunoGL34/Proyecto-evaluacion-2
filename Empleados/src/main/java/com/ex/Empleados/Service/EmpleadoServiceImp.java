package com.ex.Empleados.Service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.ex.Empleados.Dao.AreaDao;
import com.ex.Empleados.Dao.EmpleadoDetalleDao;
import com.ex.Empleados.Dominio.Empleado;
import com.ex.Empleados.Repository.EmpleadoRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor

public class EmpleadoServiceImp implements EmpleadoService {

	  private final EmpleadoRepository repo;
	  private final RestTemplate restTemplate;

	  @Override
	  public Empleado crearEmpleado(Empleado empleado) {
	    return repo.save(empleado);
	  }

	  @Override
	  public Empleado obtenerPorId(Long id) {
	    return repo.findById(id).orElse(null);
	  }

	  @Override
	  public List<Empleado> listar() {
	    return repo.findAll();
	  }

	  @Override
	  public EmpleadoDetalleDao obtenerDetalle(Integer idEmpleado) {
	    Empleado emp = repo.findByIdEmpleado(idEmpleado);
	    AreaDao area = restTemplate.getForObject("http://areas-service/areas/" + emp.getAreaId(), AreaDao.class);
	    return new EmpleadoDetalleDao(emp.getNombreCompleto(), emp.getIdEmpleado(), area.getNombre());
	  }
	}

