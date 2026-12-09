package com.ex1universidad;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class Estudiante {
    private int id, activo;
    private String matricula, nombre, apellido, email, telefono;
    private LocalDate fecha_nac;
    private LocalDateTime created_at, updated_at;
    
    public Estudiante(int id, String matricula, String nombre, String apellido, String email, LocalDate fecha_nac, String telefono, int activo, LocalDateTime created_at, LocalDateTime updated_at){
        this.id = id;
        this.matricula = matricula;
        this.nombre = nombre;
        this.apellido = apellido;
        this.email = email;
        this.fecha_nac = fecha_nac;
        this.telefono = telefono;
        this.activo = activo;
        this.created_at = created_at;
        this.updated_at = updated_at;
    }
    //SETTERS
    public void setId(int id){
        this.id = id;
    }
    public void setMatricula(String matricula){
        this.matricula = matricula;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    public void setApellido(String apellido){
        this.apellido = apellido;
    }
    public void setEmail(String email){
        this.email = email;
    }
    public void setFecha_Nac(LocalDate fecha_nac){
        this.fecha_nac = fecha_nac;
    }
    public void setTelefono(String telefono){
        this.telefono = telefono;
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
    public String getMatricula(){
        return matricula;
    }
    public String getNombre(){
        return nombre;
    }
    public String getApellidos(){
        return apellido;
    }
    public String getEmail(){
        return email;
    }
    public LocalDate getFecha_Nac(){
        return fecha_nac;
    }
    public String getTelefono(){
        return telefono;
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
