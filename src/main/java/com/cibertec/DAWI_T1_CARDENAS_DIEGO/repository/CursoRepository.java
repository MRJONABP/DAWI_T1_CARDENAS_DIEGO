package com.cibertec.DAWI_T1_CARDENAS_DIEGO.repository;

import com.cibertec.DAWI_T1_CARDENAS_DIEGO.model.Curso;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface CursoRepository extends JpaRepository<Curso, Long> {

    @Query("SELECT c FROM Curso c WHERE LOWER(c.nombre) LIKE LOWER(CONCAT('%', :nombre, '%'))")
    List<Curso> buscarPorNombreParcial(@Param("nombre") String nombre);
}
