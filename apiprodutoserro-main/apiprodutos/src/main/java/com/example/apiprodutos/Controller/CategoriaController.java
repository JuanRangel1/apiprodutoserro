package com.example.apiprodutos.Controller;

import com.example.apiprodutos.DTOs.CategoriaDto;
import com.example.apiprodutos.Model.CategoriaModel;
import com.example.apiprodutos.Service.CategoriaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Optional;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    private final CategoriaService service;

    public CategoriaController(CategoriaService service) {
        this.service = service;
    }

    @GetMapping("categoria/{nome}")
    public ResponseEntity<?> ListarPorNome(@PathVariable String nome){
        Optional<CategoriaModel> model = service.filtrarNome(nome);
        return ResponseEntity.ok(model);
    }


    @GetMapping("categoria/{id}")
    public ResponseEntity<?> listarPorId(@PathVariable Long id){
        CategoriaDto categoria = service.ListarPorId(id);
        if(service.ListarPorId(id) != null){
            return  ResponseEntity.ok(categoria);
        }else {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("Categoria com id: "+id +" não foi encontrado");
        }
    }

}
