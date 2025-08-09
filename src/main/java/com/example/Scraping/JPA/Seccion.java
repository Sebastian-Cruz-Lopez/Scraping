package com.example.Scraping.JPA;

import jakarta.persistence.Entity; 
import jakarta.persistence.Table; 
import jakarta.persistence.Id; 
import jakarta.persistence.Column; 
import jakarta.persistence.GeneratedValue; 
import jakarta.persistence.GenerationType; 

@Entity
@Table(name = "seccion")
public class Seccion {
    
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private int Id; 
    
    @Column(name = "nombre")
    private String Nombre; 
    
    public Seccion() {
    }
    
    public Seccion(int Id, String Nombre) {
        this.Id = Id; 
        this.Nombre = Nombre; 
    }
    
    public void setId(int Id) {
        this.Id = Id; 
    }
    
    public int getId() {
        return this.Id; 
    }
    
    public void setNombre(String Nombre) {
        this.Nombre = Nombre; 
    }
    
    public String getNombre() {
        return this.Nombre;
    }
    
}
