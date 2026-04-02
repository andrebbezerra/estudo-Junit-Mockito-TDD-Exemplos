package org.example;

public class Usuario {
    private String nome;
    private String email;
    private String senhaCriptografada;

    public void setSenhaCriptografada(String senha) {
        this.senhaCriptografada = senha;
    }
    public String getSenhaCriptografada() {
        return this.senhaCriptografada;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getNome() {
        return this.nome;
    }

    public String getEmail() {
        return this.email;
    }
}
