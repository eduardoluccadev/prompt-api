package com.example.prompt_api.entity;

import java.time.LocalDateTime;

public class Prompt {

    private Long id;
    private String modelo;
    private Integer versao;
    private String conteudo;
    private LocalDateTime criadoEm;
    private Boolean ativo;

    public Prompt() {
    }

    public Prompt(Long id, String modelo, Integer versao, String conteudo,
                  LocalDateTime criadoEm, Boolean ativo) {
        this.id = id;
        this.modelo = modelo;
        this.versao = versao;
        this.conteudo = conteudo;
        this.criadoEm = criadoEm;
        this.ativo = ativo;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public Integer getVersao() {
        return versao;
    }

    public void setVersao(Integer versao) {
        this.versao = versao;
    }

    public String getConteudo() {
        return conteudo;
    }

    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }

    public LocalDateTime getCriadoEm() {
        return criadoEm;
    }

    public void setCriadoEm(LocalDateTime criadoEm) {
        this.criadoEm = criadoEm;
    }

    public Boolean getAtivo() {
        return ativo;
    }

    public void setAtivo(Boolean ativo) {
        this.ativo = ativo;
    }
}
