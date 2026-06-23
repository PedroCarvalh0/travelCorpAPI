package com.travelcorp.api.dto;

import com.travelcorp.api.model.Travel;
import com.travelcorp.api.model.TravelStatus;

import java.time.LocalDate;

public class TravelResponseDTO {

    private Long id;
    private String collaboratorName;
    private String destination;
    private LocalDate startDate;
    private LocalDate returnDate;
    private String reason;
    private TravelStatus status;

    public static TravelResponseDTO fromEntity(Travel travel) {
        TravelResponseDTO dto = new TravelResponseDTO();
        dto.setId(travel.getId());
        dto.setCollaboratorName(travel.getCollaboratorName());
        dto.setDestination(travel.getDestination());
        dto.setStartDate(travel.getStartDate());
        dto.setReturnDate(travel.getReturnDate());
        dto.setReason(travel.getReason());
        dto.setStatus(travel.getStatus());
        return dto;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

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

    public TravelStatus getStatus() { return status; }
    public void setStatus(TravelStatus status) { this.status = status; }
}
