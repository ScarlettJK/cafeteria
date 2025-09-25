package fca.cafeteria.domain;

import fca.cafeteria.data.Bebida;
import fca.cafeteria.data.CatalogoRepository;
import fca.cafeteria.data.TipoBebida;
import fca.cafeteria.data.TipoBebidaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CatalogoDomain {

    @Autowired
    private CatalogoRepository catalogoRepository;

    @Autowired
    private TipoBebidaRepository tipoBebidaRepository;

    // Registrar una bebida
    public String registrarBebida(Bebida bebida, TipoBebida tipoBebida) {
        Optional<TipoBebida> existente = tipoBebidaRepository.findById(tipoBebida.getIdTipoBebida());

        if (existente.isEmpty()) {
            tipoBebidaRepository.save(tipoBebida);
        }

        catalogoRepository.save(bebida);
        return "Bebida guardada";
    }

    // Buscar bebidas por nombre
    public List<Bebida> buscarPorNombre(String nombre) {
        return catalogoRepository.findAll()
                .stream()
                .filter(b -> b.getNombre().equalsIgnoreCase(nombre))
                .toList();
    }

    /*
    // Buscar bebidas por tipo
    public List<Bebida> buscarPorTipo(Integer idTipoBebida) {
        return catalogoRepository.findAll()
                .stream()
                .filter(b -> b.getIdTipoBebida().equals(idTipoBebida))
                .toList();
    }
    */

    // Buscar bebidas por tipo
    public List<Bebida> buscarPorTipo(Integer idTipoBebida) {
        return catalogoRepository.findByIdTipoBebida(idTipoBebida);
    }
}


