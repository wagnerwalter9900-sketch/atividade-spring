package com.exemplo.controller;

import com.exemplo.model.Produto;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/produtos")
public class ProdutoController {

    private List<Produto> lista = new ArrayList<>();

    @GetMapping
    public List<Produto> listar() {
        return lista;
    }

    @PostMapping
    public Produto adicionar(@RequestBody Produto produto) {
        lista.add(produto);
        return produto;
    }

    @GetMapping("/{id}")
    public Produto buscarPorId(@PathVariable Long id) {
        Optional<Produto> produto = lista.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst();

        return produto.orElse(null);
    }

    @PutMapping("/{id}")
    public Produto atualizar(@PathVariable Long id, @RequestBody Produto produtoAtualizado) {
        for (Produto produto : lista) {
            if (produto.getId().equals(id)) {
                produto.setNome(produtoAtualizado.getNome());
                produto.setPreco(produtoAtualizado.getPreco());
                return produto;
            }
        }
        return null;
    }

    @DeleteMapping("/{id}")
    public String deletar(@PathVariable Long id) {
        lista.removeIf(produto -> produto.getId().equals(id));
        return "Produto removido com sucesso!";
    }
}

