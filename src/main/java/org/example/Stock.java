package org.example;

import java.util.List;
import java.util.ArrayList;

public class Stock {
    private String symbol;
    private double price;
    private final List<Observer> observers = new ArrayList<>();

    public Stock(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;

    }

    public String getSymbol() {
        return symbol;
    }

    public double getPrice() {
        return price;
    }

    public void setSymbol(String symbol) {
        this.symbol = symbol;
    }
    public void setPrice(double newPrice) {
        if (newPrice != price) {
            price = newPrice;
            notifyObservers();
        }
    }

    public void addObserver(Observer observer) {
        observers.add(observer);
        observer.update(symbol, price);
    }

    public void removeObserver(Observer observer) {
        observers.remove(observer);
    }

    public void notifyObservers() {
        for (Observer observer : observers) {
            observer.update(symbol, price);
        }
    }
}
