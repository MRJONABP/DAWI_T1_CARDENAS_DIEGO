package com.cibertec.DAWI_T1_CARDENAS_DIEGO.model;

import jakarta.persistence.Entity;

@Entity
public class CursoPresencial extends Curso {

    private String aula;
    private String horario;

    // Getters y Setters
    public String getAula() { return aula; }
    public void setAula(String aula) { this.aula = aula; }

    public String getHorario() { return horario; }
    public void setHorario(String horario) { this.horario = horario; }
}
