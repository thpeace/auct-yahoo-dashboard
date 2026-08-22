package com.thpeace.auctdashboard.service;

import com.thpeace.auctdashboard.model.AuctionItem;

import java.util.List;

public interface YahooAuctionClient {
    List<AuctionItem> searchInterestedItems(String keyword);
}
