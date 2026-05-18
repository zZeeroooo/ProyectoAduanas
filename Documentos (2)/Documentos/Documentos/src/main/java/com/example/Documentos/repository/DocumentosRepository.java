package com.example.Documentos.repository;

import com.example.Documentos.model.Documentos;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DocumentosRepository extends JpaRepository<Documentos,Long> {
}
