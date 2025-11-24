import com.example.apiprodutos.Model.CategoriaModel;

public class AppMapper {

    public static Produto toEntity(ProdutoCreateRequest dto, Long newId) {
        Produto p = new Produto();
        p.setId(newId);
        p.setNome(dto.getNome());
        p.setValor(dto.getValor());
        p.setCategoriaId(dto.getCategoriaId());
        return p;
    }

    public static ProdutoResponse toResponse(Produto entity) {
        return new ProdutoResponse(
                entity.getId(),
                entity.getNome(),
                entity.getValor(),
                entity.getCategoriaId()
        );
    }

    public static CategoriaResponse toResponse(CategoriaModel entity) {
        return new CategoriaResponse(entity.getId(), entity.getNome());
    }
}