package com.example.Scraping.DAO;

import com.example.Scraping.JPA.Seccion;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ISeccionDAO extends JpaRepository<Seccion, Integer>{
    
    @Query("FROM Seccion WHERE Lower(Nombre) = LOWER(:pNombre)")
    Seccion BuscarSiExiste(@Param ("pNombre") String Nombre); 
    
}
