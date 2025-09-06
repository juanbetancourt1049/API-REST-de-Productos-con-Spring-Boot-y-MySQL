package com.example.Parcial1.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.Parcial1.model.Producto;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {
}