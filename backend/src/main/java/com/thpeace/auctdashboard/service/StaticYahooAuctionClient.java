package com.thpeace.auctdashboard.service;

import com.thpeace.auctdashboard.model.AuctionItem;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;
import java.util.Locale;

@Component
public class StaticYahooAuctionClient implements YahooAuctionClient {

    @Override
    public List<AuctionItem> searchInterestedItems(String keyword) {
        String search = keyword == null ? "" : keyword.toLowerCase(Locale.ROOT);

        return List.of(
                new AuctionItem("Nintendo Switch OLED", new BigDecimal("26500"), new BigDecimal("1200"),
                        "https://auctions.yahoo.co.jp/"),
                new AuctionItem("Pokemon Card Set", new BigDecimal("8400"), new BigDecimal("600"),
                        "https://auctions.yahoo.co.jp/"),
                new AuctionItem("Canon Lens EF 50mm", new BigDecimal("19100"), new BigDecimal("900"),
                        "https://auctions.yahoo.co.jp/")
        ).stream().filter(item -> item.title().toLowerCase(Locale.ROOT).contains(search)).toList();
    }
}
