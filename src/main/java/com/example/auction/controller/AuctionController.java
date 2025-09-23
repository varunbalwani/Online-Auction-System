package com.example.auction.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.auction.dto.AuctionRequest;
import com.example.auction.model.Auction;
import com.example.auction.service.AuctionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/auction")
public class AuctionController {
    private final AuctionService auctionService;
    public AuctionController(AuctionService auctionService) {
        this.auctionService = auctionService;
    }

    @PostMapping("/create")
    public String createAuction(@Valid @RequestBody AuctionRequest auctionDetails) {
        return auctionService.createAuction(auctionDetails);
    }

    @GetMapping
    public List<Auction> getAuctions(@RequestParam(value = "auctionId", required = false) Long auctionId) {
        return auctionService.getAuctions(auctionId);
    }
}
