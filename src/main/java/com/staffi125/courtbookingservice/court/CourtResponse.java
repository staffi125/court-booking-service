package com.staffi125.courtbookingservice.court;

import java.time.LocalTime;
import java.math.BigDecimal;
public record CourtResponse(
        Long id,
        String name,
        String description,
        SportType sportType,
        boolean indoor,
        BigDecimal pricePerHour,
        LocalTime openTime,
        LocalTime closeTime) { }
