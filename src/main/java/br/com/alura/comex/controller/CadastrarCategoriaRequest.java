package br.com.alura.comex.controller;

import br.com.alura.comex.model.Categoria;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public class CadastrarCategoriaRequest {
    @NotNull
    @NotBlank
    private String nome;

    public Categoria toCategoria() {
        var categoria = new Categoria();
        categoria.setNome(this.nome);
        return categoria;
    }

    public String getNome() {
        return this.nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }
}
