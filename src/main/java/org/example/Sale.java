package org.example;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

public class Sale {
    private UUID id;
    private LocalDate date;
    private List<SaleDetail> Saledetails;

    public Sale(UUID id, LocalDate date, List<SaleDetail> saledetails) {
        this.id = id;
        this.date = date;
        Saledetails = saledetails;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public List<SaleDetail> getSaledetails() {
        return Saledetails;
    }

    public void setSaledetails(List<SaleDetail> saledetails) {
        Saledetails = saledetails;
    }

    @Override
    public String toString() {
        return "Sale{" +
                "id=" + id +
                ", date=" + date +
                ", Saledetails=" + Saledetails +
                '}';
    }
}
