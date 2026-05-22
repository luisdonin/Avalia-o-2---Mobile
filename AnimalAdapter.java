package com.example.av2.model;

import com.google.gson.annotations.SerializedName;

public class Animal {

    @SerializedName("id")
    private Integer id;

    @SerializedName("descricao")
    private String nome;

    @SerializedName("cor")
    private String cor;

    @SerializedName("idade")
    private Integer idade;

    @SerializedName("ddd")
    private Integer ddd;

    @SerializedName("finalidade")
    private String finalidade;

    @SerializedName("valor")
    private Double valor;

    @SerializedName("idRaca")
    private Integer idRaca;

    @SerializedName("idCidade")
    private Integer idCidade;

    @SerializedName("cidade")
    private Cidade cidade;

    public Animal(){}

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

    public String getCor() {
        return cor;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public Integer getDdd() {
        return ddd;
    }

    public void setDdd(Integer ddd) {
        this.ddd = ddd;
    }

    public String getFinalidade() {
        return finalidade;
    }

    public void setFinalidade(String finalidade) {
        this.finalidade = finalidade;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public Integer getIdRaca() {
        return idRaca;
    }

    public void setIdRaca(Integer idRaca) {
        this.idRaca = idRaca;
    }

    public Integer getIdCidade() {
        return idCidade;
    }

    public void setIdCidade(Integer idCidade) {
        this.idCidade = idCidade;
    }

    public Cidade getCidade() {
        return cidade;
    }

    public void setCidade(Cidade cidade) {
        this.cidade = cidade;
    }
}
