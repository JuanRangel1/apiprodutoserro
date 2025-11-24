package com.example.apiprodutos.Service;

import com.example.apiprodutos.DTOs.CategoriaDto;
import com.example.apiprodutos.Mapper.CategoriaMapper;
import com.example.apiprodutos.Model.CategoriaModel;
import com.example.apiprodutos.Repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class CategoriaService {

    private final CategoriaRepository repository;
    private final CategoriaMapper mapper;


    public CategoriaService(CategoriaRepository repository, CategoriaMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public Optional<CategoriaModel> filtrarNome(String nome){
        return repository.findByNome(nome);
    }

    public CategoriaDto ListarPorId(Long id){
        Optional<CategoriaModel> listarPorId = repository.findById(id);
        return listarPorId.map(mapper::map).orElse(null);
    }



}
