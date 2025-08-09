package com.example.Scraping.DAO;

import com.example.Scraping.JPA.Titular;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface ITitularDAO extends JpaRepository <Titular, Integer>{
    
    @Query("FROM Titular WHERE UPPER(Titulo) LIKE UPPER(CONCAT('%', :pTitulo, '%'))")
    List<Titular> Busqueda(@Param("pTitulo") String Busqueda);
    
    @Query("FROM Titular WHERE Url = :pUrl")
    Titular BuscarSiExiste(@Param("pUrl") String Url); 
    
    
}
