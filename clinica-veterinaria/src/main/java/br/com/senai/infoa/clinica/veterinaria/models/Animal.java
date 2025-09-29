package br.com.senai.infoa.clinica.veterinaria.models;

public class Animal {
    private int id;
    private String nome;
    private String raca;
    private String especie;
    private String idade;
    private String infoMedica;

    public Animal (){}

    public Animal(int id, String nome, String raca, String especie,
    String idade, String infoMedica){
        this.id = id;
        this.nome = nome;
        this.raca = raca;
        this.especie = especie;
        this.idade = idade;
        this.infoMedica = infoMedica;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public String getIdade() {
        return idade;
    }

    public void setIdade(String idade) {
        this.idade = idade;
    }

    public String getInfoMedica() {
        return infoMedica;
    }

    public void setInfoMedica(String infoMedica) {
        this.infoMedica = infoMedica;
    }
    
}
