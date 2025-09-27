package com.example.auction.controller;

import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;

import com.example.auction.dto.BidRequest;
import com.example.auction.model.Bid;
import com.example.auction.service.BidService;

@Controller
public class AuctionWebSocketController {

    private final SimpMessagingTemplate messagingTemplate;
    private final BidService bidService;

    public AuctionWebSocketController(SimpMessagingTemplate messagingTemplate, BidService bidService) {
        this.messagingTemplate = messagingTemplate;
        this.bidService = bidService;
    }

    // When a user places a bid (client → backend)
    @MessageMapping("/placeBid")   // clients send to /app/placeBid
    public void SendBidUpdate(Long auctionId, Bid bid) {
        // Return new bid

        // Broadcast the new bid to all clients subscribed to this auction
        messagingTemplate.convertAndSend(
            "/topic/auction/" + auctionId,
            bid
        );
    }

    // Optionally: backend can trigger auction start/close events
    public void notifyAuctionStart(Long auctionId) {
        messagingTemplate.convertAndSend("/topic/auction/" + auctionId + "/status", "Auction Started!");
    }

    public void notifyAuctionEnd(Long auctionId) {
        messagingTemplate.convertAndSend("/topic/auction/" + auctionId + "/status", "Auction Ended!");
    }
}

