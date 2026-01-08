package com.quote.market_quote.controller;

import com.quote.market_quote.integration.BrapiIntegration;
import com.quote.market_quote.output.QuoteOutput;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("v1/quotes")
public class QuoteController {

    @Autowired
    private BrapiIntegration quoteIntegration;

    @Autowired
    private BrapiIntegration quoteIntegrationPlatform;

    @GetMapping("/{symbol}")
    public ResponseEntity<List<QuoteOutput>> getQuotes(@PathVariable String symbol) {
        // Implementação para buscar a cotação da ação pelo símbolo

        return ResponseEntity.ok(quoteIntegration.getQuotes(symbol));
    }

    @GetMapping("platform/{symbol}")
    public ResponseEntity<List<QuoteOutput>> getQuotesFromPlatform(@PathVariable String symbol) {
        // Implementação para buscar a cotação da ação pelo símbolo

        return ResponseEntity.ok(quoteIntegrationPlatform.getQuotes(symbol));
    }

}
