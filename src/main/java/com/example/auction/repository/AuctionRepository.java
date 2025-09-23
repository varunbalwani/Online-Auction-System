package com.example.auction.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.auction.model.Auction;

@Repository
public interface AuctionRepository extends JpaRepository<Auction, Long> {
    
}
