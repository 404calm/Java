package com.ex1universidad;

import java.time.LocalDateTime;

public class Curso {
    private int id, creditos, activo;
    private String clave, nombre, descripcion, semestre;
    private LocalDateTime created_at, updated_at;
    
    public Curso (int id, String clave, String nombre, String descripcion, int creditos, String semestre, int activo, LocalDateTime created_at, LocalDateTime updated_at){
        this.id = id;
        this.clave = clave;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.creditos = creditos;
        this.semestre = semestre;
        this.activo = activo;
        this.created_at = created_at;
        this.updated_at = updated_at;
    }
    //SETTERS
    public void setId(int id){
        this.id = id;
    }
    public void setClave(String clave){
        this.clave = clave;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public void setDescripcion(String descripcion){
        this.descripcion = descripcion;
    }
    public void setCreditos(int creditos){
        this.creditos = creditos;
    }
    public void setSemestre(String semestre){
        this.semestre = semestre;
    }
    public void setActivo(int activo){
        this.activo = activo;
    }
    public void setCreated_At(LocalDateTime created_at){
        this.created_at = created_at;
    }
    public void setUpdated_At(LocalDateTime updated_at){
        this.updated_at = updated_at;
    }
    //GETTERS
    public int getId(){
        return id;
    }
    public String getClave(){
        return clave;
    }
    public String getNombre(){
        return nombre;
    }
    public String getDescripcion(){
        return descripcion;
    }
    public int getCreditos(){
        return creditos;
    }
    public String getSemestre(){
        return semestre;
    }
    public int getActivo(){
        return activo;
    }
    public LocalDateTime getCreated_At(){
        return created_at;
    }
    public LocalDateTime getUpdated_At(){
        return updated_at;
    }
    //METODOS PROPIOS
    //TOSTRING
}   
