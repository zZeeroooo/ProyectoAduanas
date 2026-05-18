package com.example.ps_alimentos.Repository;

import com.example.ps_alimentos.Model.Alimento;
import org.hibernate.boot.models.JpaAnnotations;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AlimentoRepository extends JpaRepository<Alimento, Long>{

}
