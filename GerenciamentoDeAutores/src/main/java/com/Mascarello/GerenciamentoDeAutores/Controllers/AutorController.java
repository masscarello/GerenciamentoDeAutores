package com.Mascarello.GerenciamentoDeAutores.Controllers;

import com.Mascarello.GerenciamentoDeAutores.Models.AutorModel;
import com.Mascarello.GerenciamentoDeAutores.Services.AutorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/autores")
public class AutorController {
    @Autowired
    private AutorService autorService;

    @PostMapping
    public ResponseEntity<AutorModel> criarAutor(@RequestBody AutorModel autorModel) {
        AutorModel requeste = autorService.criarAutor(autorModel);
        URI uri = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("{/id}")
                .buildAndExpand(autorModel.getId())
                .toUri();
        return ResponseEntity.created(uri).body(requeste);

    }

    @DeleteMapping
    public ResponseEntity<?> excluirAutor(@PathVariable Long id){
        autorService.excluirAutor(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping
    public ResponseEntity<List<AutorModel>> listarAutores(){
        List<AutorModel> requeste = autorService.listarAutores();
        return ResponseEntity.ok().body(requeste);
    }

    @PutMapping
    public ResponseEntity<AutorModel> atualizarAutor(@PathVariable Long id, @RequestBody AutorModel autorModel){
        AutorModel requeste = autorService.atualizarAutor(id, autorModel);
        return ResponseEntity.ok().body(requeste);

    }

}
