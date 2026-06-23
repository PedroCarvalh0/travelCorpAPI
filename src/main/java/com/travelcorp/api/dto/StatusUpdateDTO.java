package com.travelcorp.api.dto;

import com.travelcorp.api.model.TravelStatus;
import jakarta.validation.constraints.NotNull;

public class StatusUpdateDTO {

    @NotNull(message = "Status é obrigatório")
    private TravelStatus status;

    public TravelStatus getStatus() { return status; }
    public void setStatus(TravelStatus status) { this.status = status; }
}
