package com.example.Scraping.DAO;

import com.example.Scraping.JPA.VistaTitular;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface IVistaTitularDAO extends JpaRepository <VistaTitular, Integer>{
    
    @Query(value = "SELECT * FROM VistaTitular WHERE LOWER(NombreSeccion) LIKE LOWER(CONCAT('%', :pNombreSeccion, '%')) OFFSET :pInicio ROWS FETCH NEXT 50 ROWS ONLY", 
            nativeQuery = true)
    List<VistaTitular> BuscarPorSeccion(@Param("pNombreSeccion")String NombreSeccion, @Param ("pInicio") int Inicio); 
    
}
