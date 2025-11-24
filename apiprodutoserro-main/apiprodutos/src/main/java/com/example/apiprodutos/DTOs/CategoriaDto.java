package com.example.apiprodutos.DTOs;

import com.example.apiprodutos.Model.ProdutoModel;

import java.util.List;

public record CategoriaDto(
        Long id,
        String nome,
        List<ProdutoModel> produtos
){}