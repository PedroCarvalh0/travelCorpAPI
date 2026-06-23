package com.travelcorp.api.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public class TravelRequestDTO {

    @NotBlank(message = "Nome do colaborador é obrigatório")
    private String collaboratorName;

    @NotBlank(message = "Destino é obrigatório")
    private String destination;

    @NotNull(message = "Data de início é obrigatória")
    private LocalDate startDate;

    @NotNull(message = "Data de retorno é obrigatória")
    private LocalDate returnDate;

    @NotBlank(message = "Motivo da viagem é obrigatório")
    private String reason;

    public String getCollaboratorName() { return collaboratorName; }
    public void setCollaboratorName(String collaboratorName) { this.collaboratorName = collaboratorName; }

    public String getDestination() { return destination; }
    public void setDestination(String destination) { this.destination = destination; }

    public LocalDate getStartDate() { return startDate; }
    public void setStartDate(LocalDate startDate) { this.startDate = startDate; }

    public LocalDate getReturnDate() { return returnDate; }
    public void setReturnDate(LocalDate returnDate) { this.returnDate = returnDate; }

    public String getReason() { return reason; }
    public void setReason(String reason) { this.reason = reason; }
}
