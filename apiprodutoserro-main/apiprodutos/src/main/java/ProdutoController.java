import com.example.apiprodutos.Service.ProdutoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;

@RestController
@RequestMapping("/produto")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @Autowired
    private CategoriaService categoriaService;

    // POST /produto
    @PostMapping
    public ResponseEntity<ProdutoResponse> criar(@RequestBody @Valid ProdutoCreateRequest request) {
        // Validação Regra de Negócio: com.example.apiprodutos.Model.CategoriaModel deve existir
        if (!categoriaService.existe(request.getCategoriaId())) {
            throw new IllegalArgumentException("com.example.apiprodutos.Model.CategoriaModel ID inexistente: " + request.getCategoriaId());
        }

        // Mapping DTO -> Entity (Passando null no ID pois será gerado)
        Produto novoProduto = AppMapper.toEntity(request, null);

        Produto salvo = produtoService.criar(novoProduto);

        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(salvo.getId())
                .toUri();

        return ResponseEntity.created(location).body(AppMapper.toResponse(salvo));
    }

    // GET /produto/{id}
    @GetMapping("/{id}")
    public ResponseEntity<ProdutoResponse> buscar(@PathVariable Long id) {
        return produtoService.buscarPorId(id)
                .map(produto -> ResponseEntity.ok(AppMapper.toResponse(produto)))
                .orElse(ResponseEntity.notFound().build());
    }

    // PUT /produto/{id}
    @PutMapping("/{id}")
    public ResponseEntity<ProdutoResponse> atualizar(@PathVariable Long id, @RequestBody @Valid ProdutoCreateRequest request) {
        // Validação com.example.apiprodutos.Model.CategoriaModel na atualização
        if (!categoriaService.existe(request.getCategoriaId())) {
            throw new IllegalArgumentException("com.example.apiprodutos.Model.CategoriaModel ID inexistente: " + request.getCategoriaId());
        }

        Produto produtoParaAtualizar = AppMapper.toEntity(request, id); // Reaproveita o DTO de criação

        boolean atualizou = produtoService.atualizar(id, produtoParaAtualizar);

        if (!atualizou) {
            return ResponseEntity.notFound().build();
        }

        // Retorna o objeto atualizado
        return ResponseEntity.ok(AppMapper.toResponse(produtoParaAtualizar));
    }

    // DELETE /produto/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        boolean removeu = produtoService.deletar(id);
        if (removeu) {
            return ResponseEntity.noContent().build(); // 204
        }
        return ResponseEntity.notFound().build(); // 404
    }
}