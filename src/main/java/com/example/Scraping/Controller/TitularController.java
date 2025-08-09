package com.example.Scraping.Controller;

import com.example.Scraping.DAO.ITitularDAO;
import com.example.Scraping.DAO.IVistaTitularDAO;
import com.example.Scraping.JPA.Result;
import com.example.Scraping.JPA.ResultVistaTitular;
import com.example.Scraping.Scraping.MercadoLibreScraping;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/seccion")
public class TitularController {

    @Autowired
    private MercadoLibreScraping mercadoLibreScraping;

    @PostMapping("/scrape")
    public ResponseEntity busqueda(@RequestParam("q") String q) {
        Result result = mercadoLibreScraping.Busqueda(q);
        return ResponseEntity.status(result.AccionExitosa ? HttpStatus.OK : HttpStatus.BAD_REQUEST)
                .body(result);
    }

    @GetMapping("/search")
    public ResponseEntity buscarPorSeccion(@RequestParam("q") String q,
            @RequestParam("pagina") int pagina) {

        if (pagina < 1) {
            Result result = new Result();
            result.AccionExitosa = false;
            result.Mensaje = "Número de página menor a 1";
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(result);
        }

        ResultVistaTitular result = new ResultVistaTitular();
        result.AccionExitosa = true;
        result.Titulares = mercadoLibreScraping.BuscarPorSeccion(q, pagina);

        return ResponseEntity.ok(result);
    }
}
