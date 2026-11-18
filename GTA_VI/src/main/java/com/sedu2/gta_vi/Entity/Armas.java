package com.sedu2.gta_vi.Entity;

import jakarta.persistence.*;

public class Armas {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String nome_da_arma;
    private String fabricante;

    @Enumerated(EnumType.STRING)
    private Categoria categoria;
    private String imagem;
    private String descricao;

    public Armas(long id, String nome_da_arma, String fabricante, Categoria categoria, String imagem, String descricao) {
        this.id = id;
        this.nome_da_arma = nome_da_arma;
        this.fabricante = fabricante;
        this.categoria = categoria;
        this.imagem = imagem;
        this.descricao = descricao;
    }

    public Armas(String nome_da_arma, String fabricante, Categoria categoria, String imagem, String descricao) {
        this.nome_da_arma = nome_da_arma;
        this.fabricante = fabricante;
        this.categoria = categoria;
        this.imagem = imagem;
        this.descricao = descricao;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNome_da_arma() {
        return nome_da_arma;
    }

    public void setNome_da_arma(String nome_da_arma) {
        this.nome_da_arma = nome_da_arma;
    }

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public void setCategoria(Categoria categoria) {
        this.categoria = categoria;
    }

    public String getImagem() {
        return imagem;
    }

    public void setImagem(String imagem) {
        this.imagem = imagem;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }
}
