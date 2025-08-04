package com.cibertec.DAWI_T1_CARDENAS_DIEGO.model;

import jakarta.persistence.*;

@Entity
public class Matricula {

    @Id
    private Long id;

    @ManyToOne
    private Alumno alumno;

    @ManyToOne
    private Curso curso;

    // Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public Alumno getAlumno() { return alumno; }
    public void setAlumno(Alumno alumno) { this.alumno = alumno; }

    public Curso getCurso() { return curso; }
    public void setCurso(Curso curso) { this.curso = curso; }
}
