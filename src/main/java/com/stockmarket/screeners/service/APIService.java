package com.stockmarket.screeners.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.stockmarket.screeners.model.Candle;
import com.stockmarket.screeners.model.Stock;
import org.springframework.stereotype.Service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

@Service
public class APIService {

    public List<Stock> getStockListDetails(List<String> pSymbols){
        String base_URL = System.getenv("BASE_URL");
        String scriptDetailsAPI = "script-details/1.0/quotes/neosymbol/";

        StringBuilder sb = new StringBuilder();
        sb.append(base_URL);
        sb.append(scriptDetailsAPI);

        for(int i = 0; i < pSymbols.size(); i++){
            if(i > 0){
                sb.append(",");
            }
            sb.append("nse_cm%7C");
            sb.append(pSymbols.get(i));
        }

        try {

            String stockOHLCapi = sb + "/ohlc";
            String stockLTPapi = sb + "/ltp";


            HttpResponse<String> responseStockOHLC = callAPI(stockOHLCapi);
            HttpResponse<String> responseStockLTP = callAPI(stockLTPapi);

            if(responseStockOHLC.statusCode() != 200 || responseStockLTP.statusCode() != 200){
                return null;
            }

            List<Stock> stockDetails = new ArrayList<>();

            ObjectMapper mapper = new ObjectMapper();
            JsonNode rootNode = mapper.readTree(responseStockOHLC.body());

            if (rootNode.isArray()) {
                for (JsonNode node : rootNode) {
                    stockDetails.add(mapper.treeToValue(node, Stock.class));
                }
            }


            JsonNode rootNodeLTP = mapper.readTree(responseStockLTP.body());

            if (rootNodeLTP.isArray()) {
                int index = 0;
                for (JsonNode node : rootNodeLTP) {
                    Candle candleData = stockDetails.get(index).getCandleOHLC();
                    Candle newCandleData = new Candle();
                    newCandleData.setOpen(candleData.getOpen());
                    newCandleData.setHigh(candleData.getHigh());
                    newCandleData.setLow(candleData.getLow());

                    newCandleData.setClose(Double.parseDouble(node.get("ltp").asText()));

                    stockDetails.get(index).setCandleOHLC(newCandleData);

                    index += 1;
                }
            }

            return stockDetails;


        } catch (Exception e) {
            e.printStackTrace();
        }

        return null;
    }

    private HttpResponse<String> callAPI(String url){
        HttpResponse<String> response = null;
        try {
            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .header("Content-Type", "application/json")
                    .header("Authorization", System.getenv("API_KEY"))
                    .GET()
                    .build();

            response = client.send(request, HttpResponse.BodyHandlers.ofString());
        }catch (Exception ignored){

        }

        return response;
    }
}
