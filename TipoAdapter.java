package com.example.av2.model;

import com.google.gson.annotations.SerializedName;

public class Cidade {

    @SerializedName("id")
    private Integer id;

    @SerializedName("nome")
    private String nome;

    @SerializedName("uf")
    private String uf;

    @SerializedName("ddd")
    private Integer ddd;

    public Cidade() {}

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getUf() {
        return uf;
    }

    public void setUf(String uf) {
        this.uf = uf;
    }

    public Integer getDdd() {
        return ddd;
    }

    public void setDdd(Integer ddd) {
        this.ddd = ddd;
    }

    @Override
    public String toString() {
        return nome != null ? nome : "";
    }
}
