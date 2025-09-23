package com.example.auction.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.auction.dto.AuctionRequest;
import com.example.auction.model.Auction;
import com.example.auction.repository.AuctionRepository;

@Service
public class AuctionService {
    private final AuctionRepository auctionRepository;
    
    public AuctionService(AuctionRepository auctionRepository) {
        this.auctionRepository = auctionRepository;
    }
    public String createAuction(AuctionRequest auctionDetails) {
        Auction auction = new Auction(
            auctionDetails.getTitle(),
            auctionDetails.getDescription(),
            auctionDetails.getStartingPrice(),
            auctionDetails.getSellerId(),
            auctionDetails.getStartTime(),
            auctionDetails.getEndTime()
        );
        auctionRepository.save(auction); 
        return "Auction created successfully";
    }

    public List<Auction> getAuctions(Long auctionId) {
        if(auctionId != null) {
            return this.auctionRepository.findAllById(List.of(auctionId));
        }
        return this.auctionRepository.findAll();
    }
}
