import java.util.List;
import java.util.Optional;

public interface CategoriaService {
    List<Categoria> listar(String nomeFilter);
    Optional<Categoria> buscarPorId(Long id);
    boolean existe(Long id);
}

