package com.example.clubnautico.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import com.example.clubnautico.model.Salida;

@Repository
public interface SalidaRepository extends JpaRepository<Salida, Long> {

	@Query("SELECT s FROM Salida s WHERE s.destino = :destino")
	List<Salida> buscarPorDestino(@Param("destino") String destino);
}