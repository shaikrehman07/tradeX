package com.stockmarket.screeners.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;

@JsonIgnoreProperties(ignoreUnknown = true)
public class Stock {
    @JsonProperty("display_symbol")
    private String stockName;
    @JsonProperty("ohlc")
    private Candle candleOHLC;

    public Stock(){
    }

    public Stock(String stockName, Candle candleOHLC){
        this.stockName = stockName;
        this.candleOHLC = candleOHLC;
    }

    public Candle getCandleOHLC() {
        return candleOHLC;
    }

    public String getStockName() {
        return stockName;
    }

    public void setStockName(String stockName){
        this.stockName = stockName;
    }

    public void setCandleOHLC(Candle candleOHLC){
        this.candleOHLC = candleOHLC;
    }

    public String toString(){
        return "Stock: " + this.getStockName().toUpperCase();
    }
}
