package com.thpeace.auctdashboard.service;

import com.thpeace.auctdashboard.model.AuctionItem;
import com.thpeace.auctdashboard.model.DashboardSummary;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
public class DashboardService {

    private final YahooAuctionClient yahooAuctionClient;

    public DashboardService(YahooAuctionClient yahooAuctionClient) {
        this.yahooAuctionClient = yahooAuctionClient;
    }

    public DashboardSummary buildSummary(String keyword) {
        List<AuctionItem> items = yahooAuctionClient.searchInterestedItems(keyword);

        BigDecimal totalBid = items.stream()
                .map(item -> nonNullMoney(item.currentBid()))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal totalShipping = items.stream()
                .map(item -> nonNullMoney(item.shippingCost()))
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        return new DashboardSummary(items, totalBid, totalShipping, totalBid.add(totalShipping));
    }

    private BigDecimal nonNullMoney(BigDecimal value) {
        return value == null ? BigDecimal.ZERO : value;
    }
}
