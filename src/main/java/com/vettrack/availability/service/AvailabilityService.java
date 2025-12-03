package com.vettrack.availability.service;

import com.vettrack.availability.dto.AvailabilityRequest;
import com.vettrack.availability.dto.AvailabilityResponse;
import org.springframework.stereotype.Service;

@Service
public class AvailabilityService {

    /**
     * Determina si un veterinario está disponible en una fecha/hora específica
     * La respuesta es consistente: misma combinación = mismo resultado
     */
    public AvailabilityResponse checkAvailability(AvailabilityRequest request) {

        // 1. Generar un hash único combinando los 3 valores
        String combinacion = request.getVeterinarioId() +
                request.getFecha() +
                request.getHora();

        int hash = combinacion.hashCode();

        // 2. Determinar disponibilidad según el hash
        boolean disponible = (hash % 2 == 0);

        // 3. Definir el motivo según disponibilidad
        String motivo = disponible ? "Horario libre" : "Agenda ocupada";

        // 4. Crear y retornar la respuesta
        return new AvailabilityResponse(
                request.getVeterinarioId(),
                disponible,
                motivo
        );
    }
}