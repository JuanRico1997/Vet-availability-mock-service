package com.vettrack.availability.dto;

public class AvailabilityResponse {

    private Long veterinarioId;
    private Boolean disponible;
    private String motivo;

    // Constructor vacío
    public AvailabilityResponse() {
    }

    // Constructor con parámetros
    public AvailabilityResponse(Long veterinarioId, Boolean disponible, String motivo) {
        this.veterinarioId = veterinarioId;
        this.disponible = disponible;
        this.motivo = motivo;
    }

    // Getters y Setters
    public Long getVeterinarioId() {
        return veterinarioId;
    }

    public void setVeterinarioId(Long veterinarioId) {
        this.veterinarioId = veterinarioId;
    }

    public Boolean getDisponible() {
        return disponible;
    }

    public void setDisponible(Boolean disponible) {
        this.disponible = disponible;
    }

    public String getMotivo() {
        return motivo;
    }

    public void setMotivo(String motivo) {
        this.motivo = motivo;
    }
}