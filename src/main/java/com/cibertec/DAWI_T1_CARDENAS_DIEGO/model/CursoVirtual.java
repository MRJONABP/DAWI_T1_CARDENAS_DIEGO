package com.cibertec.DAWI_T1_CARDENAS_DIEGO.model;

import jakarta.persistence.Entity;

@Entity
public class CursoVirtual extends Curso {

    private String plataforma;
    private String linkZoom;

    // Getters y Setters
    public String getPlataforma() { return plataforma; }
    public void setPlataforma(String plataforma) { this.plataforma = plataforma; }

    public String getLinkZoom() { return linkZoom; }
    public void setLinkZoom(String linkZoom) { this.linkZoom = linkZoom; }
}
