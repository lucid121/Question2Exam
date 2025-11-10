package org.example;
public class ProductSales implements IProductSales {
    private final int SalesLimit = 500;
    private final int[][] salesData = {
            {300, 150, 700}, // year 1
            {250, 200, 600}  // year 2
    };

    @Override
    public int[][] GetProductSales() {
        return salesData;
    }

    @Override
    public int GetTotalSales() {
        int total = 0;
        for (int i = 0; i < salesData.length; i++) {
            for (int j = 0; j < salesData[i].length; j++) {
                total += salesData[i][j];
            }
        }
        return total;
    }

    @Override
    public double GetAverageSales() {
        int total = GetTotalSales();
        int count = salesData.length * salesData[0].length;
        return (double) total / count;
    }

    @Override
    public int GetSalesOverLimit() {
        int count = 0;
        for (int i = 0; i < salesData.length; i++) {
            for (int j = 0; j < salesData[i].length; j++) {
                if (salesData[i][j] > SalesLimit) count++;
            }
        }
        return count;
    }

    @Override
    public int GetSalesUnderLimit() {
        int count = 0;
        for (int i = 0; i < salesData.length; i++) {
            for (int j = 0; j < salesData[i].length; j++) {
                if (salesData[i][j] < SalesLimit) count++;
            }
        }
        return count;
    }

    @Override
    public int GetProductsProcessed() {
        return salesData.length;
    }
}