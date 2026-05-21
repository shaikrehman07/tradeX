package com.stockmarket.screeners.model;

public class Candle {
    private double open;
    private double close;
    private double high;
    private double low;

    public Candle(){
    }

    public double getOpen() {
        return open;
    }

    public void setOpen(double open) {
        this.open = open;
    }

    public double getClose() {
        return close;
    }

    public void setClose(double close) {
        this.close = close;
    }

    public double getHigh() {
        return high;
    }

    public void setHigh(double high) {
        this.high = high;
    }

    public double getLow() {
        return low;
    }

    public void setLow(double low) {
        this.low = low;
    }

    public String toString(){
        return "Open: " + this.getOpen() + " ,Close: " + this.getClose() + " ,Low: " + this.getLow()+ " ,High: " + this.getHigh();
    }
}
