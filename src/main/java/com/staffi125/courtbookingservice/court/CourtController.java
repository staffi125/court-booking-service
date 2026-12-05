package com.staffi125.courtbookingservice.court;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/courts")
public class CourtController {
    private final CourtService courtService;
    public CourtController(CourtService courtService) {
        this.courtService = courtService;
    }

    @GetMapping()
    public List<CourtResponse> findAll() {
        return courtService.findAll();
    }

    @GetMapping("/{id}")
    public CourtResponse findById(@PathVariable Long id) {
        return courtService.findById(id);
    }


}
