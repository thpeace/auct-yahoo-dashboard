package com.thpeace.auctdashboard.model;

import java.math.BigDecimal;
import java.util.List;

public record DashboardSummary(
        List<AuctionItem> items,
        BigDecimal totalBid,
        BigDecimal totalShipping,
        BigDecimal totalCost
) {
}
