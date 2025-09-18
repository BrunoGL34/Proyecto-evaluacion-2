package com.ex.Areas.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ex.Areas.Dominio.Area;

public interface AreaRepository extends JpaRepository<Area, Integer> {
}

