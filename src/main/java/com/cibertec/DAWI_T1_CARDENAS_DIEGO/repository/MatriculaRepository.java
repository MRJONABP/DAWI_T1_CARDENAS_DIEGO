package com.cibertec.DAWI_T1_CARDENAS_DIEGO.repository;

import com.cibertec.DAWI_T1_CARDENAS_DIEGO.model.Matricula;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface MatriculaRepository extends JpaRepository<Matricula, Long> {

    @Query("SELECT m FROM Matricula m WHERE m.alumno.email = :email")
    List<Matricula> listarPorEmailAlumno(@Param("email") String email);
}
