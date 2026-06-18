package org.example;

import java.time.LocalDate;
import java.util.UUID;

public class SaleDetail {

    private Tshirt tshirt;
    private int quantity;

    public SaleDetail(Tshirt tshirt, int quantity) {
        this.tshirt = tshirt;
        this.quantity = quantity;
    }

    public Tshirt getTshirt() {
        return tshirt;
    }

    public void setTshirt(Tshirt tshirt) {
        this.tshirt = tshirt;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "SaleDetail{" +
                "tshirt=" + tshirt +
                ", quantity=" + quantity +
                '}';
    }
}
