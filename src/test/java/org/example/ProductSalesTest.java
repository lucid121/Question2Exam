package org.example;


import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


public class ProductSalesTest {

    private ProductSales productSales;

    @BeforeEach
    public void setUp() {
        productSales = new ProductSales();
    }


    @Test
    public void GetSalesOverLimit_ReturnsNumberOfSales() {

        int result = productSales.GetSalesOverLimit();


        assertEquals(2, result, "Should return 2 sales over the limit of 500");
    }

    @Test
    public void GetSalesUnderLimit_ReturnsNumberOfSales() {

        int result = productSales.GetSalesUnderLimit();


        assertEquals(4, result, "Should return 4 sales under the limit of 500");
    }
}