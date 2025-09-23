package com.example.auction.model;

import jakarta.persistence.*;

import java.util.Date;
@Entity
@Table(name = "bids")

public class Bid {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long auctionId;
    private Long bidderId;
    private Double amount;
    private Date bidTime;

    //constructors
    public Bid() {}
    public Bid(Long auctionId, Long bidderId, Double amount, Date bidTime) {
        this.auctionId = auctionId;
        this.bidderId = bidderId;
        this.amount = amount;
        this.bidTime = bidTime;
    }

    public Long getId(){ return id;}
    public void setId(Long id){ this.id = id;}
    public Long getAuctionId(){ return auctionId;}
    public void setAuctionId(Long auctionId){ this.auctionId = auctionId;}
    public Long getBidderId(){ return bidderId;}
    public void setBidderId(Long bidderId){ this.bidderId = bidderId;}
    public Double getAmount(){ return amount;}
    public void setAmount(Double amount){ this.amount = amount;}
    public Date getBidTime(){ return bidTime;}
    public void setBidTime(Date bidTime){ this.bidTime = bidTime;}
}
