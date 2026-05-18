package com.example.multas.Repository;

import com.example.multas.Model.Multa;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RepositoryMultas extends JpaRepository<Multa, Long> {
}
