package com.example.auction.service;

import java.util.Collections;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.example.auction.controller.AuctionWebSocketController;
import com.example.auction.dto.BidRequest;
import com.example.auction.model.Auction;
import com.example.auction.model.Bid;
import com.example.auction.repository.AuctionRepository;
import com.example.auction.repository.BidRepository;

@Service
public class BidService {
    private final BidRepository bidRepository;
    private final AuctionRepository auctionRepository;
    private final AuctionWebSocketController webSocketController;

    public BidService(BidRepository bidRepository, AuctionRepository auctionRepository, AuctionWebSocketController webSocketController) {
        this.bidRepository = bidRepository;
        this.auctionRepository = auctionRepository;
        this.webSocketController = webSocketController;
    }
    public String placeBid(Long auctionId, BidRequest bidRequest) {
        // Logic to place a bid
        Auction auction = auctionRepository.findById(auctionId).orElseThrow(() -> new RuntimeException("Auction not found"));
        if (auction.getCurrentPrice() != null && bidRequest.getAmount() <= auction.getCurrentPrice()) {
            throw new RuntimeException("Bid amount must be higher than current price");
        }
        Bid bid = new Bid(auctionId, bidRequest.getBidderId(), bidRequest.getAmount(), new java.util.Date());
        bidRepository.save(bid);

        auction.setCurrentPrice(bidRequest.getAmount());
        auctionRepository.save(auction);
        webSocketController.SendBidUpdate(auctionId, bid);
        return "Bid placed successfully for auction: " + auctionId;
    }

    public List<Bid> getBidsHistory(Long auctionId) {
        if(auctionId != null)
        return this.bidRepository.findAllByAuctionIdOrderByBidTimeDesc(auctionId);

        return Collections.emptyList();

    }

    public Optional<Bid> getHighestBid(Long auctionId) {
        return bidRepository.findTopByAuctionIdOrderByAmountDescBidTimeDesc(auctionId);
    }
    
}
