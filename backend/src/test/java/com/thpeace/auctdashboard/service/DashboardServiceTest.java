package com.thpeace.auctdashboard.service;

import com.thpeace.auctdashboard.model.AuctionItem;
import com.thpeace.auctdashboard.model.DashboardSummary;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

class DashboardServiceTest {

    @Test
    void shouldAggregateBidAndShippingTotals() {
        YahooAuctionClient client = keyword -> List.of(
                new AuctionItem("A", new BigDecimal("1000"), new BigDecimal("250"), "u1"),
                new AuctionItem("B", new BigDecimal("3000"), new BigDecimal("400"), "u2")
        );

        DashboardService service = new DashboardService(client);

        DashboardSummary summary = service.buildSummary("test");

        assertThat(summary.totalBid()).isEqualByComparingTo("4000");
        assertThat(summary.totalShipping()).isEqualByComparingTo("650");
        assertThat(summary.totalCost()).isEqualByComparingTo("4650");
    }

    @Test
    void shouldTreatNullMoneyAsZero() {
        YahooAuctionClient client = keyword -> List.of(
                new AuctionItem("A", null, new BigDecimal("300"), "u1"),
                new AuctionItem("B", new BigDecimal("500"), null, "u2")
        );

        DashboardService service = new DashboardService(client);

        DashboardSummary summary = service.buildSummary("test");

        assertThat(summary.totalBid()).isEqualByComparingTo("500");
        assertThat(summary.totalShipping()).isEqualByComparingTo("300");
        assertThat(summary.totalCost()).isEqualByComparingTo("800");
    }
}
