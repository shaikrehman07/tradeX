package com.stockmarket.screeners.service.screeners;


import com.stockmarket.screeners.model.Candle;
import com.stockmarket.base.service.StockList;
import com.stockmarket.screeners.model.Stock;
import com.stockmarket.screeners.service.APIService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class ScreenerService {

    final APIService apiService;

    public ScreenerService(APIService apiService){
        this.apiService = apiService;
    }

    public List<String> screenerStocks(String screener){
        List<String> stockSymbols = StockList.stocks;

        List<String> screenerStocks = new ArrayList<>();

        switch (screener){
            case "Doji 1D":
                List<Stock> stocks = apiService.getStockListDetails(stockSymbols);
                for(Stock stock: stocks){
                    if(stock != null && isDojiCandleFormed(stock.getCandleOHLC())){
                        System.out.println(stock.getCandleOHLC());
                        screenerStocks.add(stock.getStockName());
                    }
                }

        }

        return screenerStocks;
    }

    public boolean isDojiCandleFormed(Candle candleOHLC){
        double body = Math.abs(candleOHLC.getClose() - candleOHLC.getOpen());
        double wick = Math.abs(candleOHLC.getHigh() - candleOHLC.getLow());
        return body < (wick * 0.4);
    }
}
