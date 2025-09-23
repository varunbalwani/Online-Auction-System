package com.example.auction.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.auction.dto.BidRequest;
import com.example.auction.model.Bid;
import com.example.auction.service.BidService;

@RestController
@RequestMapping("/bids")
public class BidController {
    private final BidService bidService;

    public BidController(BidService bidService) {
        this.bidService = bidService;
    }
    
    @PostMapping("/{auctionId}")
    public String placeBid(@PathVariable Long auctionId, @RequestBody BidRequest bidRequest) {
        return this.bidService.placeBid(auctionId, bidRequest);
    }

    @GetMapping("/{auctionId}/bids-history")
    public List<Bid> getBidsHistory(@PathVariable Long auctionId) {
        return bidService.getBidsHistory(auctionId);
    }

    @GetMapping("/{auctionId}/highest-bid")
    public Optional<Bid> getHighestBid(@PathVariable Long auctionId) {
        return bidService.getHighestBid(auctionId);
    }
}
