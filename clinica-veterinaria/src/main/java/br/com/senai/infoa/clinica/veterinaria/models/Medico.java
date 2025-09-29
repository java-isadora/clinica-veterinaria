package br.com.senai.infoa.clinica.veterinaria.models;

public class Medico {
    private int id;
    private String nome;
    private String crmv;
    private String especializacao;
    private String jonadaMedica;

    public Medico(){}

    public Medico(int id, String nome, String crmv, String especializacao, String jonadaMedica) {
        this.id = id;
        this.nome = nome;
        this.crmv = crmv;
        this.especializacao = especializacao;
        this.jonadaMedica = jonadaMedica;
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

    public String getCrmv() {
        return crmv;
    }

    public void setCrmv(String crmv) {
        this.crmv = crmv;
    }

    public String getEspecializacao() {
        return especializacao;
    }

    public void setEspecializacao(String especializacao) {
        this.especializacao = especializacao;
    }

    public String getJonadaMedica() {
        return jonadaMedica;
    }

    public void setJonadaMedica(String jonadaMedica) {
        this.jonadaMedica = jonadaMedica;
    }


    
}
