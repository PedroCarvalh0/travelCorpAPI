package com.travelcorp.api.service;

import com.travelcorp.api.dto.StatusUpdateDTO;
import com.travelcorp.api.dto.TravelRequestDTO;
import com.travelcorp.api.dto.TravelResponseDTO;
import com.travelcorp.api.model.Travel;
import com.travelcorp.api.model.TravelStatus;
import com.travelcorp.api.repository.TravelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TravelService {

    @Autowired
    private TravelRepository travelRepository;

    public TravelResponseDTO create(TravelRequestDTO dto) {
        Travel travel = new Travel();
        fillFromDTO(travel, dto);
        return TravelResponseDTO.fromEntity(travelRepository.save(travel));
    }

    public TravelResponseDTO findById(Long id) {
        return TravelResponseDTO.fromEntity(findEntityById(id));
    }

    public List<TravelResponseDTO> findAll(TravelStatus status) {
        List<Travel> result = status != null
                ? travelRepository.findByStatus(status)
                : travelRepository.findAll();

        return result.stream()
                .map(TravelResponseDTO::fromEntity)
                .collect(Collectors.toList());
    }

    public TravelResponseDTO update(Long id, TravelRequestDTO dto) {
        Travel travel = findEntityById(id);
        fillFromDTO(travel, dto);
        return TravelResponseDTO.fromEntity(travelRepository.save(travel));
    }

    public TravelResponseDTO updateStatus(Long id, StatusUpdateDTO dto) {
        Travel travel = findEntityById(id);
        travel.setStatus(dto.getStatus());
        return TravelResponseDTO.fromEntity(travelRepository.save(travel));
    }

    public void delete(Long id) {
        travelRepository.delete(findEntityById(id));
    }

    private Travel findEntityById(Long id) {
        return travelRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Viagem não encontrada com id: " + id));
    }

    private void fillFromDTO(Travel travel, TravelRequestDTO dto) {
        travel.setCollaboratorName(dto.getCollaboratorName());
        travel.setDestination(dto.getDestination());
        travel.setStartDate(dto.getStartDate());
        travel.setReturnDate(dto.getReturnDate());
        travel.setReason(dto.getReason());
    }
}
