package com.vettrack.availability.dto;

public class AvailabilityRequest {

    private Long veterinarioId;
    private String fecha;
    private String hora;

    // Constructor vacío
    public AvailabilityRequest() {
    }

    // Constructor con parámetros
    public AvailabilityRequest(Long veterinarioId, String fecha, String hora) {
        this.veterinarioId = veterinarioId;
        this.fecha = fecha;
        this.hora = hora;
    }

    // Getters y Setters
    public Long getVeterinarioId() {
        return veterinarioId;
    }

    public void setVeterinarioId(Long veterinarioId) {
        this.veterinarioId = veterinarioId;
    }

    public String getFecha() {
        return fecha;
    }

    public void setFecha(String fecha) {
        this.fecha = fecha;
    }

    public String getHora() {
        return hora;
    }

    public void setHora(String hora) {
        this.hora = hora;
    }
}