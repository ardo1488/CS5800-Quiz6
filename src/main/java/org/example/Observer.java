package org.example;

public interface Observer {

    void update(String symbol, double price);
}

class StockPriceObserver implements Observer {
    private double previousPrice = 0;

    @Override
    public void update(String symbol, double price) {
        String priceMovementDirection;

        if (previousPrice == 0){
            previousPrice = price;
            return;
        }
        else if (price > previousPrice) {
            previousPrice = price;
            priceMovementDirection = "went up.";
        }
        else {
            previousPrice = price;
            priceMovementDirection = "went down.";
        }

        System.out.println(String.valueOf("=").repeat(50));
        System.out.println("Stock symbol: " + symbol);
        System.out.printf("Stock price: $%.2f%n", price);
        System.out.println("The stock price " + priceMovementDirection);
        System.out.println(String.valueOf("=").repeat(50));
        System.out.println();

    }
}
