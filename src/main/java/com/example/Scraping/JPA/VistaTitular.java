package com.example.Scraping.JPA;

import jakarta.persistence.Entity; 
import jakarta.persistence.Table; 
import jakarta.persistence.Id; 
import jakarta.persistence.Column; 
import jakarta.persistence.GeneratedValue; 
import jakarta.persistence.GenerationType; 
import jakarta.persistence.NamedStoredProcedureQuery;
import jakarta.persistence.ParameterMode;
import jakarta.persistence.StoredProcedureParameter;

@Entity
@NamedStoredProcedureQuery(
        name = "titularporseccion", 
        procedureName = "titularporseccion", 
        resultClasses = VistaTitular.class, 
        parameters = {
            @StoredProcedureParameter(
                    mode = ParameterMode.IN, 
                    type = String.class
            ), 
            
            @StoredProcedureParameter (
                    mode = ParameterMode.IN,
                    type = int.class
            ), 
            
            @StoredProcedureParameter(
                    mode = ParameterMode.REF_CURSOR, 
                    type = void.class
            )
            
        }
)

@Table (name = "vistatitular")
public class VistaTitular {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column (name = "id")
    private int Id; 
    
    @Column (name = "titulo")
    private String Titulo; 
    
    @Column (name = "url")
    private String Url; 
    
    @Column (name = "idseccion")
    private int IdSeccion; 
    
    @Column (name = "nombreseccion")
    private String NombreSeccion; 
    
    public VistaTitular() {
    }
    
    public void setId(int Id) {
        this.Id = Id; 
    }
    
    public int getId() {
        return this.Id; 
    }
    
    public void setTitulo (String Titulo) {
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
    
    public void setIdSeccion(int IdSeccion) {
        this.IdSeccion = IdSeccion; 
    }
    
    public int getIdSeccion() {
        return this.IdSeccion; 
    }
    
    public void setNombreSeccion(String NombreSeccion) {
        this.NombreSeccion = NombreSeccion; 
    }
    
    public String getNombreSeccion() {
        return this.NombreSeccion; 
    }
    
}
