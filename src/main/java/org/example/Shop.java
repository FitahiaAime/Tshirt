package org.example;

import java.util.List;
import java.util.UUID;

public class Shop {
    private UUID id;
    private List<Tshirt> tshirts;
    private List<Arrival> arrivals;
    private List<Sale> sales;

    public int getTotalQuantity(Tshirt tshirt) {
        int sum = 0;
        for(Sale  sale : sales) {
            var saleDetails =  sale.getSaledetails();
            for(SaleDetail saleDetail : saleDetails()) {
                if(saleDetail.getTshirt().equals(tshirt)) {
                    sum += saleDetails.getQuantity();
                }
            }
        }
        return sum;
    }

    private SaleDetail[] saleDetails() {
        return null;
    }

}
