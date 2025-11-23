import lombok.AllArgsConstructor;
import lombok.Data;
import java.math.BigDecimal;

@Data
@AllArgsConstructor
public class ProdutoResponse {
    private Long id;
    private String nome;
    private BigDecimal valor;
    private Long categoriaId;
}