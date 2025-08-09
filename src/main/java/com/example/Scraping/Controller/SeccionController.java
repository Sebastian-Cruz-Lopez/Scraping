package com.example.Scraping.Controller;

import com.example.Scraping.DAO.ISeccionDAO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/seccion")
public class SeccionController {
    
    @Autowired
    private ISeccionDAO iSeccionDAO; 
    
    @GetMapping
    public ResponseEntity GetAll() {
        return ResponseEntity.ofNullable(iSeccionDAO.findAll()); 
    } 
}
