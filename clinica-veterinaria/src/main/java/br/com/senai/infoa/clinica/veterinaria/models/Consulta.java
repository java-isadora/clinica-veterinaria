package br.com.senai.infoa.clinica.veterinaria.models;
import java.time.LocalDateTime;

public class Consulta {
    private int id;
    private LocalDateTime dataHora;
    private String animal;
    private String atentendimento;

    public Consulta(){}

    public Consulta(int id, LocalDateTime dataHora, String animal, String atentendimento) {
        this.id = id;
        this.dataHora = dataHora;
        this.animal = animal;
        this.atentendimento = atentendimento;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }
    
    public String getAnimal() {
        return animal;
    }

    public void setAnimal(String animal) {
        this.animal = animal;
    }

    public String getAtentendimento() {
        return atentendimento;
    }

    public void setAtentendimento(String atentendimento) {
        this.atentendimento = atentendimento;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

}
