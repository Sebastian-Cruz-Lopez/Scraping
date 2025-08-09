package com.example.Scraping.Scraping;

import com.example.Scraping.DAO.ISeccionDAO;
import com.example.Scraping.DAO.ITitularDAO;
import com.example.Scraping.DAO.IVistaTitularDAO;
import com.example.Scraping.JPA.Result;
import com.example.Scraping.JPA.Seccion;
import com.example.Scraping.JPA.Titular;
import com.example.Scraping.JPA.VistaTitular;
import jakarta.persistence.EntityManager;
import jakarta.persistence.StoredProcedureQuery;
import jakarta.persistence.TypedQuery;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import java.util.stream.Collectors;
import static java.util.stream.Collectors.toList;
import javax.swing.text.Document;
import org.jsoup.Jsoup;
import org.jsoup.select.Elements;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class MercadoLibreScraping {

    @Autowired
    private ITitularDAO iTitularDAO;

    @Autowired
    private ISeccionDAO iSeccionDAO;

    @Autowired
    private EntityManager entityManager;

    public Result Busqueda(String busqueda) {
        Result result = new Result();
        String url = "https://listado.mercadolibre.com.mx/" + busqueda;

        try {
            org.jsoup.nodes.Document document = Jsoup.connect(url).get();
            Elements productos = document.select("a.poly-component__title");

            // Registrar sección si no existe
            Seccion seccion = iSeccionDAO.BuscarSiExiste(busqueda);
            if (seccion == null) {
                seccion = new Seccion();
                seccion.setNombre(busqueda);
                seccion = iSeccionDAO.save(seccion);
            }
            Seccion seccionFinal = new Seccion(seccion.getId(), seccion.getNombre());

            List<Titular> titulares = productos.stream()
                    .map(p -> {
                        String urlOriginal = p.attr("href").split("searchVariation")[0];
                        String tituloLimpio = p.text()
                                .replaceAll("[^a-zA-Z0-9áéíóúÁÉÍÓÚñÑ ]", "") // quitar símbolos especiales
                                .trim();

                        Titular t = new Titular();
                        t.Seccion = seccionFinal;
                        t.setTitulo(tituloLimpio.length() > 255 ? tituloLimpio.substring(0, 250) : tituloLimpio);
                        t.setUrl(urlOriginal);
                        return t;
                    })
                    .filter(t -> t.getTitulo().split("\\s+").length > 5)
                    .collect(Collectors.toMap(
                            Titular::getUrl,
                            t -> t,
                            (t1, t2) -> t1
                    ))
                    .values().stream()
                    .limit(20)
                    .toList();

            for (Titular t : titulares) {
                if (iTitularDAO.BuscarSiExiste(t.getUrl()) == null) {
                    iTitularDAO.save(t);
                }
            }

            // Estadísticas
            long total = titulares.size();
            double promedioLongitud = titulares.stream()
                    .mapToInt(t -> t.getTitulo().length())
                    .average()
                    .orElse(0);

            result.AccionExitosa = true;
            result.Mensaje = String.format("Resultados obtenidos. Total: %d, Promedio longitud títulos: %.2f", total, promedioLongitud);
            result.Productos = titulares;

        } catch (IOException ex) {
            result.AccionExitosa = false;
            result.Mensaje = ex.getMessage();
        }

        return result;
    }

    public List<VistaTitular> BuscarPorSeccion(String nombreSeccion, int pagina) {
        int limite = (pagina > 1) ? (pagina - 1) * 50 : 0;

        StoredProcedureQuery query = entityManager.createNamedStoredProcedureQuery("titularporseccion");
        query.setParameter(1, nombreSeccion);
        query.setParameter(2, limite);
        query.execute();

        return query.getResultList().stream()
                .sorted(Comparator.comparing(VistaTitular::getNombreSeccion))
                .toList();
    }
}
