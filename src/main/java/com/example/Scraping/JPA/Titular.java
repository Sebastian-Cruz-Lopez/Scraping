package com.example.Scraping.JPA;

import jakarta.persistence.Entity; 
import jakarta.persistence.Table; 
import jakarta.persistence.Id; 
import jakarta.persistence.GeneratedValue; 
import jakarta.persistence.GenerationType; 
import jakarta.persistence.Column; 
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
@Table(name = "titular")
public class Titular {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name = "id")
    private int Id; 
    
    @Column (name = "titulo")
    private String Titulo; 
    
    @Column (name = "url")
    private String Url; 
    
    @ManyToOne
    @JoinColumn(name = "idseccion")
    public Seccion Seccion; 
    
    public Titular() {
    }
    
    public Titular(int Id, String Titulo, String Url) {
        this.Id = Id; 
        this.Titulo = Titulo;
        this.Url = Url; 
    }
    
    public void setId(int Id) {
        this.Id = Id; 
    }
    
    public int getId() {
        return this.Id; 
    }
    
    public void setTitulo(String Titulo) {
        this.Titulo = Titulo; 
    }
    
    public String getTitulo() {
        return this.Titulo;
    }
    
    public void setUrl(String Url) {
        this.Url = Url;
    }
    
    public String getUrl() {
        return this.Url; 
    }
    
}
