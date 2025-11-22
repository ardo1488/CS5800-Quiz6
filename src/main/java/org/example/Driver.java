package org.example;

import java.util.Random;

public class Driver {
    public static void main(String[] args) {

        Stock nvidia = new Stock("NVDA", 178.88);
        StockPriceObserver trader = new StockPriceObserver();

        nvidia.addObserver(trader);

        Random rand = new Random();
        for (int i = 0; i < 5; i++) {
            double newPrice = 100 + rand.nextDouble() * 150;
            nvidia.setPrice(newPrice);
        }
    }
}
