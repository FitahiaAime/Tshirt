package org.example;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class Arrival {
    private UUID id;
    private LocalDate time;
    private List<ArrivalDetail> details;


    public Arrival(UUID id, LocalDate time) {
        this.id = id;
        this.time = time;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public LocalDate getTime() {
        return time;
    }

    public void setTime(LocalDate time) {
        this.time = time;
    }

    @Override
    public String toString() {
        return "Arrival{" +
                "id=" + id +
                ", time=" + time +
                '}';
    }
}
