package com.example.apiprodutos.Repository;

import com.example.apiprodutos.Model.CategoriaModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoriaRepository extends JpaRepository<CategoriaModel, Long> {
        Optional<CategoriaModel> findByNome(String nome);
}
