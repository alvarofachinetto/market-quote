package com.quote.market_quote.integration;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.quote.market_quote.output.DataQuote;
import com.quote.market_quote.output.QuoteOutput;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.StructuredTaskScope;

@Service
@Slf4j
public class BrapiIntegration {

    @Value("${brapi.token}")
    private String token;

    @Autowired
    private HttpClient httpClient;

    private ObjectMapper objectMapper = new ObjectMapper();

    public List<QuoteOutput> getQuotes(String symbol) {
        // Implementação para integrar com a API BRAPI e buscar a cotação da ação pelo símbolo



        var start = System.currentTimeMillis();

        try(var scope = new StructuredTaskScope.ShutdownOnFailure();) {
            var quote = scope.fork(() -> {
                // Chamada para buscar dados principais da ação
                HttpRequest request = HttpRequest.newBuilder()
                        .uri(new java.net.URI("https://brapi.dev/api/quote/" + symbol + "?token=" + token))
                        .GET()
                        .build();

                HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
                return response.body();
            });

            scope.join();
            scope.throwIfFailed();

            DataQuote quotes = objectMapper.readValue(quote.get(), DataQuote.class);

            log.info(STR."Time response \{System.currentTimeMillis() - start} ms");

            return quotes.getResults();
            
        } catch (JsonProcessingException e) {
            throw new RuntimeException("Erro ao processar a resposta JSON", e);
        } catch (InterruptedException | ExecutionException e) {
            throw new RuntimeException("Erro ao executar a tarefa assíncrona", e);
        } catch (Exception e) {
            throw new RuntimeException("Erro inesperado ao obter a cotação", e);
        }
    }
}
