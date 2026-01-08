package com.quote.market_quote.output;

import lombok.Data;

import java.util.List;

@Data
public class DataQuote {
    private List<QuoteOutput> results;
    private String requestedAt;
    private Long took;
}
