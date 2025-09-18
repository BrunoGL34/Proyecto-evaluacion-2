package com.ex.Empleados.Dominio;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;


@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Empleado {

	  @Id
	  @GeneratedValue(strategy = GenerationType.IDENTITY)
	  private Long id;

	  @NotBlank(message = "El nombre completo es obligatorio")
	  @Size(min = 3, max = 100, message = "El nombre debe tener entre 3 y 100 caracteres")
	  private String nombreCompleto;

	  @NotNull(message = "El ID del empleado es obligatorio")
	  @Min(value = 1, message = "El ID del empleado debe ser mayor que 0")
	  private Integer idEmpleado;

	  @NotNull(message = "El área es obligatoria")
	  private Integer areaId;
	}

