package com.example.apiprodutos.Service;

import java.util.List;
import java.util.Optional;

public interface ProdutoService {
    List<Produto> listarPorCategoria(Long categoriaId);
    Produto criar(Produto produto);
    Optional<Produto> buscarPorId(Long id);
    boolean atualizar(Long id, Produto produtoAtualizado);
    boolean deletar(Long id);
}