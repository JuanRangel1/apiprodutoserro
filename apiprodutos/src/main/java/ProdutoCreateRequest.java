import jakarta.validation.constraints.*;
import lombok.Data;
import java.math.BigDecimal;

@Data
public class ProdutoCreateRequest {

    @NotBlank(message = "Nome é obrigatório")
    @Size(min = 2, message = "Nome deve ter no mínimo 2 caracteres")
    private String nome;

    @NotNull(message = "Valor é obrigatório")
    @DecimalMin(value = "0.01", message = "Valor deve ser maior que 0")
    private BigDecimal valor;

    @NotNull(message = "ID da categoria é obrigatório")
    private Long categoriaId;
}