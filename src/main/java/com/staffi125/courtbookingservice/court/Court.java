package com.staffi125.courtbookingservice.court;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.Instant;
import java.time.LocalTime;

@Entity
@Table(name = "courts")
public class Court {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    @Enumerated(EnumType.STRING)
    private SportType sportType;
    private boolean indoor;
    private BigDecimal pricePerHour;
    private LocalTime openTime;
    private LocalTime closeTime;
    private boolean active = true;
    @Column(name = "created_at", insertable = false, updatable = false)
    private Instant createdAt;

    public void setActive(boolean active) {
        this.active = active;
    }

    public void setCloseTime(LocalTime closeTime) {
        this.closeTime = closeTime;
    }

    public void setOpenTime(LocalTime openTime) {
        this.openTime = openTime;
    }

    public void setPricePerHour(BigDecimal price) {
        this.pricePerHour = price;
    }

    public void setIndoor(boolean indoor) {
        this.indoor = indoor;
    }

    public void setSportType(SportType sportType) {
        this.sportType = sportType;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(Long id) {
        this.id = id;
    }


    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getDescription() {
        return description;
    }

    public SportType getSportType() {
        return sportType;
    }

    public boolean isIndoor() {
        return indoor;
    }

    public BigDecimal getPricePerHour() {
        return pricePerHour;
    }

    public LocalTime getOpenTime() {
        return openTime;
    }

    public LocalTime getCloseTime() {
        return closeTime;
    }

    public boolean isActive() {
        return active;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Court() {

    }
}
