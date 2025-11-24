package com.example.apiprodutos.Mapper;

import com.example.apiprodutos.DTOs.CategoriaDto;
import com.example.apiprodutos.Model.CategoriaModel;

public class CategoriaMapper {
    public CategoriaModel map(CategoriaDto dto){
        CategoriaModel model = new CategoriaModel();
        model.setId(dto.id());
        model.setNome(dto.nome());
        model.setProdutos(dto.produtos());
        return  model;
    }

    public CategoriaDto map(CategoriaModel model){
        return  new CategoriaDto(model.getId(),model.getNome(),model.getProdutos());
    }
}
