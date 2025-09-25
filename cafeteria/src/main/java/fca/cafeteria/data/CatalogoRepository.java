package fca.cafeteria.data;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface CatalogoRepository extends JpaRepository<Bebida, Integer> {
    // Consulta por tipo de bebida
    List<Bebida> findByIdTipoBebida(Integer idTipoBebida);
}



