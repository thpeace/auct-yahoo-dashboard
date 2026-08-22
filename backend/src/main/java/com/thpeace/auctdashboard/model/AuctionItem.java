package com.thpeace.auctdashboard.model;

import java.math.BigDecimal;

public record AuctionItem(
        String title,
        BigDecimal currentBid,
        BigDecimal shippingCost,
        String itemUrl
) {
}
