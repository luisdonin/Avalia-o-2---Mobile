package com.example.av2.model;

import com.google.gson.annotations.SerializedName;

public class Raca {
    @SerializedName("id")
    private Integer id;

    @SerializedName("descricao")
    private String descricao;

    @SerializedName("idTipo")
    private Integer idTipo;

    public Raca(){}

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public Integer getIdTipo() {
        return idTipo;
    }

    public void setIdTipo(Integer idTipo) {
        this.idTipo = idTipo;
    }

    @Override
    public String toString() {
        return descricao != null ? descricao : "";
    }
}
