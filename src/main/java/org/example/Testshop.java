package org.example;

import org.testng.annotations.Test;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import static com.sun.tools.javac.main.Option.X;
import static org.example.Tshirt.Size.XL;
import static org.testng.AssertJUnit.assertEquals;

public class Testshop {
    @Test
    public void Testshop() {

        var nikeShirt = new Tshirt(
                UUID.randomUUID(),
                "ADDIDA",
                "WHITE",
                "BLACK",
                XL
        );

        var  percy =  new Customer(
                UUID.randomUUID();
                "jhon",
        "Gasy"
        );

        var sale = new sale (
                UUID.randomUUID(),
                LocalDate.now(),
                percy,
                List.of(
                        new SaleDetail(nikeShirt, quantity: 50),
        new SaleDetail(nikeShirt, quantity: 50)

                )
        ) ;
        var shop = new Shop(UUID.randomUUID(), List.of(), List.of(sale));
        var  addidas = new Tshirt(
                UUID.randomUUID(),
                "WHITE BLACK",
                 "RED",
                X
        );
        assertEquals(25, shop.getTotalQuantity(addidas));
    }
}
