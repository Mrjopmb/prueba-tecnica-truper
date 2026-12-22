package com.example.demo.repository;

import com.example.demo.entity.Sucursales;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SucursalesRepository extends JpaRepository<Sucursales, Long> {
}
