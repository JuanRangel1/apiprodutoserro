package com.example.apiprodutos.Service;

import com.example.apiprodutos.Model.CategoriaModel;
import org.springframework.stereotype.Service;
import jakarta.annotation.PostConstruct;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;
import java.util.stream.Collectors;

@Service
public class AppService implements CategoriaService, ProdutoService {

    private final List<CategoriaModel> categorias = new ArrayList<>();
    private final List<Produto> produtos = new ArrayList<>();
    private final AtomicLong produtoIdCounter = new AtomicLong(3); // Começa do 3 pois já teremos 3 seeds

    @PostConstruct
    public void seed() {
        // Seed Categorias
        categorias.add(new CategoriaModel(1L, "Eletrônicos"));
        categorias.add(new CategoriaModel(2L, "Livros"));
        categorias.add(new CategoriaModel(3L, "Games"));

        // Seed Produtos
        produtos.add(new Produto(1L, "Teclado Mecânico", new BigDecimal("250.00"), 1L));
        produtos.add(new Produto(2L, "Effective Java", new BigDecimal("190.00"), 2L));
        produtos.add(new Produto(3L, "Controle sem fio", new BigDecimal("320.00"), 3L));
    }

    // --- Métodos com.example.apiprodutos.Model.CategoriaModel ---
    @Override
    public List<CategoriaModel> listar(String nomeFilter) {
        if (nomeFilter == null || nomeFilter.isBlank()) {
            return new ArrayList<>(categorias);
        }
        return categorias.stream()
                .filter(c -> c.getNome().toLowerCase().contains(nomeFilter.toLowerCase()))
                .collect(Collectors.toList());
    }

    @Override
    public Optional<CategoriaModel> buscarPorId(Long id) {
        return categorias.stream().filter(c -> c.getId().equals(id)).findFirst();
    }

    @Override
    public boolean existe(Long id) {
        return categorias.stream().anyMatch(c -> c.getId().equals(id));
    }

    // --- Métodos ProdutoModel ---
    @Override
    public List<Produto> listarPorCategoria(Long categoriaId) {
        return produtos.stream()
                .filter(p -> p.getCategoriaId().equals(categoriaId))
                .collect(Collectors.toList());
    }

    @Override
    public Produto criar(Produto produto) {
        produto.setId(produtoIdCounter.incrementAndGet());
        produtos.add(produto);
        return produto;
    }

    @Override
    public Optional<Produto> buscarPorId(Long id) {
        return produtos.stream().filter(p -> p.getId().equals(id)).findFirst();
    }

    @Override
    public boolean atualizar(Long id, Produto produtoAtualizado) {
        Optional<Produto> existente = buscarPorId(id);
        if (existente.isPresent()) {
            Produto p = existente.get();
            p.setNome(produtoAtualizado.getNome());
            p.setValor(produtoAtualizado.getValor());
            p.setCategoriaId(produtoAtualizado.getCategoriaId());
            return true;
        }
        return false;
    }

    @Override
    public boolean deletar(Long id) {
        return produtos.removeIf(p -> p.getId().equals(id));
    }
}