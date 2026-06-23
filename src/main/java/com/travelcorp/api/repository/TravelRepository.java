package com.travelcorp.api.repository;

import com.travelcorp.api.model.Travel;
import com.travelcorp.api.model.TravelStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TravelRepository extends JpaRepository<Travel, Long> {
    List<Travel> findByStatus(TravelStatus status);
}
