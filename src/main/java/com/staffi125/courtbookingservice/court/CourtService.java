package com.staffi125.courtbookingservice.court;


import com.staffi125.courtbookingservice.common.NotFoundException;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.stereotype.Service;

import java.util.List;

@Transactional(readOnly = true)
@Service
public class CourtService {
    private final CourtRepository courtRepository;

    public CourtService(CourtRepository courtRepository) {
        this.courtRepository = courtRepository;
    }

    public List<CourtResponse> findAll() {
        return courtRepository.findAll()
                .stream().map(this::toResponse)
                .toList();

    }

    public CourtResponse findById(Long id) {
        Court court = courtRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Court " + id + " not found"));
        return toResponse(court);
    }


    private CourtResponse toResponse(Court court) {
        return new CourtResponse(
                court.getId(),
                court.getName(),
                court.getDescription(),
                court.getSportType(),
                court.isIndoor(),
                court.getPricePerHour(),
                court.getOpenTime(),
                court.getCloseTime()

        );
    }
}
