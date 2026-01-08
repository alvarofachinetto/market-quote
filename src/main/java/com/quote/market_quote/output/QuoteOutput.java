package com.quote.market_quote.output;

import lombok.Data;

import java.math.BigDecimal;

@Data
public class QuoteOutput {
    private String symbol;
    private String shortName;
    private String longName;
    private String currency;
    private BigDecimal regularMarketPrice;
    private BigDecimal regularMarketDayHigh;
    private BigDecimal regularMarketDayLow;
    private BigDecimal regularMarketChange;
    private String regularMarketDayRange;
    private BigDecimal regularMarketChangePercent;
    private BigDecimal regularMarketPreviousClose;
    private BigDecimal regularMarketOpen;
    private String fiftyTwoWeekRange;
    private BigDecimal fiftyTwoWeekLow;
    private BigDecimal fiftyTwoWeekHigh;
    private String regularMarketTime;
    private BigDecimal marketCap;
    private BigDecimal priceEarnings;
    private BigDecimal earningsPerShare;
    private BigDecimal regularMarketVolume;
    private String logourl;
}

