package fca.cafeteria.presentation;

import fca.cafeteria.data.Bebida;
import fca.cafeteria.data.TipoBebida;
import fca.cafeteria.domain.CatalogoDomain;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/catalogo")
public class CatalogoController {

    @Autowired
    private CatalogoDomain catalogoDomain;

    // POST -> Registrar bebida
    @PostMapping("/registrar")
    public String registrar(@RequestBody Bebida bebida, @RequestBody TipoBebida tipoBebida) {
        return catalogoDomain.registrarBebida(bebida, tipoBebida);
    }


    // GET -> Buscar bebidas por nombre
    @GetMapping("/bebidas/nombre")
    public List<Bebida> buscarPorNombre(@RequestParam String nombre) {
        return catalogoDomain.buscarPorNombre(nombre);
    }


    // GET -> Buscar bebidas por tipo
    @GetMapping("/bebidas/tipo")
    public List<Bebida> buscarPorTipo(@RequestParam int idTipoBebida) {
        return catalogoDomain.buscarPorTipo(idTipoBebida);
    }
}

