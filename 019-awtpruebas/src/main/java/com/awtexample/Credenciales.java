package com.awtexample;

public class Credenciales {
    private String nombre, pwd, email;

    public Credenciales (String nombre, String pwd, String email){
        this.nombre = nombre;
        this.pwd = pwd;
        this.email = email;
    }
    //SETTERS
    public void setNombre(String nombre){
        if(nombre.length() >= 6){
            this.nombre = nombre;
        } else System.out.println("Error el nombre tiene que tener al menos 6 caracteres");
    }
    public void setPwd(String pwd){
        boolean esValida = true;
        if(pwd.length() != 8){
            System.out.print("La contraseña tiene menos de 8 caracteres");
            esValida = false;
        }
        if(!pwd.matches(".*[A-Z].*")){
            System.out.print("La contraseña no contiene una mayuscula");
            esValida = false;
        }
        if(pwd.matches(".*[a-z].*")){
            System.out.print("La contraseña no contiene una minuscula");
            esValida = false;
        }
        if(pwd.matches(".*[!@#$%&*()_-+].*")){
            System.out.print("La contraseña no contiene un simbolo especial [!@#$%&*()_-+");
            esValida = false;
        }
        if(esValida){
            this.pwd = pwd;
        }
    }
    public void setEmail(String email){
        this.email = email;
    }
    //GETTERS
    public String getNombre (){
        return nombre;
    }
    public String getPwd(){
        return pwd;
    }
    public String getEmail(){
        return email;
    }
    
}
