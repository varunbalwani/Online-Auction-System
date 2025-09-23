package com.example.auction.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.example.auction.model.Bid;

@Repository
public interface BidRepository extends JpaRepository<Bid, Long> {
    
    Optional<Bid> findTopByAuctionIdOrderByAmountDescBidTimeDesc(Long auctionId);
    List<Bid> findAllByAuctionIdOrderByBidTimeDesc(Long auctionId); 
}
