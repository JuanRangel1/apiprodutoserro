import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/categoria")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService; // IoC via Interface

    @Autowired
    private ProdutoService produtoService; // IoC via Interface

    // GET /categoria?nome=
    @GetMapping
    public ResponseEntity<List<CategoriaResponse>> listar(@RequestParam(required = false) String nome) {
        List<CategoriaResponse> response = categoriaService.listar(nome)
                .stream()
                .map(AppMapper::toResponse)
                .collect(Collectors.toList());
        return ResponseEntity.ok(response);
    }

    // GET /categoria/{id}/produto
    @GetMapping("/{id}/produto")
    public ResponseEntity<List<ProdutoResponse>> listarProdutosDaCategoria(@PathVariable Long id) {
        if (!categoriaService.existe(id)) {
            // Poderia retornar 404 aqui se a categoria não existir, 
            // mas o requisito foca em retornar a lista de produtos (vazia ou não)
            // Vamos assumir que se a categoria não existe, retorna lista vazia ou 404.
            // Vou colocar 404 para ser mais semântico.
            return ResponseEntity.notFound().build();
        }

        List<ProdutoResponse> response = produtoService.listarPorCategoria(id)
                .stream()
                .map(AppMapper::toResponse)
                .collect(Collectors.toList());

        return ResponseEntity.ok(response);

    }
}