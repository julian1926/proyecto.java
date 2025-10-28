/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;

import java.time.LocalDateTime;

/**
 *
 * @author USUARIO
 */
public class Duenos {
    //Atributos
    private int id;
    private String nombre_completo;
    private String documento_identidad;
    private String direccion;
    private String telefono;
    private String email;
    private String contacto_emergencia;
    private LocalDateTime fecha_registro;
    private boolean activo;
    
    //Constructor...
    public Duenos(int id, String nombre_completo, String documento_identidad, String direccion, String telefono,
        String email, String contacto_emergencia, LocalDateTime fecha_registro, boolean activo){
        
        this.id = id;
        this.nombre_completo = nombre_completo;
        this.documento_identidad = documento_identidad;
        this.direccion = direccion;
        this.telefono = telefono;
        this.email = email;
        this.contacto_emergencia = contacto_emergencia;
        this.fecha_registro = fecha_registro;
        this.activo = activo;
    }
    
    //Constructor..
    public Duenos( String nombre_completo, String documento_identidad, String direccion, String telefono,
        String email, String contacto_emergencia, LocalDateTime fecha_registro, boolean activo){
        
        this.nombre_completo = nombre_completo;
        this.documento_identidad = documento_identidad;
        this.direccion = direccion;
        this.telefono = telefono;
        this.email = email;
        this.contacto_emergencia = contacto_emergencia;
        this.fecha_registro = fecha_registro;
        this.activo = activo;
    }
    
    //constructor vacio
    public Duenos(){}
    
    
    //getters
    public int getId(){
        return id;
    }
    
    public String getNombre_completo(){
        return nombre_completo;
    }
    
    public String getDocumento_Identidad(){
        return documento_identidad;
    }
    
    public String getDireccion(){
        return direccion;
    }
    
    public String getTelefono(){
        return telefono;
    }
    
    public String getEmail(){
        return email;
    }
    
    public String getContacto_emergencia(){
        return contacto_emergencia;
    }
    
    public LocalDateTime getFecha_registro(){
        return fecha_registro;
    }
    
    public boolean getActivo(){
        return activo;
    }
    
    //setters
    
    public void setId(int id){
        this.id = id;
    }
    
    public void setNombre_completo(String nombre_completo){
        this.nombre_completo = nombre_completo;
    }
    
    public void setDocumento_identidad(String documento_identidad){
        this.documento_identidad = documento_identidad;
    }
    
    public void setDireccion(String direccion){
        this.direccion = direccion;
    }
    
    public void setTelefono(String telefono){
        this.telefono = telefono;
    }
    
    public void setEmail(String email){
        this.email = email;
    }
    
    public void setContacto_emergencia(String contacto_emergencia){
        this.contacto_emergencia = contacto_emergencia;
    }
    
    public void setFecha_registro(LocalDateTime fecha_registro){
        this.fecha_registro = fecha_registro;
    }
    
    public void setActivo(boolean activo){
        this.activo = activo;
    }
    
    //Modificamos el metodo toString
    
    @Override
    public String toString(){
        return "Dueño{\n"+
               "id= "+id+"\n"+
               "nombre= "+nombre_completo+"\n"+
               "documento_identidad= "+documento_identidad+"\n"+
               "direccion= "+direccion+"\n"+
               "telefono= "+telefono+"\n"+
               "email= "+email+"\n"+
               "contacto_emergencia= "+contacto_emergencia+"\n"+
               "fecha_registro "+fecha_registro+"\n"+
               "activo= "+activo+"\n"+
               "}";
    }
}
