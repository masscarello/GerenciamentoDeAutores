package com.Mascarello.GerenciamentoDeAutores.Services;

import com.Mascarello.GerenciamentoDeAutores.Models.AutorModel;
import com.Mascarello.GerenciamentoDeAutores.Repositories.AutorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class AutorService {
    @Autowired
    AutorRepository autorRepository;

    public void excluirAutor(@PathVariable Long id){
        autorRepository.deleteById(id);
    }

    public AutorModel criarAutor(@RequestBody AutorModel autorModel){
        return autorRepository.save(autorModel);


    }

    public List<AutorModel> listarAutores(){
        return autorRepository.findAll();

    }

    public AutorModel atualizarAutor(@PathVariable Long id, @RequestBody AutorModel autorModel){
        AutorModel autorNovo = autorRepository.findById(id).get();
        autorNovo.setNome(autorModel.getNome());
        return autorRepository.save(autorNovo);
    }


}
