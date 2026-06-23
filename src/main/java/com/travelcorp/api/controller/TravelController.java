package com.travelcorp.api.controller;

import com.travelcorp.api.dto.StatusUpdateDTO;
import com.travelcorp.api.dto.TravelRequestDTO;
import com.travelcorp.api.dto.TravelResponseDTO;
import com.travelcorp.api.model.TravelStatus;
import com.travelcorp.api.service.TravelService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/travels")
public class TravelController {

    @Autowired
    private TravelService travelService;

    @PostMapping
    public ResponseEntity<TravelResponseDTO> create(@RequestBody @Valid TravelRequestDTO dto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(travelService.create(dto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<TravelResponseDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(travelService.findById(id));
    }

    @GetMapping
    public ResponseEntity<List<TravelResponseDTO>> findAll(
            @RequestParam(required = false) TravelStatus status) {
        return ResponseEntity.ok(travelService.findAll(status));
    }

    @PutMapping("/{id}")
    public ResponseEntity<TravelResponseDTO> update(
            @PathVariable Long id,
            @RequestBody @Valid TravelRequestDTO dto) {
        return ResponseEntity.ok(travelService.update(id, dto));
    }

    @PatchMapping("/{id}/status")
    public ResponseEntity<TravelResponseDTO> updateStatus(
            @PathVariable Long id,
            @RequestBody @Valid StatusUpdateDTO dto) {
        return ResponseEntity.ok(travelService.updateStatus(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        travelService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
