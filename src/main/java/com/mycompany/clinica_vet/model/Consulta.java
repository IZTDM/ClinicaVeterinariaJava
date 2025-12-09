package com.mycompany.clinica_vet.model;
import java.time.LocalDateTime;
import java.util.List;

public class Consulta {
    private int id;
    private LocalDateTime dataHora;
    private String diagnostico;
    private int animal_id;
    private Double valor;
    private int veterinario_id;

    public Consulta(int id, LocalDateTime dataHora, String diagnostico, int animal_id, Double valor, int veterinario_id) {
        this.id = id;
        this.dataHora = dataHora;
        this.diagnostico = diagnostico;
        this.animal_id = animal_id;
        this.valor = valor;
        this.veterinario_id = veterinario_id;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDateTime getDataHora() {
        return dataHora;
    }

    public void setDataHora(LocalDateTime dataHora) {
        this.dataHora = dataHora;
    }

    public String getDiagnostico() {
        return diagnostico;
    }

    public void setDiagnostico(String diagnostico) {
        this.diagnostico = diagnostico;
    }

    public int getAnimalId() {
        return animal_id;
    }

    public void setAnimalId(int animal_id) {
        this.animal_id = animal_id;
    }

    public Double getValor() {
        return valor;
    }

    public void setValor(Double valor) {
        this.valor = valor;
    }

    public int getVeterinarioId() {
        return veterinario_id;
    }

    public void setVeterinario(int veterinario_id) {
        this.veterinario_id = veterinario_id;
    }
    
    
}
