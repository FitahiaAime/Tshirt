package org.example;

public class ArrivalDetail {
    private Tshirt  tshirt;
    private int quantity;

    public ArrivalDetail(Tshirt tshirt, int quantity) {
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
        return "ArrivalDetail{" +
                "tshirt=" + tshirt +
                ", quantity=" + quantity +
                '}';
    }
}
