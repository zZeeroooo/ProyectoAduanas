package com.example.inspecciones.Repository;

import com.example.inspecciones.Model.Inspeccion;
import org.springframework.data.jpa.repository.JpaRepository;

public interface InspeccionRepository extends JpaRepository<Inspeccion, Long> {
}
